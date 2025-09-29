package cn.leancloud.session;

import cn.leancloud.im.LCIMOptions;
import cn.leancloud.session.IMOperationQueue;
import cn.leancloud.util.WeakConcurrentHashMap;
import cn.leancloud.websocket.OKWebSocketClient;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class RequestStormSuppression {
    private static volatile RequestStormSuppression _instance;
    WeakConcurrentHashMap<String, IMOperationQueue.Operation> operations;

    public interface RequestCallback {
        void done(IMOperationQueue.Operation operation);
    }

    private RequestStormSuppression() {
        this.operations = null;
        long timeoutInSecs = LCIMOptions.getGlobalOptions().getTimeoutInSecs() * OKWebSocketClient.CODE.NORMAL_CLOSE;
        this.operations = new WeakConcurrentHashMap<>(timeoutInSecs < 1000 ? RetrofitCreator.Config.DEFAULT_TIMEOUT : timeoutInSecs);
    }

    public static RequestStormSuppression getInstance() {
        if (_instance == null) {
            synchronized (RequestStormSuppression.class) {
                try {
                    if (_instance == null) {
                        _instance = new RequestStormSuppression();
                    }
                } finally {
                }
            }
        }
        return _instance;
    }

    public synchronized void cleanup() {
        this.operations.clear();
    }

    public String getCacheKey(IMOperationQueue.Operation operation) {
        return String.format("%s/%d/%s", operation.sessionId, Integer.valueOf(operation.operation), operation.identifier);
    }

    public synchronized int getCacheSize() {
        return this.operations.size();
    }

    public boolean postpone(IMOperationQueue.Operation operation) {
        boolean zContainsKey;
        if (operation == null) {
            return false;
        }
        String cacheKey = getCacheKey(operation);
        synchronized (this) {
            zContainsKey = this.operations.containsKey(cacheKey);
            this.operations.addElement(cacheKey, operation);
        }
        return zContainsKey;
    }

    public void release(IMOperationQueue.Operation operation, RequestCallback requestCallback) {
        List list;
        if (operation == null) {
            return;
        }
        String cacheKey = getCacheKey(operation);
        synchronized (this) {
            try {
                list = this.operations.containsKey(cacheKey) ? (List) this.operations.remove(cacheKey) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list == null || requestCallback == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            requestCallback.done((IMOperationQueue.Operation) it.next());
        }
    }
}
