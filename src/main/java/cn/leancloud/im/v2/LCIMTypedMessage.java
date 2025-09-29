package cn.leancloud.im.v2;

import cn.leancloud.im.v2.annotation.LCIMMessageType;
import cn.leancloud.json.JSON;
import cn.leancloud.json.JSONObject;
import cn.leancloud.util.FieldAttribute;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class LCIMTypedMessage extends LCIMMessage {
    private static final String KEY_MESSAGE_CONTENT = "msg";
    private static final String KEY_MESSAGE_FROM = "msg_from";
    private static final String KEY_MESSAGE_ID = "msg_mid";
    private static final String KEY_MESSAGE_TIMESTAMP = "msg_timestamp";
    static ConcurrentMap<Class<? extends LCIMTypedMessage>, Map<String, FieldAttribute>> fieldCache = new ConcurrentHashMap();
    private int messageType;

    public LCIMTypedMessage() {
        initMessageType();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0193 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void computeFieldAttribute(java.lang.Class r18) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.leancloud.im.v2.LCIMTypedMessage.computeFieldAttribute(java.lang.Class):void");
    }

    private static Field getField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static LCIMMessage getMessage(String str, String str2, String str3, String str4, long j, long j2, long j3) {
        LCIMMessage lCIMMessage = new LCIMMessage(str, str4, j, j2, j3);
        lCIMMessage.setMessageId(str2);
        lCIMMessage.setContent(str3);
        return LCIMMessageManagerHelper.parseTypedMessage(lCIMMessage);
    }

    private void initMessageType(int i) {
        this.messageType = i;
    }

    public static LCIMMessage parseMessage(String str, Map<String, Object> map) {
        if (map == null || !map.containsKey(KEY_MESSAGE_ID)) {
            return null;
        }
        try {
            String str2 = (String) map.get(KEY_MESSAGE_FROM);
            String str3 = (String) map.get("msg");
            Object obj = map.get(KEY_MESSAGE_TIMESTAMP);
            long jLongValue = obj instanceof Double ? ((Double) obj).longValue() : obj instanceof Number ? ((Number) obj).longValue() : ((Long) obj).longValue();
            String str4 = (String) map.get(KEY_MESSAGE_ID);
            LCIMMessage lCIMMessage = new LCIMMessage(str, str2, jLongValue, -1L);
            lCIMMessage.setMessageId(str4);
            lCIMMessage.setContent(str3);
            return LCIMMessageManagerHelper.parseTypedMessage(lCIMMessage);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // cn.leancloud.im.v2.LCIMMessage
    public boolean equals(Object obj) {
        return super.equals(obj) && this.messageType == ((LCIMTypedMessage) obj).messageType;
    }

    @Override // cn.leancloud.im.v2.LCIMMessage
    public final String getContent() throws SecurityException {
        if (!fieldCache.containsKey(getClass())) {
            computeFieldAttribute(getClass());
        }
        Map<String, FieldAttribute> map = fieldCache.get(getClass());
        if (map == null || map.size() < 1) {
            return super.getContent();
        }
        JSONObject jSONObjectCreate = JSONObject.Builder.create(null);
        jSONObjectCreate.put("_lctype", Integer.valueOf(getMessageType()));
        for (FieldAttribute fieldAttribute : map.values()) {
            jSONObjectCreate.put(fieldAttribute.getAliaName(), fieldAttribute.get(this));
        }
        return jSONObjectCreate.toJSONString();
    }

    public int getMessageType() {
        return this.messageType;
    }

    @Override // cn.leancloud.im.v2.LCIMMessage
    public int hashCode() {
        return super.hashCode();
    }

    @Override // cn.leancloud.im.v2.LCIMMessage
    public final void setContent(String str) throws SecurityException {
        Map map = (Map) JSON.parseObject(str, Map.class);
        if (!fieldCache.containsKey(getClass())) {
            computeFieldAttribute(getClass());
        }
        Map<String, FieldAttribute> map2 = fieldCache.get(getClass());
        if (map2 == null || map2.size() < 1) {
            super.setContent(str);
            return;
        }
        for (FieldAttribute fieldAttribute : map2.values()) {
            Object object = map.get(fieldAttribute.getAliaName());
            if ((object instanceof Map) && fieldAttribute.getFieldType() != null) {
                object = JSON.parseObject(JSON.toJSONString(object), fieldAttribute.getFieldType());
            }
            fieldAttribute.set(this, object);
        }
    }

    public void setMessageType(int i) {
        this.messageType = i;
    }

    private void initMessageType() {
        initMessageType(((LCIMMessageType) getClass().getAnnotation(LCIMMessageType.class)).type());
    }

    public LCIMTypedMessage(int i) {
        initMessageType(i);
    }
}
