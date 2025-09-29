package cn.leancloud.push;

import cn.leancloud.LCLogger;
import cn.leancloud.LCStatus;
import cn.leancloud.core.AppConfiguration;
import cn.leancloud.core.LeanCloud;
import cn.leancloud.json.JSON;
import cn.leancloud.json.JSONObject;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import com.facebook.common.util.UriUtil;
import com.hyphenate.chat.MessageEncoder;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public abstract class LCNotificationManager {
    private static final String AV_PUSH_SERVICE_APP_DATA = "AV_PUSH_SERVICE_APP_DATA";
    private static final String ICON_KEY = "_notification_icon";
    private static final LCLogger LOGGER = LogUtil.getLogger(LCNotificationManager.class);
    private static final String PUSH_MESSAGE_DEPOT = "com.avos.push.message";
    private final ConcurrentMap<String, String> defaultPushCallback = new ConcurrentHashMap();
    protected final Map<String, String> processedMessages = new ConcurrentHashMap();
    private int notificationIcon = 0;

    public LCNotificationManager() {
        readDataFromCache();
    }

    public static String getAction(String str) {
        return getJSONValue(str, MessageEncoder.ATTR_ACTION);
    }

    public static String getChannel(String str) {
        return getJSONValue(str, "_channel");
    }

    public static Date getExpiration(String str) {
        String string;
        try {
            string = JSON.parseObject(str).getString("_expiration_time");
        } catch (Exception unused) {
            string = "";
        }
        if (StringUtil.isEmpty(string)) {
            return null;
        }
        return StringUtil.dateFromString(string);
    }

    public static String getJSONValue(String str, String str2) {
        Object obj;
        Map map = (Map) JSON.parseObject(str, HashMap.class);
        if (map == null || map.isEmpty() || (obj = map.get(str2)) == null) {
            return null;
        }
        return obj.toString();
    }

    public static boolean getSilent(String str) {
        if (!StringUtil.isEmpty(str)) {
            try {
                JSONObject object = JSON.parseObject(str);
                if (object.containsKey("silent")) {
                    return object.getBooleanValue("silent");
                }
                return false;
            } catch (Exception e) {
                LOGGER.e("failed to parse JSON.", e);
            }
        }
        return false;
    }

    public static String getText(String str) {
        Map map;
        Object obj;
        String jSONValue = getJSONValue(str, "alert");
        if (jSONValue != null && jSONValue.trim().length() > 0) {
            return jSONValue;
        }
        Map map2 = (Map) JSON.parseObject(str, HashMap.class);
        if (map2 == null || map2.isEmpty() || (map = (Map) map2.get(UriUtil.DATA_SCHEME)) == null || map.isEmpty() || (obj = map.get(LCStatus.ATTR_MESSAGE)) == null) {
            return null;
        }
        return obj.toString();
    }

    private String getValue(String str, String str2) {
        String jSONValue = getJSONValue(str, str2);
        if (!StringUtil.isEmpty(jSONValue)) {
            return jSONValue;
        }
        Map map = (Map) JSON.parseObject(str, HashMap.class);
        if (map == null || map.isEmpty()) {
            return getApplicationName();
        }
        Map map2 = (Map) map.get(UriUtil.DATA_SCHEME);
        if (map2 == null || map2.isEmpty()) {
            return getApplicationName();
        }
        Object obj = map2.get(str2);
        return obj != null ? obj.toString() : getApplicationName();
    }

    private void readDataFromCache() {
        for (Map.Entry<String, Object> entry : AppConfiguration.getDefaultSetting().getAll(AV_PUSH_SERVICE_APP_DATA).entrySet()) {
            String key = entry.getKey();
            if (key.equals(ICON_KEY)) {
                try {
                    this.notificationIcon = Integer.parseInt((String) entry.getValue());
                } catch (Exception e) {
                    LOGGER.w(e);
                }
            } else {
                this.defaultPushCallback.put(key, String.valueOf(entry.getValue()));
            }
        }
    }

    public void addDefaultPushCallback(String str, String str2) {
        this.defaultPushCallback.put(str, str2);
        AppConfiguration.getDefaultSetting().saveString(AV_PUSH_SERVICE_APP_DATA, str, String.valueOf(str2));
    }

    public boolean containsDefaultPushCallback(String str) {
        return this.defaultPushCallback.containsKey(str);
    }

    public abstract String getApplicationName();

    public String getDefaultPushCallback(String str) {
        if (StringUtil.isEmpty(str)) {
            return null;
        }
        return this.defaultPushCallback.get(str);
    }

    public int getNotificationIcon() {
        return this.notificationIcon;
    }

    public String getSound(String str) {
        return getValue(str, "sound");
    }

    public String getTitle(String str) {
        return getValue(str, "title");
    }

    public void processPushMessage(String str, String str2) {
        if (this.processedMessages.containsKey(str2)) {
            LOGGER.w("duplicated push message, ignore it. data=" + str);
            return;
        }
        this.processedMessages.put(str2, "");
        try {
            String channel = getChannel(str);
            if (channel == null || !containsDefaultPushCallback(channel)) {
                channel = LeanCloud.getApplicationId();
            }
            Date expiration = getExpiration(str);
            if (expiration == null || !expiration.before(new Date())) {
                String action = getAction(str);
                if (action != null) {
                    sendBroadcast(channel, str, action);
                    return;
                } else {
                    sendNotification(channel, str);
                    return;
                }
            }
            LOGGER.d("message expired:" + str);
        } catch (Exception e) {
            LOGGER.e("Process notification failed.", e);
        }
    }

    public void removeDefaultPushCallback(String str) {
        this.defaultPushCallback.remove(str);
        AppConfiguration.getDefaultSetting().removeKey(AV_PUSH_SERVICE_APP_DATA, str);
    }

    public abstract void sendBroadcast(String str, String str2, String str3);

    public abstract void sendNotification(String str, String str2) throws IllegalArgumentException;

    public void setNotificationIcon(int i) {
        this.notificationIcon = i;
        AppConfiguration.getDefaultSetting().saveString(AV_PUSH_SERVICE_APP_DATA, ICON_KEY, String.valueOf(i));
    }

    public int size() {
        return this.defaultPushCallback.size();
    }
}
