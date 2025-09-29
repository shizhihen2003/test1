package com.hyphenate.chat.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import cn.leancloud.LCStatus;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.im.v2.LCIMMessageStorage;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.util.EMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

/* loaded from: classes2.dex */
public class EMDBManager {
    private static final String A = "isblocked";
    private static final String B = "max_users";
    private static final String C = "chatroom";
    private static final String D = "name";
    private static final String E = "nick";
    private static final String F = "desc";
    private static final String G = "owner";
    private static final String H = "members";
    private static final String I = "members_size";
    private static final String J = "isblocked";
    private static final String K = "max_users";
    private static final String L = "unreadcount";
    private static final String M = "username";
    private static final String N = "count";
    private static final String O = "token";
    private static final String P = "username";
    private static final String Q = "value";
    private static final String R = "saved_time";
    private static final String S = "contact";
    private static final String T = "jid";
    private static final String U = "username";
    private static final String V = "nick";
    private static final String W = "black_list";
    private static final String X = "username";
    private static final String Y = "conversation_list";
    private static final String Z = "username";
    public static final String a = "_emmsg.db";
    private static final String aa = "groupname";
    private static final String ab = "ext";
    private static final String ac = "conversation_type";
    private static final String ad = "porting";
    private static final String ae = "done";
    private static final String af = "create table chat (_id integer primary key autoincrement, msgid text, msgtime integer, msgdir integer, isacked integer, isdelivered integer, status integer,participant text not null, islistened integer, msgbody text not null,msgtype integer, groupname text);";
    private static final String ag = "create table emgroup (name text primary key, jid text not null, nick text not null, owner text not null, modifiedtime integer, ispublic integer, desc text, members_size integer, isblocked integer, members text, max_users integer);";
    private static final String ah = "create table chatroom (name text primary key, nick text, owner text, desc text, members_size integer, isblocked integer, members text, max_users integer);";
    private static final String ai = "create table unreadcount (username text primary key, count integer);";
    private static final String aj = "create table token (username text primary key, value text, saved_time integer);";
    private static final String ak = "create table contact (jid text primary key, username text, nick );";
    private static final String al = "create table black_list (username text primary key);";
    private static final String am = "create table if not exists conversation_list (username text primary key, groupname text, ext text, conversation_type integer);";
    private static final String an = "create table if not exists porting (done integer)";
    private static EMDBManager ao = null;
    public static final String b = "msgbody";
    public static final String c = "status";
    private static String d = "EMDBManager";
    private static final int e = 13;
    private static final String f = "chat";
    private static final String g = "_id";
    private static final String h = "msgid";
    private static final String i = "msgtime";
    private static final String j = "msgdir";
    private static final String k = "participant";
    private static final String l = "groupname";
    private static final String m = "isacked";
    private static final String n = "isdelivered";
    private static final String o = "islistened";
    private static final String p = "msgtype";
    private static final String q = "emgroup";
    private static final String r = "name";
    private static final String s = "nick";
    private static final String t = "desc";
    private static final String u = "owner";
    private static final String v = "members";
    private static final String w = "members_size";
    private static final String x = "modifiedtime";
    private static final String y = "jid";
    private static final String z = "ispublic";
    private Context ar;
    private boolean ap = true;
    private String aq = null;
    private boolean as = false;
    private EMChatConfigPrivate at = null;
    private a au = null;

    public static class EMChatDBOpenHelper extends SQLiteOpenHelper {
        private static EMChatDBOpenHelper instance;
        private String username;

        private EMChatDBOpenHelper(Context context, String str) {
            super(context, str + EMDBManager.a, (SQLiteDatabase.CursorFactory) null, 13);
            this.username = str;
            EMLog.d(EMDBManager.d, "created chatdb for :" + str);
        }

