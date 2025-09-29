package cn.leancloud.session;

import cn.leancloud.LCLogger;
import cn.leancloud.utils.LogUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LCSessionManager {
    private static final LCLogger LOGGER = LogUtil.getLogger(LCSessionManager.class);
    private static LCSessionManager instance = null;
    private final Map<String, LCSession> peerIdEnabledSessions = Collections.synchronizedMap(new HashMap());

    private LCSessionManager() {
        initSessionsIfExists();
    }

    public static LCSessionManager getInstance() {
        if (instance == null) {
            synchronized (LCSessionManager.class) {
                try {
                    if (instance == null) {
                        instance = new LCSessionManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private void initSessionsIfExists() {
    }

    public LCSession getOrCreateSession(String str, String str2, LCConnectionManager lCConnectionManager) {
        try {
            if (!(!this.peerIdEnabledSessions.containsKey(str))) {
                return this.peerIdEnabledSessions.get(str);
            }
            LCSession lCSession = new LCSession(lCConnectionManager, str, str2, new DefaultSessionListener());
            lCConnectionManager.subscribeConnectionListener(str, lCSession.getWebSocketListener());
            this.peerIdEnabledSessions.put(str, lCSession);
            return lCSession;
        } catch (Exception e) {
            LOGGER.w("failed to create Session instance.", e);
            return null;
        }
    }

    public void removeSession(String str) {
        LCSession lCSessionRemove = this.peerIdEnabledSessions.remove(str);
        if (lCSessionRemove == null || lCSessionRemove.getWebSocketListener() == null) {
            return;
        }
        lCSessionRemove.connectionManager.unsubscribeConnectionListener(lCSessionRemove.getSelfPeerId());
    }
}
