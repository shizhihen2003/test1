package cn.leancloud.session;

import cn.leancloud.LCLogger;
import cn.leancloud.cache.SystemSetting;
import cn.leancloud.core.AppConfiguration;
import cn.leancloud.im.LCIMOptions;
import cn.leancloud.im.Signature;
import cn.leancloud.json.JSON;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SessionCacheHelper {
    private static final LCLogger LOGGER = LogUtil.getLogger(SessionCacheHelper.class);
    private static final String SESSION_KEY = "sessionids";
    private static SessionTagCache tagCacheInstance;

    public static class IMSessionTokenCache {
        private static final String SESSION_TOKEN_KEY = "com.avos.avoscloud.session.token";
        private static final Map<String, String> imSessionTokenMap = new HashMap();

        public static void addIMSessionToken(String str, String str2, long j) {
            if (!LCIMOptions.getGlobalOptions().isAutoOpen()) {
                imSessionTokenMap.put(str, str2);
                return;
            }
            SystemSetting defaultSetting = AppConfiguration.getDefaultSetting();
            defaultSetting.saveString(SESSION_TOKEN_KEY, str, str2);
            defaultSetting.saveString(SESSION_TOKEN_KEY, getSessionTokenExpiredAtKey(str), String.valueOf(j));
        }

        public static String getIMSessionToken(String str) {
            if (LCIMOptions.getGlobalOptions().isAutoOpen()) {
                SystemSetting defaultSetting = AppConfiguration.getDefaultSetting();
                String string = defaultSetting.getString(SESSION_TOKEN_KEY, str, null);
                String string2 = defaultSetting.getString(SESSION_TOKEN_KEY, getSessionTokenExpiredAtKey(str), null);
                if (!StringUtil.isEmpty(string) && !StringUtil.isEmpty(string2)) {
                    try {
                        if (Long.parseLong(string2) > System.currentTimeMillis()) {
                            return string;
                        }
                    } catch (Exception e) {
                        SessionCacheHelper.LOGGER.w(e);
                    }
                }
            } else {
                Map<String, String> map = imSessionTokenMap;
                if (map.containsKey(str)) {
                    return map.get(str);
                }
            }
            return null;
        }

        private static String getSessionTokenExpiredAtKey(String str) {
            return str + ".expiredAt";
        }

        public static void removeIMSessionToken(String str) {
            if (!LCIMOptions.getGlobalOptions().isAutoOpen()) {
                imSessionTokenMap.remove(str);
                return;
            }
            SystemSetting defaultSetting = AppConfiguration.getDefaultSetting();
            defaultSetting.removeKey(SESSION_TOKEN_KEY, str);
            defaultSetting.removeKey(SESSION_TOKEN_KEY, getSessionTokenExpiredAtKey(str));
        }
    }

    public static class SessionTagCache {
        private static final String SESSION_TAG_CACHE_KEY = "session_tag_cache_key";
        Map<String, String> cachedTagMap;

        private void syncLocalToMemory(Map<String, String> map) {
            Map<? extends String, ? extends String> map2 = (Map) JSON.parseObject(AppConfiguration.getDefaultSetting().getString(SessionCacheHelper.SESSION_KEY, SESSION_TAG_CACHE_KEY, "{}"), HashMap.class);
            if (map2 == null || !map2.isEmpty()) {
                return;
            }
            map.clear();
            map.putAll(map2);
        }

        private synchronized void syncTagsToLocal(Map<String, String> map) {
            if (map != null) {
                AppConfiguration.getDefaultSetting().saveString(SessionCacheHelper.SESSION_KEY, SESSION_TAG_CACHE_KEY, JSON.toJSONString(map));
            }
        }

        public void addSession(String str, String str2) {
            this.cachedTagMap.put(str, str2);
            if (LCIMOptions.getGlobalOptions().isAutoOpen()) {
                syncTagsToLocal(this.cachedTagMap);
            }
        }

        public Map<String, String> getAllSession() {
            HashMap map = new HashMap();
            map.putAll(this.cachedTagMap);
            return map;
        }

        public void removeSession(String str) {
            if (this.cachedTagMap.containsKey(str)) {
                this.cachedTagMap.remove(str);
                if (LCIMOptions.getGlobalOptions().isAutoOpen()) {
                    syncTagsToLocal(this.cachedTagMap);
                }
            }
        }

        private SessionTagCache() {
            Map<String, String> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
            this.cachedTagMap = mapSynchronizedMap;
            syncLocalToMemory(mapSynchronizedMap);
        }
    }

    public static class SignatureCache {
        private static final String SESSION_SIGNATURE_KEY = "com.avos.avoscloud.session.signature";

        public static void addSessionSignature(String str, Signature signature) {
            Map<String, Signature> sessionSignatures = getSessionSignatures();
            sessionSignatures.put(str, signature);
            AppConfiguration.getDefaultSetting().saveString(SESSION_SIGNATURE_KEY, SessionCacheHelper.SESSION_KEY, JSON.toJSONString(sessionSignatures));
        }

        public static Signature getSessionSignature(String str) {
            return getSessionSignatures().get(str);
        }

        private static Map<String, Signature> getSessionSignatures() {
            return (Map) JSON.parseObject(AppConfiguration.getDefaultSetting().getString(SESSION_SIGNATURE_KEY, SessionCacheHelper.SESSION_KEY, "{}"), Map.class);
        }
    }

    public static synchronized SessionTagCache getTagCacheInstance() {
        try {
            if (tagCacheInstance == null) {
                tagCacheInstance = new SessionTagCache();
            }
        } catch (Throwable th) {
            throw th;
        }
        return tagCacheInstance;
    }
}
