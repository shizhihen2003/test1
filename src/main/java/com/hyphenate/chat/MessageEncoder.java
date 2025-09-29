package com.hyphenate.chat;

import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.EMLog;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class MessageEncoder {
    public static final String ATTR_ACTION = "action";
    public static final String ATTR_ADDRESS = "addr";
    public static final String ATTR_EXT = "ext";
    public static final String ATTR_FILENAME = "filename";
    public static final String ATTR_FILE_LENGTH = "file_length";
    public static final String ATTR_FROM = "from";
    public static final String ATTR_IMG_HEIGHT = "height";
    public static final String ATTR_IMG_WIDTH = "width";
    public static final String ATTR_LATITUDE = "lat";
    public static final String ATTR_LENGTH = "length";
    public static final String ATTR_LOCALURL = "localurl";
    public static final String ATTR_LONGITUDE = "lng";
    public static final String ATTR_MSG = "msg";
    public static final String ATTR_PARAM = "param";
    public static final String ATTR_SECRET = "secret";
    public static final String ATTR_SIZE = "size";
    public static final String ATTR_THUMBNAIL = "thumb";
    public static final String ATTR_THUMBNAIL_SECRET = "thumb_secret";
    public static final String ATTR_THUMB_LOCALURL = "thumblocalurl";
    public static final String ATTR_TO = "to";
    public static final String ATTR_TYPE = "type";
    private static final String ATTR_TYPE_CMD = "cmd";
    private static final String ATTR_TYPE_IMG = "img";
    private static final String ATTR_TYPE_LOCATION = "loc";
    private static final String ATTR_TYPE_TXT = "txt";
    private static final String ATTR_TYPE_VIDEO = "video";
    private static final String ATTR_TYPE_VOICE = "audio";
    private static final String ATTR_TYPE_file = "file";
    public static final String ATTR_URL = "url";
    private static final String TAG = "encoder";

    public static EMMessage getMsgFromJson(String str) {
        String str2;
        JSONObject jSONObject;
        EMContact eMContact;
        EMContact eMContact2;
        String str3;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            EMContact eMContact3 = new EMContact(jSONObject2.getString(ATTR_FROM));
            EMContact eMContact4 = new EMContact(jSONObject2.getString(ATTR_TO));
            JSONArray jSONArray = jSONObject2.getJSONArray("bodies");
            if (jSONArray.length() < 1) {
                EMLog.d(TAG, "wrong msg without body");
                return null;
            }
            JSONObject jSONObject3 = jSONArray.getJSONObject(0);
            String string = jSONObject3.getString("type");
            EMMessage.Type type = EMMessage.Type.TXT;
            if (!string.equals(ATTR_TYPE_TXT)) {
                if (string.equals(ATTR_TYPE_IMG)) {
                    type = EMMessage.Type.IMAGE;
                } else if (string.equals("file")) {
                    type = EMMessage.Type.FILE;
                } else if (string.equals(ATTR_TYPE_VIDEO)) {
                    type = EMMessage.Type.VIDEO;
                } else if (string.equals(ATTR_TYPE_VOICE)) {
                    type = EMMessage.Type.VOICE;
                } else if (string.equals(ATTR_TYPE_LOCATION)) {
                    type = EMMessage.Type.LOCATION;
                } else if (string.equals(ATTR_TYPE_CMD)) {
                    type = EMMessage.Type.CMD;
                }
            }
            EMMessage eMMessageCreateSendMessage = eMContact3.username.equals(EMClient.getInstance().getCurrentUser()) ? EMMessage.createSendMessage(type) : EMMessage.createReceiveMessage(type);
            if (string.equals(ATTR_TYPE_TXT)) {
                eMMessageCreateSendMessage.addBody(new EMTextMessageBody(jSONObject3.getString("msg").replaceAll("%22", "\"")));
                jSONObject = jSONObject2;
                eMContact = eMContact3;
                eMContact2 = eMContact4;
                str2 = "msg";
            } else {
                str2 = "msg";
                jSONObject = jSONObject2;
                eMContact = eMContact3;
                eMContact2 = eMContact4;
                if (string.equals(ATTR_TYPE_IMG)) {
                    String string2 = jSONObject3.getString(ATTR_URL);
                    EMImageMessageBody eMImageMessageBody = new EMImageMessageBody(jSONObject3.getString(ATTR_FILENAME), string2, jSONObject3.has(ATTR_THUMBNAIL) ? jSONObject3.getString(ATTR_THUMBNAIL) : string2);
                    if (jSONObject3.has(ATTR_LOCALURL)) {
                        eMImageMessageBody.setLocalUrl(jSONObject3.getString(ATTR_LOCALURL));
                    }
                    if (jSONObject3.has(ATTR_SECRET)) {
                        eMImageMessageBody.setSecret(jSONObject3.getString(ATTR_SECRET));
                    }
                    if (jSONObject3.has(ATTR_THUMBNAIL_SECRET)) {
                        eMImageMessageBody.setThumbnailSecret(jSONObject3.getString(ATTR_THUMBNAIL_SECRET));
                    }
                    if (jSONObject3.has(ATTR_SIZE)) {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject(ATTR_SIZE);
                        eMImageMessageBody.setSize(jSONObject4.getInt("width"), jSONObject4.getInt("height"));
                    }
                    eMMessageCreateSendMessage.addBody(eMImageMessageBody);
                } else if (string.equals("file")) {
                    EMNormalFileMessageBody eMNormalFileMessageBody = new EMNormalFileMessageBody(jSONObject3.getString(ATTR_FILENAME), jSONObject3.getString(ATTR_URL));
                    eMNormalFileMessageBody.setFileLength(Integer.parseInt(jSONObject3.getString(ATTR_FILE_LENGTH)));
                    if (jSONObject3.has(ATTR_LOCALURL)) {
                        eMNormalFileMessageBody.setLocalUrl(jSONObject3.getString(ATTR_LOCALURL));
                    }
                    if (jSONObject3.has(ATTR_SECRET)) {
                        eMNormalFileMessageBody.setSecret(jSONObject3.getString(ATTR_SECRET));
                    }
                    eMMessageCreateSendMessage.addBody(eMNormalFileMessageBody);
                } else if (string.equals(ATTR_TYPE_VIDEO)) {
                    EMVideoMessageBody eMVideoMessageBody = new EMVideoMessageBody(jSONObject3.getString(ATTR_FILENAME), jSONObject3.getString(ATTR_URL), jSONObject3.getString(ATTR_THUMBNAIL), jSONObject3.getInt(ATTR_LENGTH));
                    if (jSONObject3.has(ATTR_LOCALURL)) {
                        eMVideoMessageBody.setLocalUrl(jSONObject3.getString(ATTR_LOCALURL));
                    }
                    if (jSONObject3.has(ATTR_FILE_LENGTH)) {
                        eMVideoMessageBody.setFileLength(jSONObject3.getLong(ATTR_FILE_LENGTH));
                    }
                    if (jSONObject3.has(ATTR_THUMB_LOCALURL)) {
                        eMVideoMessageBody.setLocalThumb(jSONObject3.getString(ATTR_THUMB_LOCALURL));
                    }
                    if (jSONObject3.has(ATTR_SECRET)) {
                        eMVideoMessageBody.setSecret(jSONObject3.getString(ATTR_SECRET));
                    }
                    if (jSONObject3.has(ATTR_THUMBNAIL_SECRET)) {
                        eMVideoMessageBody.setThumbnailSecret(jSONObject3.getString(ATTR_THUMBNAIL_SECRET));
                    }
                    if (jSONObject3.has(ATTR_SIZE)) {
                        JSONObject jSONObject5 = jSONObject3.getJSONObject(ATTR_SIZE);
                        eMVideoMessageBody.setThumbnailSize(jSONObject5.getInt("width"), jSONObject5.getInt("height"));
                    }
                    eMMessageCreateSendMessage.addBody(eMVideoMessageBody);
                } else if (string.equals(ATTR_TYPE_VOICE)) {
                    EMVoiceMessageBody eMVoiceMessageBody = new EMVoiceMessageBody(jSONObject3.getString(ATTR_FILENAME), jSONObject3.getString(ATTR_URL), jSONObject3.getInt(ATTR_LENGTH));
                    if (jSONObject3.has(ATTR_LOCALURL)) {
                        eMVoiceMessageBody.setLocalUrl(jSONObject3.getString(ATTR_LOCALURL));
                    }
                    if (jSONObject3.has(ATTR_SECRET)) {
                        eMVoiceMessageBody.setSecret(jSONObject3.getString(ATTR_SECRET));
                    }
                    eMMessageCreateSendMessage.addBody(eMVoiceMessageBody);
                } else if (string.equals(ATTR_TYPE_LOCATION)) {
                    eMMessageCreateSendMessage.addBody(new EMLocationMessageBody(jSONObject3.getString(ATTR_ADDRESS), jSONObject3.getDouble(ATTR_LATITUDE), jSONObject3.getDouble(ATTR_LONGITUDE)));
                } else {
                    string.equals(ATTR_TYPE_CMD);
                }
            }
            if (eMMessageCreateSendMessage != null) {
                eMMessageCreateSendMessage.setTo(eMContact2.getUsername());
                eMMessageCreateSendMessage.setFrom(eMContact.getUsername());
            }
            JSONObject jSONObject6 = jSONObject;
            if (jSONObject6.has(ATTR_EXT)) {
                JSONObject jSONObject7 = jSONObject6.getJSONObject(ATTR_EXT);
                Iterator<String> itKeys = jSONObject7.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject7.get(next);
                    if (obj instanceof String) {
                        eMMessageCreateSendMessage.setAttribute(next, (String) obj);
                    } else if (obj instanceof Integer) {
                        eMMessageCreateSendMessage.setAttribute(next, ((Integer) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        eMMessageCreateSendMessage.setAttribute(next, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof JSONObject) {
                        eMMessageCreateSendMessage.setAttribute(next, (JSONObject) obj);
                    } else if (obj instanceof JSONArray) {
                        eMMessageCreateSendMessage.setAttribute(next, (JSONArray) obj);
                    } else {
                        str3 = str2;
                        EMLog.e(str3, "unknow additonal msg attr:" + obj.getClass().getName());
                        str2 = str3;
                    }
                    str3 = str2;
                    str2 = str3;
                }
            }
            return eMMessageCreateSendMessage;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
