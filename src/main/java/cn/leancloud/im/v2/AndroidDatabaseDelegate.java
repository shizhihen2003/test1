package cn.leancloud.im.v2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import cn.leancloud.LCLogger;
import cn.leancloud.codec.Base64Decoder;
import cn.leancloud.im.DatabaseDelegate;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.LCIMMessageStorage;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import com.alibaba.idst.nui.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class AndroidDatabaseDelegate implements DatabaseDelegate {
    private static final LCLogger LOGGER = LogUtil.getLogger(AndroidDatabaseDelegate.class);
    private String clientId;
    private DBHelper dbHelper;

    public static class DBHelper extends SQLiteOpenHelper {
        static final String CONVERSATION_ALL_COLUMN = "conversation_id,expireAt,attr,instanceData,updatedAt,createdAt,creator,members,isTransient,unread_count,readAt,deliveredAt,lm,last_message,mentioned,last_msg_iType,sys,temp,temp_ttl";
        static final String CONVERSATION_CREATE_SQL = "CREATE TABLE IF NOT EXISTS conversations (conversation_id VARCHAR(32) NOT NULL,expireAt NUMBERIC,attr BLOB,instanceData BLOB,updatedAt VARCHAR(64),createdAt VARCHAR(64),creator TEXT,members TEXT,isTransient INTEGER,unread_count INTEGER,readAt NUMBERIC,deliveredAt NUMBERIC,lm NUMBERIC,last_message TEXT,mentioned INTEGER default 0,last_msg_iType INTEGER default 0, sys INTEGER default 0, temp INTEGER default 0, temp_ttl NUMBERIC, PRIMARY KEY(conversation_id))";
        static final String MESSAGE_CREATE_SQL = "CREATE TABLE IF NOT EXISTS messages (conversation_id VARCHAR(32) NOT NULL, message_id VARCHAR(32) NOT NULL, timestamp NUMBERIC, from_peer_id TEXT NOT NULL, receipt_timestamp NUMBERIC, readAt NUMBERIC, updateAt NUMBERIC, payload BLOB, status INTEGER, breakpoint INTEGER, dtoken VARCHAR(32), mentionAll INTEGER default 0, mentionList TEXT NULL, iType INTEGER default 0, PRIMARY KEY(conversation_id,message_id)) ";
        static final String MESSAGE_UNIQUE_INDEX_SQL = "CREATE UNIQUE INDEX IF NOT EXISTS message_index on messages (conversation_id, timestamp, message_id) ";

        public DBHelper(Context context, String str) {
            super(context, getDatabasePath(str), (SQLiteDatabase.CursorFactory) null, 11);
        }

        private static boolean columnExists(SQLiteDatabase sQLiteDatabase, String str, String str2) {
            try {
                return sQLiteDatabase.query(str, null, null, null, null, null, null).getColumnIndex(str2) != -1;
            } catch (Exception unused) {
                return false;
            }
        }

        private static String getAddColumnSql(String str, String str2, String str3) {
            return String.format("ALTER TABLE %s ADD COLUMN %s %s;", str, str2, str3);
        }

        private static String getDatabasePath(String str) {
            return LCIMMessageStorage.DB_NAME_PREFIX + str;
        }

        private void upgradeToVersion10(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.CONVERSATION_TABLE, "sys")) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, "sys", LCIMMessageStorage.INTEGER, Constants.ModeFullMix));
                }
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.CONVERSATION_TABLE, "temp")) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, "temp", LCIMMessageStorage.INTEGER, Constants.ModeFullMix));
                }
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_CONV_TEMP_TTL)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_CONV_TEMP_TTL, LCIMMessageStorage.NUMBERIC));
                }
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version10.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        private void upgradeToVersion11(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                sQLiteDatabase.execSQL("BEGIN TRANSACTION;ALTER TABLE conversations RENAME TO _conversation_old;CREATE TABLE IF NOT EXISTS conversations (conversation_id VARCHAR(32) NOT NULL,expireAt NUMBERIC,attr BLOB,instanceData BLOB,updatedAt VARCHAR(64),createdAt VARCHAR(64),creator TEXT,members TEXT,isTransient INTEGER,unread_count INTEGER,readAt NUMBERIC,deliveredAt NUMBERIC,lm NUMBERIC,last_message TEXT,mentioned INTEGER default 0,last_msg_iType INTEGER default 0, sys INTEGER default 0, temp INTEGER default 0, temp_ttl NUMBERIC, PRIMARY KEY(conversation_id));INSERT INFO conversations(conversation_id,expireAt,attr,instanceData,updatedAt,createdAt,creator,members,isTransient,unread_count,readAt,deliveredAt,lm,last_message,mentioned,last_msg_iType,sys,temp,temp_ttl) SELECT conversation_id,expireAt,attr,instanceData,updatedAt,createdAt,creator,members,isTransient,unread_count,readAt,deliveredAt,lm,last_message,mentioned,last_msg_iType,sys,temp,temp_ttl FROM _conversation_old;DROP TABLE _conversation_old;COMMIT;");
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version11.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        private void upgradeToVersion2(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL(CONVERSATION_CREATE_SQL);
            AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version2.");
        }

        private void upgradeToVersion3(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_DEDUPLICATED_TOKEN)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_DEDUPLICATED_TOKEN, LCIMMessageStorage.VARCHAR32));
                }
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version3.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        private void upgradeToVersion4(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.CONVERSATION_TABLE, "last_message")) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, "last_message", LCIMMessageStorage.TEXT));
                }
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version4.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        private void upgradeToVersion5(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_INSTANCEDATA)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_INSTANCEDATA, LCIMMessageStorage.BLOB));
                }
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version5.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        private void upgradeToVersion6(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_UNREAD_COUNT)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_UNREAD_COUNT, LCIMMessageStorage.INTEGER));
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, "readAt", LCIMMessageStorage.NUMBERIC));
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_CONVRESATION_DELIVEREDAT, LCIMMessageStorage.NUMBERIC));
                }
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.MESSAGE_TABLE, "readAt")) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.MESSAGE_TABLE, "readAt", LCIMMessageStorage.NUMBERIC));
                }
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version6.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        private void upgradeToVersion7(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_MESSAGE_UPDATEAT)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_MESSAGE_UPDATEAT, LCIMMessageStorage.NUMBERIC));
                }
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version7.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        private void upgradeToVersion8(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_MSG_MENTION_ALL)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_MSG_MENTION_ALL, LCIMMessageStorage.INTEGER, Constants.ModeFullMix));
                }
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_MSG_MENTION_LIST)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_MSG_MENTION_LIST, LCIMMessageStorage.TEXT));
                }
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_CONV_MENTIONED)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_CONV_MENTIONED, LCIMMessageStorage.INTEGER, Constants.ModeFullMix));
                }
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version8.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        private void upgradeToVersion9(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_MSG_INNERTYPE)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.MESSAGE_TABLE, LCIMMessageStorage.COLUMN_MSG_INNERTYPE, LCIMMessageStorage.INTEGER, Constants.ModeFullMix));
                }
                if (!columnExists(sQLiteDatabase, LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_CONV_LASTMESSAGE_INNERTYPE)) {
                    sQLiteDatabase.execSQL(getAddColumnSql(LCIMMessageStorage.CONVERSATION_TABLE, LCIMMessageStorage.COLUMN_CONV_LASTMESSAGE_INNERTYPE, LCIMMessageStorage.INTEGER, Constants.ModeFullMix));
                }
                AndroidDatabaseDelegate.LOGGER.i("Succeed to upgrade sqlite to version9.");
            } catch (Exception e) {
                AndroidDatabaseDelegate.LOGGER.w("failed to execute upgrade instrument. cause: " + e.getMessage());
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL(MESSAGE_CREATE_SQL);
            sQLiteDatabase.execSQL(MESSAGE_UNIQUE_INDEX_SQL);
            sQLiteDatabase.execSQL(CONVERSATION_CREATE_SQL);
            AndroidDatabaseDelegate.LOGGER.i("Succeed to create sqlite tables with version: 11");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
            if (i == 1) {
                upgradeToVersion2(sQLiteDatabase);
                i++;
            }
            if (i == 2) {
                upgradeToVersion3(sQLiteDatabase);
                i++;
            }
            if (i == 3) {
                upgradeToVersion4(sQLiteDatabase);
                i++;
            }
            if (i == 4) {
                upgradeToVersion5(sQLiteDatabase);
                i++;
            }
            if (i == 5) {
                upgradeToVersion6(sQLiteDatabase);
                i++;
            }
            if (i == 6) {
                upgradeToVersion7(sQLiteDatabase);
                i++;
            }
            if (i == 7) {
                upgradeToVersion8(sQLiteDatabase);
                i++;
            }
            if (i == 8) {
                upgradeToVersion9(sQLiteDatabase);
                i++;
            }
            if (i == 9) {
                upgradeToVersion10(sQLiteDatabase);
                i++;
            }
            if (i == 10) {
                upgradeToVersion11(sQLiteDatabase);
            }
        }

        private static String getAddColumnSql(String str, String str2, String str3, String str4) {
            return String.format("ALTER TABLE %s ADD COLUMN %s %s default %s;", str, str2, str3, str4);
        }
    }

    public AndroidDatabaseDelegate(Context context, String str) {
        this.dbHelper = new DBHelper(context, str);
        this.clientId = str;
    }

    private LCIMMessage createMessageFromCursor(Cursor cursor) {
        int i;
        LCIMMessage lCIMMessage;
        String string = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MESSAGE_ID));
        long j = cursor.getLong(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_TIMESTAMP));
        String string2 = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_CONVERSATION_ID));
        String string3 = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_FROM_PEER_ID));
        long j2 = cursor.getLong(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MESSAGE_DELIVEREDAT));
        long j3 = cursor.getLong(cursor.getColumnIndex("readAt"));
        long j4 = cursor.getLong(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MESSAGE_UPDATEAT));
        byte[] blob = cursor.getBlob(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_PAYLOAD));
        String string4 = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_DEDUPLICATED_TOKEN));
        int i2 = cursor.getInt(cursor.getColumnIndex("status"));
        int i3 = cursor.getInt(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MSG_MENTION_ALL));
        String string5 = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MSG_MENTION_LIST));
        if (cursor.getInt(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MSG_INNERTYPE)) == 1) {
            i = i3;
            LCIMBinaryMessage lCIMBinaryMessage = new LCIMBinaryMessage(string2, string3, j, j2, j3);
            lCIMBinaryMessage.setBytes(blob);
            lCIMMessage = lCIMBinaryMessage;
        } else {
            i = i3;
            LCIMMessage lCIMMessage2 = new LCIMMessage(string2, string3, j, j2, j3);
            lCIMMessage2.setContent(new String(blob));
            lCIMMessage = lCIMMessage2;
        }
        lCIMMessage.setMessageId(string);
        lCIMMessage.setUniqueToken(string4);
        lCIMMessage.setMessageStatus(LCIMMessage.MessageStatus.getMessageStatus(i2));
        lCIMMessage.setUpdateAt(j4);
        lCIMMessage.setMentionAll(i == 1);
        lCIMMessage.setCurrentClient(this.clientId);
        if (!StringUtil.isEmpty(string5)) {
            lCIMMessage.setMentionListString(string5);
        }
        return LCIMMessageManager.parseTypedMessage(lCIMMessage);
    }

    private LCIMConversation parseConversationFromCursor(Cursor cursor) {
        LCIMConversation lCIMServiceConversation;
        String string = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_CONVERSATION_ID));
        String string2 = cursor.getString(cursor.getColumnIndex("createdAt"));
        String string3 = cursor.getString(cursor.getColumnIndex("updatedAt"));
        String string4 = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MEMBERS));
        String string5 = cursor.getString(cursor.getColumnIndex("attr"));
        String string6 = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_INSTANCEDATA));
        String string7 = cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_CREATOR));
        long j = cursor.getLong(cursor.getColumnIndex("lm"));
        int i = cursor.getInt(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_TRANSIENT));
        int i2 = cursor.getInt(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_UNREAD_COUNT));
        int i3 = cursor.getInt(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_CONV_MENTIONED));
        long j2 = cursor.getLong(cursor.getColumnIndex("readAt"));
        long j3 = cursor.getLong(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_CONVRESATION_DELIVEREDAT));
        String string8 = cursor.getString(cursor.getColumnIndex("last_message"));
        int i4 = cursor.getInt(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_CONV_LASTMESSAGE_INNERTYPE));
        int i5 = cursor.getInt(cursor.getColumnIndex("sys"));
        if (cursor.getInt(cursor.getColumnIndex("temp")) > 0) {
            lCIMServiceConversation = new LCIMTemporaryConversation(LCIMClient.getInstance(this.clientId), string);
            lCIMServiceConversation.setTemporaryExpiredat(cursor.getLong(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_CONV_TEMP_TTL)));
        } else {
            lCIMServiceConversation = i5 > 0 ? new LCIMServiceConversation(LCIMClient.getInstance(this.clientId), string) : i > 0 ? new LCIMChatRoom(LCIMClient.getInstance(this.clientId), string) : new LCIMConversation(LCIMClient.getInstance(this.clientId), string);
        }
        try {
            if (!StringUtil.isEmpty(string6)) {
                lCIMServiceConversation.instanceData.putAll((Map) JSON.parseObject(string6, HashMap.class));
            }
            lCIMServiceConversation.setCreatedAt(string2);
            lCIMServiceConversation.setUpdatedAt(string3);
            if (!StringUtil.isEmpty(string4)) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((Collection) JSON.parseObject(string4, Set.class));
                lCIMServiceConversation.setMembers(arrayList);
            }
            if (!StringUtil.isEmpty(string5)) {
                lCIMServiceConversation.setAttributesForInit((Map) JSON.parseObject(string5, HashMap.class));
            }
            if (i4 != 1) {
                lCIMServiceConversation.lastMessage = (LCIMMessage) JSON.parseObject(string8, LCIMMessage.class);
            } else {
                LCIMBinaryMessage lCIMBinaryMessage = new LCIMBinaryMessage(string, null);
                lCIMBinaryMessage.setBytes(Base64Decoder.decodeToBytes(string8));
                lCIMServiceConversation.lastMessage = lCIMBinaryMessage;
            }
        } catch (Exception e) {
            LOGGER.w("failed to parse conversation query result. cause: " + e.getMessage());
        }
        lCIMServiceConversation.setCreator(string7);
        lCIMServiceConversation.lastMessageAt = new Date(j);
        lCIMServiceConversation.unreadMessagesCount = i2;
        lCIMServiceConversation.unreadMessagesMentioned = i3 == 1;
        lCIMServiceConversation.lastReadAt = j2;
        lCIMServiceConversation.lastDeliveredAt = j3;
        return lCIMServiceConversation;
    }

    private ContentValues transferMap(Map<String, Object> map) {
        ContentValues contentValues = new ContentValues();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Long) {
                contentValues.put(entry.getKey(), (Long) value);
            } else if (value instanceof String) {
                contentValues.put(entry.getKey(), (String) value);
            } else if (value instanceof Byte) {
                contentValues.put(entry.getKey(), (Byte) value);
            } else if (value instanceof Integer) {
                contentValues.put(entry.getKey(), (Integer) value);
            } else if (value instanceof Float) {
                contentValues.put(entry.getKey(), (Float) value);
            } else if (value instanceof Double) {
                contentValues.put(entry.getKey(), (Double) value);
            } else if (value instanceof Boolean) {
                contentValues.put(entry.getKey(), (Boolean) value);
            } else if (value instanceof byte[]) {
                contentValues.put(entry.getKey(), (byte[]) value);
            }
        }
        return contentValues;
    }

    @Override // cn.leancloud.im.DatabaseDelegate
    public long countForQuery(String str, String[] strArr) {
        if (StringUtil.isEmpty(str)) {
            return 0L;
        }
        return DatabaseUtils.longForQuery(this.dbHelper.getReadableDatabase(), str, strArr);
    }

    @Override // cn.leancloud.im.DatabaseDelegate
    public int delete(String str, String str2, String[] strArr) {
        try {
            return this.dbHelper.getWritableDatabase().delete(str, str2, strArr);
        } catch (Exception e) {
            LOGGER.w("failed to execute delete instrument. cause: " + e.getMessage());
            return 0;
        }
    }

    @Override // cn.leancloud.im.DatabaseDelegate
    public int insert(String str, Map<String, Object> map) {
        try {
            return (int) this.dbHelper.getWritableDatabase().insertWithOnConflict(str, null, transferMap(map), 4);
        } catch (Exception e) {
            LOGGER.w("failed to execute insert instrument. cause: " + e.getMessage());
            return -1;
        }
    }

    @Override // cn.leancloud.im.DatabaseDelegate
    public List<LCIMConversation> queryConversations(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        LinkedList linkedList = new LinkedList();
        try {
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(LCIMMessageStorage.CONVERSATION_TABLE, strArr, str, strArr2, str2, str3, str4, str5);
            if (cursorQuery.moveToFirst()) {
                while (!cursorQuery.isAfterLast()) {
                    linkedList.add(parseConversationFromCursor(cursorQuery));
                    cursorQuery.moveToNext();
                }
            }
            cursorQuery.close();
        } catch (Exception e) {
            LOGGER.w("failed to execute conversation query. cause: " + e.getMessage());
        }
        return linkedList;
    }

    @Override // cn.leancloud.im.DatabaseDelegate
    public int queryCount(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        int count = 0;
        try {
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(str, strArr, str2, strArr2, str3, str4, str5);
            count = cursorQuery.getCount();
            cursorQuery.close();
            return count;
        } catch (Exception e) {
            LOGGER.w("failed to execute count query. cause: " + e.getMessage());
            return count;
        }
    }

    @Override // cn.leancloud.im.DatabaseDelegate
    public LCIMMessageStorage.MessageQueryResult queryMessages(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(LCIMMessageStorage.MESSAGE_TABLE, strArr, str, strArr2, str2, str3, str4, str5);
            if (cursorQuery.moveToFirst()) {
                while (!cursorQuery.isAfterLast()) {
                    LCIMMessage lCIMMessageCreateMessageFromCursor = createMessageFromCursor(cursorQuery);
                    boolean z = cursorQuery.getInt(cursorQuery.getColumnIndex(LCIMMessageStorage.COLUMN_BREAKPOINT)) != 0;
                    arrayList.add(lCIMMessageCreateMessageFromCursor);
                    arrayList2.add(Boolean.valueOf(z));
                    cursorQuery.moveToNext();
                }
            }
            cursorQuery.close();
        } catch (Exception e) {
            LOGGER.w("failed to execute message query. cause: " + e.getMessage());
        }
        LCIMMessageStorage.MessageQueryResult messageQueryResult = new LCIMMessageStorage.MessageQueryResult();
        messageQueryResult.messages = arrayList;
        messageQueryResult.breakpoints = arrayList2;
        return messageQueryResult;
    }

    @Override // cn.leancloud.im.DatabaseDelegate
    public List<LCIMConversation> rawQueryConversations(String str, String[] strArr) {
        LinkedList linkedList = new LinkedList();
        try {
            Cursor cursorRawQuery = this.dbHelper.getReadableDatabase().rawQuery(str, strArr);
            if (cursorRawQuery.moveToFirst()) {
                while (!cursorRawQuery.isAfterLast()) {
                    linkedList.add(parseConversationFromCursor(cursorRawQuery));
                    cursorRawQuery.moveToNext();
                }
            } else {
                LOGGER.d("rawQuery cursor is empty.");
            }
            cursorRawQuery.close();
        } catch (Exception e) {
            LOGGER.w("failed to execute raw query. cause: " + e.getMessage());
        }
        return linkedList;
    }

    @Override // cn.leancloud.im.DatabaseDelegate
    public int update(String str, Map<String, Object> map, String str2, String[] strArr) {
        try {
            return this.dbHelper.getWritableDatabase().update(str, transferMap(map), str2, strArr);
        } catch (Exception e) {
            LOGGER.w("failed to execute update instrument. cause: " + e.getMessage());
            return 0;
        }
    }
}
