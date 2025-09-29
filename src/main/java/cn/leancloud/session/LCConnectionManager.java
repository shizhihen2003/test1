package cn.leancloud.session;

import cn.leancloud.LCException;
import cn.leancloud.LCInstallation;
import cn.leancloud.LCLogger;
import cn.leancloud.Messages;
import cn.leancloud.callback.LCCallback;
import cn.leancloud.command.CommandPacket;
import cn.leancloud.command.LoginPacket;
import cn.leancloud.command.SessionControlPacket;
import cn.leancloud.core.AppRouter;
import cn.leancloud.core.LeanCloud;
import cn.leancloud.core.LeanService;
import cn.leancloud.im.LCIMOptions;
import cn.leancloud.im.WindTalker;
import cn.leancloud.im.v2.LCIMClient;
import cn.leancloud.livequery.LiveQueryOperationDelegate;
import cn.leancloud.push.LCPushMessageListener;
import cn.leancloud.service.RTMConnectionServerResponse;
import cn.leancloud.session.LCSession;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import cn.leancloud.websocket.OKWebSocketClient;
import cn.leancloud.websocket.StandardWebSocketClient;
import com.facebook.common.util.UriUtil;
import defpackage.io2;
import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import java.net.URI;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public class LCConnectionManager implements StandardWebSocketClient.WebSocketClientMonitor {
    private static final LCLogger LOGGER = LogUtil.getLogger(LCConnectionManager.class);
    private static LCConnectionManager instance = null;
    private final LCInstallation currentInstallation;
    private StandardWebSocketClient webSocketClient = null;
    private final Object webSocketClientWatcher = new Object();
    private String currentRTMConnectionServer = null;
    private int retryConnectionCount = 0;
    private volatile ConnectionStatus currentStatus = ConnectionStatus.Offline;
    private volatile ConnectionPolicy connectionPolicy = ConnectionPolicy.Keep;
    private volatile LCCallback pendingCallback = null;
    private final Map<String, LCConnectionListener> connectionListeners = new ConcurrentHashMap(1);
    private final Map<String, LCConnectionListener> defaultConnectionListeners = new HashMap(2);

    public enum ConnectionPolicy {
        Keep,
        LetItGone,
        ForceKeep
    }

    public enum ConnectionStatus {
        Offline,
        Connecting,
        Connected
    }

    private LCConnectionManager(LCInstallation lCInstallation, boolean z) {
        this.currentInstallation = lCInstallation;
        subscribeDefaultConnectionListener(LCPushMessageListener.DEFAULT_ID, LCPushMessageListener.getInstance());
        if (z) {
            startConnection(new LCCallback() { // from class: cn.leancloud.session.LCConnectionManager.1
                @Override // cn.leancloud.callback.LCCallback
                public void internalDone0(Object obj, LCException lCException) {
                }
            });
        }
    }

    public static LCConnectionManager createInstance(LCInstallation lCInstallation) {
        return new LCConnectionManager(lCInstallation, false);
    }

    public static synchronized LCConnectionManager getInstance() {
        try {
            if (instance == null) {
                instance = new LCConnectionManager(LCInstallation.getCurrentInstallation(), false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    private void initSessionsIfExists() {
        for (Map.Entry<String, String> entry : SessionCacheHelper.getTagCacheInstance().getAllSession().entrySet()) {
            LCSession orCreateSession = LCSessionManager.getInstance().getOrCreateSession(entry.getKey(), this.currentInstallation.getInstallationId(), this);
            orCreateSession.setTag(entry.getValue());
            orCreateSession.setSessionStatus(LCSession.Status.Closed);
            subscribeConnectionListener(entry.getKey(), new LCDefaultConnectionListener(orCreateSession));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initWebSocketClient(String str) {
        SSLSocketFactory socketFactory;
        URI uriCreate;
        LOGGER.d("try to connect server: " + str);
        try {
            socketFactory = SSLContext.getDefault().getSocketFactory();
        } catch (NoSuchAlgorithmException e) {
            LOGGER.e("failed to get SSLContext, cause: " + e.getMessage());
            socketFactory = null;
        }
        try {
            uriCreate = URI.create(str);
        } catch (Exception e2) {
            LOGGER.e("failed to parse targetServer:" + str + ", cause:" + e2.getMessage());
            uriCreate = null;
        }
        if (uriCreate == null) {
            return;
        }
        synchronized (this.webSocketClientWatcher) {
            StandardWebSocketClient standardWebSocketClient = this.webSocketClient;
            if (standardWebSocketClient != null) {
                try {
                    try {
                        standardWebSocketClient.close();
                    } catch (Exception e3) {
                        LOGGER.e("failed to close websocket client.", e3);
                    }
                } finally {
                    this.webSocketClient = null;
                }
            }
            int timeoutInSecs = LCIMOptions.getGlobalOptions().getTimeoutInSecs() * OKWebSocketClient.CODE.NORMAL_CLOSE;
            if (LCIMOptions.getGlobalOptions().isOnlyPushCount()) {
                this.webSocketClient = new StandardWebSocketClient(uriCreate, StandardWebSocketClient.SUB_PROTOCOL_2_3, true, true, socketFactory, timeoutInSecs, this);
            } else {
                this.webSocketClient = new StandardWebSocketClient(uriCreate, StandardWebSocketClient.SUB_PROTOCOL_2_1, true, true, socketFactory, timeoutInSecs, this);
            }
            this.webSocketClient.connect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reConnectionRTMServer() {
        int i = this.retryConnectionCount + 1;
        this.retryConnectionCount = i;
        if (i <= 3) {
            new Thread(new Runnable() { // from class: cn.leancloud.session.LCConnectionManager.2
                @Override // java.lang.Runnable
                public void run() throws InterruptedException {
                    try {
                        Thread.sleep(((long) Math.pow(2.0d, LCConnectionManager.this.retryConnectionCount)) * 1000);
                        LCConnectionManager.LOGGER.d("reConnect rtm server. count=" + LCConnectionManager.this.retryConnectionCount);
                        LCConnectionManager.this.startConnectionInternal();
                    } catch (InterruptedException e) {
                        LCConnectionManager.LOGGER.w("failed to start connection.", e);
                    }
                }
            }).start();
            return;
        }
        LCLogger lCLogger = LOGGER;
        StringBuilder sb = new StringBuilder();
        sb.append("have tried ");
        sb.append(this.retryConnectionCount - 1);
        sb.append(" times, stop connecting...");
        lCLogger.e(sb.toString());
        resetConnectingStatus(false);
    }

    private void resetConnectingStatus(boolean z) {
        this.currentStatus = z ? ConnectionStatus.Connected : ConnectionStatus.Offline;
        if (this.pendingCallback != null) {
            if (z) {
                this.pendingCallback.internalDone(null);
            } else {
                this.pendingCallback.internalDone(new LCException(124, "network timeout."));
            }
        }
        this.pendingCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectionInternal() {
        String rtmServer = LCIMOptions.getGlobalOptions().getRtmServer();
        if (!StringUtil.isEmpty(rtmServer)) {
            initWebSocketClient(rtmServer);
            return;
        }
        final AppRouter appRouter = AppRouter.getInstance();
        final String installationId = this.currentInstallation.getInstallationId();
        appRouter.getEndpoint(LeanCloud.getApplicationId(), LeanService.RTM).subscribe(new Observer<String>() { // from class: cn.leancloud.session.LCConnectionManager.3
            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onError(@NonNull Throwable th) {
                LCConnectionManager.LOGGER.e("failed to get RTM Endpoint. cause: " + th.getMessage());
                LCConnectionManager.this.reConnectionRTMServer();
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(@NonNull Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public void onNext(@NonNull String str) {
                if (StringUtil.isEmpty(str)) {
                    LCConnectionManager.LOGGER.e("failed to get RTM Endpoint. cause: push router url is emptry.");
                    LCConnectionManager.this.reConnectionRTMServer();
                    return;
                }
                if (!str.startsWith(UriUtil.HTTP_SCHEME)) {
                    str = "https://" + str;
                }
                appRouter.fetchRTMConnectionServer(str, LeanCloud.getApplicationId(), installationId, 1, LCConnectionManager.this.retryConnectionCount < 1).subscribe(new Observer<RTMConnectionServerResponse>() { // from class: cn.leancloud.session.LCConnectionManager.3.1
                    @Override // io.reactivex.Observer
                    public void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public void onError(Throwable th) {
                        LCConnectionManager.LOGGER.e("failed to query RTM Connection Server. cause: " + th.getMessage());
                        LCConnectionManager.this.reConnectionRTMServer();
                    }

                    @Override // io.reactivex.Observer
                    public void onSubscribe(Disposable disposable) {
                    }

                    @Override // io.reactivex.Observer
                    public void onNext(RTMConnectionServerResponse rTMConnectionServerResponse) {
                        LCConnectionManager.this.initWebSocketClient(LCConnectionManager.this.updateTargetServer(rTMConnectionServerResponse));
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String updateTargetServer(RTMConnectionServerResponse rTMConnectionServerResponse) {
        String server = rTMConnectionServerResponse.getServer();
        String secondary = rTMConnectionServerResponse.getSecondary();
        if (StringUtil.isEmpty(this.currentRTMConnectionServer) || this.currentRTMConnectionServer.equalsIgnoreCase(secondary)) {
            this.currentRTMConnectionServer = server;
        } else {
            this.currentRTMConnectionServer = secondary;
        }
        return this.currentRTMConnectionServer;
    }

    public void autoConnection() {
        startConnection(null, true);
    }

    public void cleanup() {
        resetConnection();
        this.connectionListeners.clear();
        this.pendingCallback = null;
    }

    public boolean isConnectionEstablished() {
        return ConnectionStatus.Connected == this.currentStatus;
    }

    @Override // cn.leancloud.websocket.StandardWebSocketClient.WebSocketClientMonitor
    public void onClose(io2 io2Var, int i, String str, boolean z) {
        LOGGER.d("client(" + io2Var + ") closed...");
        this.currentStatus = ConnectionStatus.Offline;
        Iterator<LCConnectionListener> it = this.connectionListeners.values().iterator();
        while (it.hasNext()) {
            it.next().onWebSocketClose();
        }
        Iterator<LCConnectionListener> it2 = this.defaultConnectionListeners.values().iterator();
        while (it2.hasNext()) {
            it2.next().onWebSocketClose();
        }
    }

    @Override // cn.leancloud.websocket.StandardWebSocketClient.WebSocketClientMonitor
    public void onError(io2 io2Var, Exception exc) {
        LCLogger lCLogger = LOGGER;
        StringBuilder sb = new StringBuilder();
        sb.append("AVConnectionManager onError. client:");
        sb.append(io2Var);
        sb.append(", exception:");
        sb.append(exc != null ? exc.getMessage() : "null");
        lCLogger.d(sb.toString());
        this.currentStatus = ConnectionStatus.Offline;
        reConnectionRTMServer();
        Iterator<LCConnectionListener> it = this.connectionListeners.values().iterator();
        while (it.hasNext()) {
            it.next().onError(null, null);
        }
        Iterator<LCConnectionListener> it2 = this.defaultConnectionListeners.values().iterator();
        while (it2.hasNext()) {
            it2.next().onError(null, null);
        }
    }

    @Override // cn.leancloud.websocket.StandardWebSocketClient.WebSocketClientMonitor
    public void onMessage(io2 io2Var, ByteBuffer byteBuffer) {
        Messages.GenericCommand genericCommandDisassemblePacket = WindTalker.getInstance().disassemblePacket(byteBuffer);
        if (genericCommandDisassemblePacket == null) {
            LOGGER.w("client(" + io2Var + ") downlink: invalid command.");
            return;
        }
        LCLogger lCLogger = LOGGER;
        lCLogger.d("client(" + io2Var + ") downlink: " + genericCommandDisassemblePacket.toString());
        String peerId = genericCommandDisassemblePacket.getPeerId();
        Integer numValueOf = genericCommandDisassemblePacket.hasI() ? Integer.valueOf(genericCommandDisassemblePacket.getI()) : null;
        if (genericCommandDisassemblePacket.hasService() && genericCommandDisassemblePacket.getService() == 1) {
            peerId = LiveQueryOperationDelegate.LIVEQUERY_DEFAULT_ID;
        } else if (genericCommandDisassemblePacket.getCmd().getNumber() == 9) {
            peerId = LCPushMessageListener.DEFAULT_ID;
        } else if (StringUtil.isEmpty(peerId)) {
            peerId = LCIMClient.getDefaultClient();
        }
        if (genericCommandDisassemblePacket.hasService() && genericCommandDisassemblePacket.getService() == 0 && genericCommandDisassemblePacket.getCmd().getNumber() == 15) {
            Messages.LoggedinCommand loggedinMessage = genericCommandDisassemblePacket.getLoggedinMessage();
            if (loggedinMessage != null && loggedinMessage.hasPushDisabled() && loggedinMessage.getPushDisabled()) {
                lCLogger.i("received close connection instruction from server.");
                if (ConnectionPolicy.ForceKeep != this.connectionPolicy) {
                    this.connectionPolicy = ConnectionPolicy.LetItGone;
                    return;
                }
                return;
            }
            return;
        }
        LCConnectionListener lCConnectionListener = this.connectionListeners.get(peerId);
        if (lCConnectionListener == null) {
            lCConnectionListener = this.defaultConnectionListeners.get(peerId);
        }
        if (lCConnectionListener != null) {
            lCConnectionListener.onMessageArriving(peerId, numValueOf, genericCommandDisassemblePacket);
            return;
        }
        lCLogger.w("no peer subscribed message, ignore it. peerId=" + peerId + ", requestKey=" + numValueOf);
    }

    @Override // cn.leancloud.websocket.StandardWebSocketClient.WebSocketClientMonitor
    public void onOpen(io2 io2Var) {
        LOGGER.d("webSocket(client=" + io2Var + ") established...");
        this.currentStatus = ConnectionStatus.Connected;
        this.retryConnectionCount = 0;
        if (!LCIMOptions.getGlobalOptions().isDisableAutoLogin4Push()) {
            LCIMOptions globalOptions = LCIMOptions.getGlobalOptions();
            LoginPacket loginPacket = new LoginPacket();
            loginPacket.setAppId(LeanCloud.getApplicationId());
            loginPacket.setInstallationId(this.currentInstallation.getInstallationId());
            if (globalOptions.getSystemReporter() != null) {
                loginPacket.setSystemInfo(globalOptions.getSystemReporter().getInfo());
            }
            sendPacket(loginPacket);
        }
        initSessionsIfExists();
        resetConnectingStatus(true);
        Iterator<LCConnectionListener> it = this.connectionListeners.values().iterator();
        while (it.hasNext()) {
            it.next().onWebSocketOpen();
        }
        Iterator<LCConnectionListener> it2 = this.defaultConnectionListeners.values().iterator();
        while (it2.hasNext()) {
            it2.next().onWebSocketOpen();
        }
    }

    public void resetConnection() {
        this.currentStatus = ConnectionStatus.Offline;
        synchronized (this.webSocketClientWatcher) {
            StandardWebSocketClient standardWebSocketClient = this.webSocketClient;
            if (standardWebSocketClient != null) {
                try {
                    try {
                        standardWebSocketClient.closeConnection(1006, "Connectivity broken");
                    } catch (Exception e) {
                        LOGGER.e("failed to close websocket client.", e);
                    }
                } finally {
                    this.webSocketClient = null;
                }
            }
        }
        this.retryConnectionCount = 0;
    }

    public void sendPacket(CommandPacket commandPacket) {
        synchronized (this.webSocketClientWatcher) {
            try {
                if (this.webSocketClient != null) {
                    if (SessionControlPacket.SESSION_COMMAND.equals(commandPacket.getCmd())) {
                        this.connectionPolicy = ConnectionPolicy.ForceKeep;
                    }
                    this.webSocketClient.send(commandPacket);
                } else {
                    LOGGER.w("StateException: web socket client is null, drop CommandPacket: " + commandPacket);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void startConnection(LCCallback lCCallback) {
        startConnection(lCCallback, false);
    }

    public void subscribeConnectionListener(String str, LCConnectionListener lCConnectionListener) {
        if (lCConnectionListener != null) {
            this.connectionListeners.put(str, lCConnectionListener);
        }
    }

    public void subscribeDefaultConnectionListener(String str, LCConnectionListener lCConnectionListener) {
        if (lCConnectionListener != null) {
            this.defaultConnectionListeners.put(str, lCConnectionListener);
        }
    }

    public void unsubscribeConnectionListener(String str) {
        this.connectionListeners.remove(str);
    }

    private void startConnection(LCCallback lCCallback, boolean z) {
        if (ConnectionStatus.Connected == this.currentStatus) {
            LOGGER.d("connection is established, directly response callback...");
            if (lCCallback != null) {
                lCCallback.internalDone(null);
                return;
            }
            return;
        }
        ConnectionStatus connectionStatus = ConnectionStatus.Connecting;
        if (connectionStatus == this.currentStatus) {
            LOGGER.d("on starting connection, save callback...");
            if (lCCallback != null) {
                this.pendingCallback = lCCallback;
                return;
            }
            return;
        }
        if (z && ConnectionPolicy.LetItGone == this.connectionPolicy) {
            LOGGER.d("ignore auto establish connection for policy:ConnectionPolicy.LetItGone...");
            return;
        }
        LOGGER.d("start connection with callback...");
        this.currentStatus = connectionStatus;
        this.pendingCallback = lCCallback;
        startConnectionInternal();
    }
}
