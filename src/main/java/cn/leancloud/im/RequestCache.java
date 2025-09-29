package cn.leancloud.im;

import cn.leancloud.LCLogger;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.utils.LogUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class RequestCache {
    private static final String KEY_FORMAT = "%s/%s/%d";
    private static final LCLogger LOGGER = LogUtil.getLogger(RequestCache.class);
    public static final RequestCache instance = new RequestCache();
    private Map<String, LCCallback> requests = new ConcurrentHashMap();

    private RequestCache() {
    }

    private String getCacheKey(String str, String str2, int i) {
        return String.format(KEY_FORMAT, str, str2, Integer.valueOf(i));
    }

    public static RequestCache getInstance() {
        return instance;
    }

    public void addRequestCallback(String str, String str2, int i, LCCallback lCCallback) {
        this.requests.put(getCacheKey(str, str2, i), lCCallback);
        LOGGER.d("add request cache. client=" + str + ", conv=" + str2 + ", request=" + i);
    }

    public void cleanRequestCallback(String str, String str2, int i) {
        this.requests.remove(getCacheKey(str, str2, i));
    }

    public LCCallback getRequestCallback(String str, String str2, int i) {
        return this.requests.get(getCacheKey(str, str2, i));
    }
}