        private void addConversation(SQLiteDatabase sQLiteDatabase, String str, boolean z) throws SQLException {
            try {
                EMLog.d(EMDBManager.d, "add converstion with:" + str);
                String str2 = !z ? "username" : "groupname";
                sQLiteDatabase.execSQL("insert into conversation_list (" + str2 + ") select ? where not exists (select null from " + EMDBManager.Y + " where " + str2 + " = ?)", new String[]{str, str});
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void clearContactTable_v10(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                EMLog.d(EMDBManager.d, "add converstion with:" + this.username);
                sQLiteDatabase.execSQL("delete from contact", new String[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public static synchronized void closeDB() {
            EMChatDBOpenHelper eMChatDBOpenHelper = instance;
            if (eMChatDBOpenHelper != null) {
                try {
                    eMChatDBOpenHelper.getWritableDatabase().close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                instance = null;
            }
        }

        public static void createMigrateTable(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                sQLiteDatabase.execSQL(EMDBManager.an);
            } catch (Exception unused) {
            }
        }

        private void dropDB(SQLiteDatabase sQLiteDatabase) throws SQLException {
            try {
                sQLiteDatabase.execSQL("drop table chat");
                sQLiteDatabase.execSQL("drop table emgroup");
                sQLiteDatabase.execSQL("drop table unreadcount");
                sQLiteDatabase.execSQL("drop table token");
                sQLiteDatabase.execSQL("drop table contact");
                sQLiteDatabase.execSQL("drop table black_list");
                sQLiteDatabase.execSQL("drop table conversation_list");
            } catch (Exception unused) {
            }
        }

        public static synchronized EMChatDBOpenHelper getInstance(Context context, String str) {
            try {
                if (instance == null) {
                    instance = new EMChatDBOpenHelper(context, str);
                }
            } catch (Throwable th) {
                throw th;
            }
            return instance;
        }

        private boolean importBlackList(SQLiteDatabase sQLiteDatabase) {
            EMLog.d(EMDBManager.d, "importBlackList");
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from black_list", null);
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        if (!cursorRawQuery.isClosed()) {
                            cursorRawQuery.close();
                        }
                        return true;
                    }
                    ArrayList arrayList = new ArrayList();
                    do {
                        arrayList.add(cursorRawQuery.getString(0));
                    } while (cursorRawQuery.moveToNext());
                    EMDBManager.a().at.a(arrayList);
                    if (!cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return true;
                } catch (Exception e) {
                    EMLog.e(EMDBManager.d, "migrateToOneSDK..." + e.getMessage());
                    if (0 != 0 && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        }

        private boolean importChatRooms(SQLiteDatabase sQLiteDatabase) {
            EMLog.d(EMDBManager.d, "importChatRooms");
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from chatroom", new String[0]);
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        if (!cursorRawQuery.isClosed()) {
                            cursorRawQuery.close();
                        }
                        return true;
                    }
                    do {
                        EMDBManager.f(cursorRawQuery);
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    if (!cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return true;
                } catch (Exception e) {
                    EMLog.e(EMDBManager.d, "migrateToOneSDK..." + e.getMessage());
                    e.printStackTrace();
                    if (0 != 0 && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        }

        private boolean importContacts(SQLiteDatabase sQLiteDatabase) {
            EMLog.d(EMDBManager.d, "importContacts");
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from contact", null);
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        if (!cursorRawQuery.isClosed()) {
                            cursorRawQuery.close();
                        }
                        return true;
                    }
                    ArrayList arrayList = new ArrayList();
                    do {
                        arrayList.add(cursorRawQuery.getString(1));
                    } while (cursorRawQuery.moveToNext());
                    EMDBManager.a().at.b(arrayList);
                    if (!cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return true;
                } catch (Exception e) {
                    EMLog.e(EMDBManager.d, "migrateToOneSDK..." + e.getMessage());
                    if (0 == 0 || cursor.isClosed()) {
                        return false;
                    }
                    cursor.close();
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        }

        private boolean importConversations(SQLiteDatabase sQLiteDatabase) {
            EMLog.d(EMDBManager.d, "importConversations");
            Cursor cursor = null;
            try {
                try {
                    new ArrayList();
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from conversation_list", null);
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        if (!cursorRawQuery.isClosed()) {
                            cursorRawQuery.close();
                        }
                        return true;
                    }
                    new ArrayList();
                    do {
                        boolean z = !cursorRawQuery.isNull(cursorRawQuery.getColumnIndex("groupname"));
                        EMDBManager.b(cursorRawQuery.getString(!z ? cursorRawQuery.getColumnIndex("username") : cursorRawQuery.getColumnIndex("groupname")), (!z ? EMConversation.EMConversationType.Chat : EMConversation.EMConversationType.GroupChat).ordinal(), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ext")));
                    } while (cursorRawQuery.moveToNext());
                    if (!cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return true;
                } catch (Exception e) {
                    EMLog.e(EMDBManager.d, "migrateToOneSDK..." + e.getMessage());
                    if (0 == 0 || cursor.isClosed()) {
                        return false;
                    }
                    cursor.close();
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        }

        private boolean importGroups(SQLiteDatabase sQLiteDatabase) {
            EMLog.d(EMDBManager.d, "importGroups");
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from emgroup", new String[0]);
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        if (!cursorRawQuery.isClosed()) {
                            cursorRawQuery.close();
                        }
                        return true;
                    }
                    do {
                        EMDBManager.e(cursorRawQuery);
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    if (!cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return true;
                } catch (Exception e) {
                    EMLog.e(EMDBManager.d, "migrateToOneSDK..." + e.getMessage());
                    e.printStackTrace();
                    if (0 != 0 && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        }

        private boolean importMessages(SQLiteDatabase sQLiteDatabase) {
            EMLog.d(EMDBManager.d, "importMessages");
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM chat", null);
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        if (!cursorRawQuery.isClosed()) {
                            cursorRawQuery.close();
                        }
                        return true;
                    }
                    ArrayList arrayList = new ArrayList();
                    do {
                        try {
                            arrayList.add(EMDBManager.d(cursorRawQuery));
                        } catch (Exception unused) {
                            EMLog.d(EMDBManager.d, "failed to load msg: " + cursorRawQuery.getString(cursorRawQuery.getColumnIndex(EMDBManager.b)));
                        }
                        if (arrayList.size() >= 1000) {
                            EMClient.getInstance().chatManager().importMessages(arrayList);
                            arrayList.clear();
                        }
                    } while (cursorRawQuery.moveToNext());
                    if (arrayList.size() > 0) {
                        EMClient.getInstance().chatManager().importMessages(arrayList);
                        arrayList.clear();
                    }
                    cursorRawQuery.close();
                    if (!cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return true;
                } catch (Exception e) {
                    EMLog.e(EMDBManager.d, "migrateToOneSDK..." + e.getMessage());
                    if (0 == 0 || cursor.isClosed()) {
                        return false;
                    }
                    cursor.close();
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        }

        private boolean importUnread(SQLiteDatabase sQLiteDatabase) {
            EMLog.d(EMDBManager.d, "importUnread");
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from unreadcount", null);
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        if (!cursorRawQuery.isClosed()) {
                            cursorRawQuery.close();
                        }
                        return true;
                    }
                    do {
                        EMDBManager.a().at.a(cursorRawQuery.getString(0), cursorRawQuery.getInt(1));
                    } while (cursorRawQuery.moveToNext());
                    if (!cursorRawQuery.isClosed()) {
                        cursorRawQuery.close();
                    }
                    return true;
                } catch (Exception e) {
                    EMLog.e(EMDBManager.d, "migrateToOneSDK..." + e.getMessage());
                    if (0 != 0 && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        }

        private void initializeConversation(SQLiteDatabase sQLiteDatabase) throws SQLException {
            EMLog.d(EMDBManager.d, "initializeConversation");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select distinct participant from chat where groupname is null", null);
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        arrayList.add(cursorRawQuery.getString(0));
                    } while (cursorRawQuery.moveToNext());
                }
                cursorRawQuery.close();
                Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("select distinct groupname from chat where groupname is not null", null);
                if (cursorRawQuery2.moveToFirst()) {
                    do {
                        arrayList2.add(cursorRawQuery2.getString(0));
                    } while (cursorRawQuery2.moveToNext());
                }
                cursorRawQuery2.close();
                EMLog.d(EMDBManager.d, "load participants size:" + arrayList.size());
            } catch (Exception e) {
                e.printStackTrace();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                addConversation(sQLiteDatabase, (String) it.next(), false);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                addConversation(sQLiteDatabase, (String) it2.next(), true);
            }
        }

        private boolean isColumnExist(SQLiteDatabase sQLiteDatabase, String str, String str2) {
            boolean z = false;
            Cursor cursorRawQuery = null;
            try {
                try {
                    cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
                    if (cursorRawQuery != null) {
                        if (cursorRawQuery.getColumnIndex(str2) != -1) {
                            z = true;
                        }
                    }
                } catch (Exception e) {
                    EMLog.e(EMDBManager.d, "checkColumnExists..." + e.getMessage());
                    if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                    }
                }
                return z;
            } finally {
                if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
            }
        }

        private void migrateFrom10To12(SQLiteDatabase sQLiteDatabase) {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from conversation_list", null);
            if (!cursorRawQuery.moveToFirst()) {
                cursorRawQuery.close();
                return;
            }
            do {
                String str = "groupname";
                boolean z = !cursorRawQuery.isNull(cursorRawQuery.getColumnIndex("groupname"));
                int iOrdinal = EMConversation.EMConversationType.Chat.ordinal();
                if (z) {
                    iOrdinal = EMConversation.EMConversationType.GroupChat.ordinal();
                } else {
                    str = "username";
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put(EMDBManager.ac, Integer.valueOf(iOrdinal));
                sQLiteDatabase.update(EMDBManager.Y, contentValues, str + " = ?", new String[]{cursorRawQuery.getString(cursorRawQuery.getColumnIndex(str))});
            } while (cursorRawQuery.moveToNext());
            cursorRawQuery.close();
        }

        public static boolean migrationFinished(SQLiteDatabase sQLiteDatabase) {
            boolean z = false;
            try {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from porting", new String[0]);
                if (cursorRawQuery != null) {
                    if (cursorRawQuery.moveToFirst()) {
                        boolean z2 = true;
                        if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(EMDBManager.ae)) != 1) {
                            z2 = false;
                        }
                        cursorRawQuery.close();
                        z = z2;
                    } else {
                        cursorRawQuery.close();
                    }
                }
            } catch (Exception unused) {
            }
            return z;
        }

        public static boolean setMigrationDone(SQLiteDatabase sQLiteDatabase) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(EMDBManager.ae, (Integer) 1);
                return sQLiteDatabase.replace(EMDBManager.ad, null, contentValues) != -1;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public void migrateToOneSDK(SQLiteDatabase sQLiteDatabase) throws SQLException {
            EMLog.d(EMDBManager.d, "---->start migrate");
            createMigrateTable(sQLiteDatabase);
            if (migrationFinished(sQLiteDatabase)) {
                return;
            }
            boolean z = (!importMessages(sQLiteDatabase)) | (!importConversations(sQLiteDatabase)) | (!importGroups(sQLiteDatabase)) | (!importBlackList(sQLiteDatabase)) | (!importContacts(sQLiteDatabase)) | (!importUnread(sQLiteDatabase));
            EMClient.getInstance().chatManager().loadAllConversations();
            if (!z) {
                EMLog.d(EMDBManager.d, "---->finished migrate");
                z |= !setMigrationDone(sQLiteDatabase);
            }
            if (!z) {
                dropDB(sQLiteDatabase);
            }
            String str = EMDBManager.d;
            StringBuilder sb = new StringBuilder();
            sb.append("DB migration: ");
            sb.append(!z ? "success" : "fail");
            EMLog.d(str, sb.toString());
            EMDBManager.h();
            if (EMDBManager.a().au != null) {
                EMDBManager.a().au.onMigrationFinish(!z);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
            String unused = EMDBManager.d;
            StringBuilder sb = new StringBuilder();
            sb.append("Upgrading from version ");
            sb.append(i);
            sb.append(" to ");
            sb.append(i2);
            if (i < 2) {
                sQLiteDatabase.execSQL(EMDBManager.ai);
            }
            if (i < 3) {
                sQLiteDatabase.execSQL(EMDBManager.aj);
                sQLiteDatabase.execSQL(EMDBManager.ak);
            }
            if (i < 4) {
                try {
                    sQLiteDatabase.delete(EMDBManager.O, "username = ?", new String[]{this.username});
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (i < 5) {
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE chat ADD COLUMN isdelivered integer ;");
                    EMLog.d(EMDBManager.d, "db upgrade to vervison 5");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (i < 6) {
                sQLiteDatabase.execSQL(EMDBManager.al);
                sQLiteDatabase.execSQL("ALTER TABLE chat ADD COLUMN islistened integer ;");
            }
            if (i < 7) {
                sQLiteDatabase.execSQL("ALTER TABLE emgroup ADD COLUMN members_size INTEGER ;");
            }
            if (i < 8) {
                sQLiteDatabase.execSQL("ALTER TABLE emgroup ADD COLUMN isblocked INTEGER ;");
            }
            if (i < 9) {
                sQLiteDatabase.execSQL("ALTER TABLE emgroup ADD COLUMN max_users INTEGER ;");
            }
            if (i < 10) {
                sQLiteDatabase.execSQL(EMDBManager.am);
                initializeConversation(sQLiteDatabase);
                clearContactTable_v10(sQLiteDatabase);
                EMDBManager.a().as = true;
            }
            if (i < 12) {
                sQLiteDatabase.execSQL(EMDBManager.ah);
                if (EMDBManager.a().at.l().equals("dewmobile#kuaiya")) {
                    try {
                        sQLiteDatabase.execSQL(EMDBManager.am);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                if (!isColumnExist(sQLiteDatabase, EMDBManager.Y, EMDBManager.ac)) {
                    sQLiteDatabase.execSQL("ALTER TABLE conversation_list ADD COLUMN conversation_type INTEGER ;");
                }
                sQLiteDatabase.execSQL("ALTER TABLE chat ADD COLUMN msgtype INTEGER ;");
                migrateFrom10To12(sQLiteDatabase);
            }
            if (i < 13) {
                migrateToOneSDK(sQLiteDatabase);
            }
        }
    }

    public interface a {
        void onMigrationFinish(boolean z);
    }

    private EMDBManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004e A[PHI: r2
      0x004e: PHI (r2v9 com.hyphenate.chat.EMMessage$Status) = 
      (r2v0 com.hyphenate.chat.EMMessage$Status)
      (r2v1 com.hyphenate.chat.EMMessage$Status)
      (r2v2 com.hyphenate.chat.EMMessage$Status)
      (r2v3 com.hyphenate.chat.EMMessage$Status)
     binds: [B:7:0x004c, B:10:0x0058, B:13:0x0061, B:16:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.hyphenate.chat.EMMessage d(android.database.Cursor r4) {
        /*
            java.lang.String r0 = "msgbody"
            int r0 = r4.getColumnIndex(r0)
            java.lang.String r0 = r4.getString(r0)
            com.hyphenate.chat.EMMessage r0 = com.hyphenate.chat.MessageEncoder.getMsgFromJson(r0)
            java.lang.String r1 = "msgid"
            int r1 = r4.getColumnIndex(r1)
            java.lang.String r1 = r4.getString(r1)
            r0.setMsgId(r1)
            java.lang.String r1 = "msgtime"
            int r1 = r4.getColumnIndex(r1)
            long r1 = r4.getLong(r1)
            r0.setMsgTime(r1)
            java.lang.String r1 = "msgdir"
            int r1 = r4.getColumnIndex(r1)
            int r1 = r4.getInt(r1)
            if (r1 != 0) goto L37
            com.hyphenate.chat.EMMessage$Direct r1 = com.hyphenate.chat.EMMessage.Direct.SEND
            goto L39
        L37:
            com.hyphenate.chat.EMMessage$Direct r1 = com.hyphenate.chat.EMMessage.Direct.RECEIVE
        L39:
            r0.setDirection(r1)
            java.lang.String r1 = "status"
            int r1 = r4.getColumnIndex(r1)
            int r1 = r4.getInt(r1)
            com.hyphenate.chat.EMMessage$Status r2 = com.hyphenate.chat.EMMessage.Status.CREATE
            int r3 = r2.ordinal()
            if (r1 != r3) goto L52
        L4e:
            r0.setStatus(r2)
            goto L6d
        L52:
            com.hyphenate.chat.EMMessage$Status r2 = com.hyphenate.chat.EMMessage.Status.INPROGRESS
            int r3 = r2.ordinal()
            if (r1 != r3) goto L5b
            goto L4e
        L5b:
            com.hyphenate.chat.EMMessage$Status r2 = com.hyphenate.chat.EMMessage.Status.SUCCESS
            int r3 = r2.ordinal()
            if (r1 != r3) goto L64
            goto L4e
        L64:
            com.hyphenate.chat.EMMessage$Status r2 = com.hyphenate.chat.EMMessage.Status.FAIL
            int r3 = r2.ordinal()
            if (r1 != r3) goto L6d
            goto L4e
        L6d:
            java.lang.String r1 = "isacked"
            int r1 = r4.getColumnIndex(r1)
            int r1 = r4.getInt(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L7d
            r1 = r3
            goto L7e
        L7d:
            r1 = r2
        L7e:
            r0.setAcked(r1)
            java.lang.String r1 = "isdelivered"
            int r1 = r4.getColumnIndex(r1)
            int r1 = r4.getInt(r1)
            if (r1 == 0) goto L8f
            r1 = r3
            goto L90
        L8f:
            r1 = r2
        L90:
            r0.setDeliverAcked(r1)
            java.lang.String r1 = "islistened"
            int r1 = r4.getColumnIndex(r1)
            int r1 = r4.getInt(r1)
            if (r1 != r3) goto La0
            goto La1
        La0:
            r3 = r2
        La1:
            r0.setListened(r3)
            r0.setUnread(r2)
            java.lang.String r1 = "groupname"
            int r1 = r4.getColumnIndex(r1)
            java.lang.String r1 = r4.getString(r1)
            if (r1 != 0) goto Lb9
            com.hyphenate.chat.EMMessage$ChatType r4 = com.hyphenate.chat.EMMessage.ChatType.Chat
            r0.setChatType(r4)
            goto Ld6
        Lb9:
            java.lang.String r2 = "msgtype"
            int r2 = r4.getColumnIndex(r2)
            int r4 = r4.getInt(r2)
            com.hyphenate.chat.EMMessage$ChatType r2 = com.hyphenate.chat.EMMessage.ChatType.GroupChat
            r0.setChatType(r2)
            com.hyphenate.chat.EMMessage$ChatType r2 = com.hyphenate.chat.EMMessage.ChatType.ChatRoom
            int r3 = r2.ordinal()
            if (r4 != r3) goto Ld3
            r0.setChatType(r2)
        Ld3:
            r0.setTo(r1)
        Ld6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyphenate.chat.core.EMDBManager.d(android.database.Cursor):com.hyphenate.chat.EMMessage");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Cursor cursor) throws Exception {
        String string = cursor.getString(cursor.getColumnIndex(Conversation.NAME));
        int i2 = cursor.getInt(cursor.getColumnIndex(z)) == 0 ? 1 : 2;
        String string2 = cursor.getString(cursor.getColumnIndex("nick"));
        String string3 = cursor.getString(cursor.getColumnIndex(LCStatus.ATTR_OWNER));
        String string4 = cursor.getString(cursor.getColumnIndex("desc"));
        boolean z2 = cursor.getInt(cursor.getColumnIndex("isblocked")) != 0;
        int i3 = cursor.getInt(cursor.getColumnIndex("max_users"));
        StringTokenizer stringTokenizer = new StringTokenizer(cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MEMBERS)), ",");
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        ao.at.a(string, i2, string3, string2, string4, arrayList, z2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h() {
        ao.at.w();
    }

    public int a(String str) {
        try {
            Cursor cursorRawQuery = EMChatDBOpenHelper.getInstance(this.ar, this.aq).getReadableDatabase().rawQuery("select count from unreadcount where username = ?", new String[]{str});
            int i2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("count")) : 0;
            cursorRawQuery.close();
            if (i2 < 0) {
                return 0;
            }
            return i2;
        } catch (Exception unused) {
            return 0;
        }
    }

    public void c() {
        try {
            EMChatDBOpenHelper.getInstance(this.ar, this.aq).getWritableDatabase();
            ao.b();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Cursor cursor) throws Exception {
        String string = cursor.getString(cursor.getColumnIndex(Conversation.NAME));
        String string2 = cursor.getString(cursor.getColumnIndex("nick"));
        String string3 = cursor.getString(cursor.getColumnIndex(LCStatus.ATTR_OWNER));
        String string4 = cursor.getString(cursor.getColumnIndex("desc"));
        int i2 = cursor.getInt(cursor.getColumnIndex("max_users"));
        StringTokenizer stringTokenizer = new StringTokenizer(cursor.getString(cursor.getColumnIndex(LCIMMessageStorage.COLUMN_MEMBERS)), ",");
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        ao.at.a(string, string3, string2, string4, arrayList, i2);
    }

    public long a(String str, boolean z2) {
        try {
            Cursor cursorRawQuery = EMChatDBOpenHelper.getInstance(this.ar, this.aq).getWritableDatabase().rawQuery("select count(*) as msgCount from chat where " + (!z2 ? k : "groupname") + " = ?", new String[]{str});
            if (!cursorRawQuery.moveToFirst()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j2 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public synchronized void b() {
        try {
            EMChatDBOpenHelper.closeDB();
            EMLog.d(d, "close msg db");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public List<String> d() {
        Cursor cursorRawQuery;
        ArrayList arrayList = new ArrayList();
        try {
            cursorRawQuery = EMChatDBOpenHelper.getInstance(this.ar, this.aq).getReadableDatabase().rawQuery("select * from unreadcount", new String[0]);
        } catch (Exception unused) {
        }
        if (!cursorRawQuery.moveToFirst()) {
            cursorRawQuery.close();
            return arrayList;
        }
        do {
            String string = cursorRawQuery.getString(0);
            if (cursorRawQuery.getInt(1) > 0) {
                arrayList.add(string);
            }
        } while (cursorRawQuery.moveToNext());
        cursorRawQuery.close();
        return arrayList;
    }

    public boolean e() {
        return this.as;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, int i2, String str2) {
        ao.at.a(str, i2, str2);
    }

    public static synchronized EMDBManager a() {
        EMDBManager eMDBManager;
        eMDBManager = ao;
        if (eMDBManager == null) {
            EMLog.e(d, "Please login first!");
            throw new IllegalStateException("Please login first!");
        }
        return eMDBManager;
    }

    public void a(a aVar) {
        this.au = aVar;
    }

    public static synchronized void a(String str, EMChatConfigPrivate eMChatConfigPrivate) {
        EMLog.d(d, "initDB : " + str);
        EMDBManager eMDBManager = ao;
        if (eMDBManager != null) {
            String str2 = eMDBManager.aq;
            if (str2 != null && str2.equals(str)) {
                return;
            } else {
                ao.b();
            }
        }
        if (ao == null) {
            EMDBManager eMDBManager2 = new EMDBManager();
            ao = eMDBManager2;
            eMDBManager2.at = eMChatConfigPrivate;
            eMDBManager2.ar = EMClient.getInstance().getContext();
        }
        EMDBManager eMDBManager3 = ao;
        eMDBManager3.aq = str;
        eMDBManager3.ap = false;
    }
}
