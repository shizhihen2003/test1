package cn.leancloud.session;

import cn.leancloud.core.AppConfiguration;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.StringUtil;

/* loaded from: classes.dex */
public class MessageReceiptCache {
    private static final String MESSAGE_ZONE = "com.avoscloud.chat.receipt.";
    private static final String QUEUE_KEY = "com.avoscloud.chat.message.receipt";

    public static void add(String str, String str2, Object obj) {
        String jSONString = JSON.toJSONString(obj);
        AppConfiguration.getDefaultSetting().saveString(MESSAGE_ZONE + str, QUEUE_KEY + str2, jSONString);
    }

    public static void clean(String str) {
        AppConfiguration.getDefaultSetting().removeKeyZone(MESSAGE_ZONE + str);
    }

    public static Object get(String str, String str2) {
        String string = AppConfiguration.getDefaultSetting().getString(MESSAGE_ZONE + str, QUEUE_KEY + str2, null);
        AppConfiguration.getDefaultSetting().removeKey(MESSAGE_ZONE, QUEUE_KEY + str2);
        if (StringUtil.isEmpty(string)) {
            return null;
        }
        return JSON.parse(string);
    }
}
