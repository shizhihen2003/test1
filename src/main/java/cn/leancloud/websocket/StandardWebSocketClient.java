package cn.leancloud.websocket;

import cn.leancloud.LCLogger;
import cn.leancloud.command.CommandPacket;
import cn.leancloud.utils.LogUtil;
import cn.leancloud.utils.StringUtil;
import defpackage.bm1;
import defpackage.e22;
import defpackage.g60;
import defpackage.go2;
import defpackage.io2;
import defpackage.th0;
import defpackage.un0;
import defpackage.zq1;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import javax.net.SocketFactory;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public class StandardWebSocketClient extends io2 {
    private static final String HEADER_SUB_PROTOCOL = "Sec-WebSocket-Protocol";
    private static final int PING_TIMEOUT_CODE = 3000;
    public static final String SUB_PROTOCOL_2_1 = "lc.protobuf2.1";
    public static final String SUB_PROTOCOL_2_3 = "lc.protobuf2.3";
    private static final LCLogger gLogger = LogUtil.getLogger(StandardWebSocketClient.class);
    private static ArrayList<un0> protocols;
    private HeartBeatPolicy heartBeatPolicy;
    private WebSocketClientMonitor socketClientMonitor;
    private SSLSocketFactory socketFactory;

    public interface WebSocketClientMonitor {
        void onClose(io2 io2Var, int i, String str, boolean z);

        void onError(io2 io2Var, Exception exc);

        void onMessage(io2 io2Var, ByteBuffer byteBuffer);

        void onOpen(io2 io2Var);
    }

    static {
        ArrayList<un0> arrayList = new ArrayList<>();
        protocols = arrayList;
        arrayList.add(new zq1(SUB_PROTOCOL_2_3));
    }

    public StandardWebSocketClient(URI uri, String str, boolean z, boolean z2, SSLSocketFactory sSLSocketFactory, int i, WebSocketClientMonitor webSocketClientMonitor) {
        super(uri, new g60(Collections.emptyList(), protocols), new HashMap<String, String>(str) { // from class: cn.leancloud.websocket.StandardWebSocketClient.1
            final /* synthetic */ String val$subProtocol;

            {
                this.val$subProtocol = str;
                put(StandardWebSocketClient.HEADER_SUB_PROTOCOL, str);
            }
        }, i);
        this.socketFactory = sSLSocketFactory;
        this.heartBeatPolicy = new HeartBeatPolicy() { // from class: cn.leancloud.websocket.StandardWebSocketClient.2
            @Override // cn.leancloud.websocket.HeartBeatPolicy
            public void onTimeOut() {
                StandardWebSocketClient.this.closeConnection(StandardWebSocketClient.PING_TIMEOUT_CODE, "No response for ping");
            }

            @Override // cn.leancloud.websocket.HeartBeatPolicy
            public void sendPing() {
                StandardWebSocketClient.this.ping();
            }
        };
        this.socketClientMonitor = webSocketClientMonitor;
        if (z) {
            setSocket(z2);
        }
    }

    private void setSocket(boolean z) {
        SSLSocketFactory sSLSocketFactory;
        try {
            String string = getURI().toString();
            if (StringUtil.isEmpty(string)) {
                return;
            }
            if (!string.startsWith("wss") || (sSLSocketFactory = this.socketFactory) == null) {
                setSocket(SocketFactory.getDefault().createSocket());
                return;
            }
            Socket socketCreateSocket = sSLSocketFactory.createSocket();
            if (z) {
                try {
                    Class.forName("javax.net.ssl.SNIHostName");
                    Class.forName("javax.net.ssl.SSLSocket");
                    Class.forName("javax.net.ssl.SNIServerName");
                    if (socketCreateSocket instanceof SSLSocket) {
                        SNIHostName sNIHostName = new SNIHostName(getURI().getHost());
                        ArrayList arrayList = new ArrayList(1);
                        arrayList.add(sNIHostName);
                        SSLParameters sSLParameters = ((SSLSocket) socketCreateSocket).getSSLParameters();
                        sSLParameters.setServerNames(arrayList);
                        ((SSLSocket) socketCreateSocket).setSSLParameters(sSLParameters);
                    }
                } catch (Exception e) {
                    gLogger.w("failed to init SSLSocket. cause: " + e.getMessage());
                } catch (NoClassDefFoundError e2) {
                    gLogger.w("failed to init SSLSocket. cause: " + e2.getMessage());
                }
            }
            setSocket(socketCreateSocket);
        } catch (Throwable th) {
            gLogger.e("Socket Initializer Error", th);
        }
    }

    @Override // defpackage.io2
    public void close() {
        this.socketClientMonitor = null;
        this.heartBeatPolicy.stop();
        super.close();
    }

    @Override // defpackage.io2
    public void onClose(int i, String str, boolean z) {
        gLogger.d("onClose socket=" + this + ", code=" + i + ", message=" + str);
        this.heartBeatPolicy.stop();
        WebSocketClientMonitor webSocketClientMonitor = this.socketClientMonitor;
        if (webSocketClientMonitor != null) {
            webSocketClientMonitor.onClose(this, i, str, z);
        }
    }

    @Override // defpackage.io2
    public void onError(Exception exc) {
        gLogger.w("onError socket=" + this + ", exception=" + exc.getMessage());
        WebSocketClientMonitor webSocketClientMonitor = this.socketClientMonitor;
        if (webSocketClientMonitor != null) {
            webSocketClientMonitor.onError(this, exc);
        }
    }

    @Override // defpackage.io2
    public void onMessage(String str) {
        WebSocketClientMonitor webSocketClientMonitor = this.socketClientMonitor;
        if (webSocketClientMonitor != null) {
            webSocketClientMonitor.onMessage(this, ByteBuffer.wrap(str.getBytes()));
        }
    }

    @Override // defpackage.io2
    public void onOpen(e22 e22Var) {
        gLogger.d("onOpen socket=" + this + ", status=" + ((int) e22Var.a()) + ", statusMsg=" + e22Var.e());
        this.heartBeatPolicy.start();
        WebSocketClientMonitor webSocketClientMonitor = this.socketClientMonitor;
        if (webSocketClientMonitor != null) {
            webSocketClientMonitor.onOpen(this);
        }
    }

    @Override // defpackage.ho2, defpackage.ko2
    public void onWebsocketPong(go2 go2Var, th0 th0Var) {
        super.onWebsocketPong(go2Var, th0Var);
        this.heartBeatPolicy.onPong();
        gLogger.d("onWebsocketPong()");
    }

    public void ping() {
        gLogger.d("send ping packet");
        sendFrame(new bm1());
    }

    public void send(CommandPacket commandPacket) {
        gLogger.d("client(" + this + ") uplink : " + commandPacket.getGenericCommand().toString());
        try {
            send(commandPacket.getGenericCommand().toByteArray());
        } catch (Exception e) {
            gLogger.e(e.getMessage());
        }
    }

    @Override // defpackage.io2
    public void onMessage(ByteBuffer byteBuffer) {
        WebSocketClientMonitor webSocketClientMonitor = this.socketClientMonitor;
        if (webSocketClientMonitor != null) {
            webSocketClientMonitor.onMessage(this, byteBuffer);
        }
    }
}
