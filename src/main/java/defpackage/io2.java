package defpackage;

import cn.leancloud.websocket.OKWebSocketClient;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* loaded from: classes2.dex */
public abstract class io2 extends h0 implements Runnable, go2 {
    private Thread connectReadThread;
    private int connectTimeout;
    private w40 dnsResolver;
    private f60 draft;
    private jo2 engine;
    private Map<String, String> headers;
    private OutputStream ostream;
    protected URI uri;
    private Thread writeThread;
    private Socket socket = null;
    private SocketFactory socketFactory = null;
    private Proxy proxy = Proxy.NO_PROXY;
    private CountDownLatch connectLatch = new CountDownLatch(1);
    private CountDownLatch closeLatch = new CountDownLatch(1);

    public class a implements w40 {
        public a() {
        }

        @Override // defpackage.w40
        public InetAddress a(URI uri) {
            return InetAddress.getByName(uri.getHost());
        }
    }

    public class b implements Runnable {
        public final io2 a;

        public b(io2 io2Var) {
            this.a = io2Var;
        }

        public final void a() throws IOException {
            try {
                if (io2.this.socket != null) {
                    io2.this.socket.close();
                }
            } catch (IOException e) {
                io2.this.onWebsocketError(this.a, e);
            }
        }

        public final void b() throws IOException {
            while (!Thread.interrupted()) {
                try {
                    ByteBuffer byteBuffer = (ByteBuffer) io2.this.engine.b.take();
                    io2.this.ostream.write(byteBuffer.array(), 0, byteBuffer.limit());
                    io2.this.ostream.flush();
                } catch (InterruptedException unused) {
                    for (ByteBuffer byteBuffer2 : io2.this.engine.b) {
                        io2.this.ostream.write(byteBuffer2.array(), 0, byteBuffer2.limit());
                        io2.this.ostream.flush();
                    }
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            Thread.currentThread().setName("WebSocketWriteThread-" + Thread.currentThread().getId());
            try {
                try {
                    b();
                } catch (IOException e) {
                    io2.this.e(e);
                }
            } finally {
                a();
                io2.this.writeThread = null;
            }
        }
    }

    public io2(URI uri, f60 f60Var, Map map, int i) {
        this.uri = null;
        this.engine = null;
        this.connectTimeout = 0;
        this.dnsResolver = null;
        if (uri == null) {
            throw new IllegalArgumentException();
        }
        if (f60Var == null) {
            throw new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
        }
        this.uri = uri;
        this.draft = f60Var;
        this.dnsResolver = new a();
        if (map != null) {
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            this.headers = treeMap;
            treeMap.putAll(map);
        }
        this.connectTimeout = i;
        setTcpNoDelay(false);
        setReuseAddr(false);
        this.engine = new jo2(this, f60Var);
    }

    public void addHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        }
        this.headers.put(str, str2);
    }

    public void clearHeaders() {
        this.headers = null;
    }

    public void close() {
        if (this.writeThread != null) {
            this.engine.a(OKWebSocketClient.CODE.NORMAL_CLOSE);
        }
    }

    public void closeBlocking() throws InterruptedException {
        close();
        this.closeLatch.await();
    }

    public void closeConnection(int i, String str) {
        this.engine.e(i, str);
    }

    public void connect() {
        if (this.connectReadThread != null) {
            throw new IllegalStateException("WebSocketClient objects are not reuseable");
        }
        Thread thread = new Thread(this);
        this.connectReadThread = thread;
        thread.setName("WebSocketConnectReadThread-" + this.connectReadThread.getId());
        this.connectReadThread.start();
    }

    public boolean connectBlocking() throws InterruptedException {
        connect();
        this.connectLatch.await();
        return this.engine.B();
    }

    public final int d() {
        int port = this.uri.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = this.uri.getScheme();
        if ("wss".equals(scheme)) {
            return 443;
        }
        if ("ws".equals(scheme)) {
            return 80;
        }
        throw new IllegalArgumentException("unknown scheme: " + scheme);
    }

    public final void e(IOException iOException) {
        if (iOException instanceof SSLException) {
            onError(iOException);
        }
        this.engine.m();
    }

    public final void f() throws IOException {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread == this.writeThread || threadCurrentThread == this.connectReadThread) {
            throw new IllegalStateException("You cannot initialize a reconnect out of the websocket thread. Use reconnect in another thread to insure a successful cleanup.");
        }
        try {
            closeBlocking();
            Thread thread = this.writeThread;
            if (thread != null) {
                thread.interrupt();
                this.writeThread = null;
            }
            Thread thread2 = this.connectReadThread;
            if (thread2 != null) {
                thread2.interrupt();
                this.connectReadThread = null;
            }
            this.draft.s();
            Socket socket = this.socket;
            if (socket != null) {
                socket.close();
                this.socket = null;
            }
            this.connectLatch = new CountDownLatch(1);
            this.closeLatch = new CountDownLatch(1);
            this.engine = new jo2(this, this.draft);
        } catch (Exception e) {
            onError(e);
            this.engine.e(1006, e.getMessage());
        }
    }

    public final void g() throws yt0 {
        String rawPath = this.uri.getRawPath();
        String rawQuery = this.uri.getRawQuery();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = "/";
        }
        if (rawQuery != null) {
            rawPath = rawPath + '?' + rawQuery;
        }
        int iD = d();
        StringBuilder sb = new StringBuilder();
        sb.append(this.uri.getHost());
        sb.append((iD == 80 || iD == 443) ? "" : ":" + iD);
        String string = sb.toString();
        cl0 cl0Var = new cl0();
        cl0Var.h(rawPath);
        cl0Var.d("Host", string);
        Map<String, String> map = this.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                cl0Var.d(entry.getKey(), entry.getValue());
            }
        }
        this.engine.L(cl0Var);
    }

    public <T> T getAttachment() {
        return (T) this.engine.p();
    }

    public go2 getConnection() {
        return this.engine;
    }

    @Override // defpackage.h0
    public Collection<go2> getConnections() {
        return Collections.singletonList(this.engine);
    }

    public f60 getDraft() {
        return this.draft;
    }

    @Override // defpackage.ko2
    public InetSocketAddress getLocalSocketAddress(go2 go2Var) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getLocalSocketAddress();
        }
        return null;
    }

    public dv1 getReadyState() {
        return this.engine.s();
    }

    @Override // defpackage.ko2
    public InetSocketAddress getRemoteSocketAddress(go2 go2Var) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getRemoteSocketAddress();
        }
        return null;
    }

    public String getResourceDescriptor() {
        return this.uri.getPath();
    }

    public SSLSession getSSLSession() {
        return this.engine.u();
    }

    public Socket getSocket() {
        return this.socket;
    }

    public URI getURI() {
        return this.uri;
    }

    public boolean hasBufferedData() {
        return this.engine.w();
    }

    public boolean hasSSLSupport() {
        return this.engine.x();
    }

    public boolean isClosed() {
        return this.engine.y();
    }

    public boolean isClosing() {
        return this.engine.z();
    }

    public boolean isFlushAndClose() {
        return this.engine.A();
    }

    public boolean isOpen() {
        return this.engine.B();
    }

    public abstract void onClose(int i, String str, boolean z);

    public void onCloseInitiated(int i, String str) {
    }

    public void onClosing(int i, String str, boolean z) {
    }

    public abstract void onError(Exception exc);

    public abstract void onMessage(String str);

    public abstract void onMessage(ByteBuffer byteBuffer);

    public abstract void onOpen(e22 e22Var);

    @Override // defpackage.ko2
    public final void onWebsocketClose(go2 go2Var, int i, String str, boolean z) {
        stopConnectionLostTimer();
        Thread thread = this.writeThread;
        if (thread != null) {
            thread.interrupt();
        }
        onClose(i, str, z);
        this.connectLatch.countDown();
        this.closeLatch.countDown();
    }

    @Override // defpackage.ko2
    public void onWebsocketCloseInitiated(go2 go2Var, int i, String str) {
        onCloseInitiated(i, str);
    }

    @Override // defpackage.ko2
    public void onWebsocketClosing(go2 go2Var, int i, String str, boolean z) {
        onClosing(i, str, z);
    }

    @Override // defpackage.ko2
    public final void onWebsocketError(go2 go2Var, Exception exc) {
        onError(exc);
    }

    @Override // defpackage.ko2
    public final void onWebsocketMessage(go2 go2Var, String str) {
        onMessage(str);
    }

    @Override // defpackage.ko2
    public final void onWebsocketOpen(go2 go2Var, fl0 fl0Var) {
        startConnectionLostTimer();
        onOpen((e22) fl0Var);
        this.connectLatch.countDown();
    }

    @Override // defpackage.ko2
    public final void onWriteDemand(go2 go2Var) {
    }

    public void reconnect() throws IOException {
        f();
        connect();
    }

    public boolean reconnectBlocking() throws InterruptedException, IOException {
        f();
        return connectBlocking();
    }

    public String removeHeader(String str) {
        Map<String, String> map = this.headers;
        if (map == null) {
            return null;
        }
        return map.remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[Catch: InternalError -> 0x000e, Exception -> 0x0011, TryCatch #4 {Exception -> 0x0011, InternalError -> 0x000e, blocks: (B:3:0x0001, B:5:0x0007, B:16:0x002a, B:18:0x0044, B:21:0x005f, B:23:0x006d, B:24:0x008c, B:10:0x0014, B:12:0x0018, B:13:0x0023, B:43:0x00eb, B:44:0x00f0), top: B:54:0x0001 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.KeyManagementException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io2.run():void");
    }

    public void send(String str) {
        this.engine.D(str);
    }

    public void sendFragmentedFrame(bi1 bi1Var, ByteBuffer byteBuffer, boolean z) {
        this.engine.H(bi1Var, byteBuffer, z);
    }

    @Override // defpackage.go2
    public void sendFrame(th0 th0Var) {
        this.engine.sendFrame(th0Var);
    }

    public void sendPing() {
        this.engine.J();
    }

    public <T> void setAttachment(T t) {
        this.engine.K(t);
    }

    public void setDnsResolver(w40 w40Var) {
        this.dnsResolver = w40Var;
    }

    public void setProxy(Proxy proxy) {
        if (proxy == null) {
            throw new IllegalArgumentException();
        }
        this.proxy = proxy;
    }

    @Deprecated
    public void setSocket(Socket socket) {
        if (this.socket != null) {
            throw new IllegalStateException("socket has already been set");
        }
        this.socket = socket;
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.socketFactory = socketFactory;
    }

    public void close(int i) {
        this.engine.a(i);
    }

    public InetSocketAddress getLocalSocketAddress() {
        return this.engine.r();
    }

    public InetSocketAddress getRemoteSocketAddress() {
        return this.engine.t();
    }

    @Override // defpackage.ko2
    public final void onWebsocketMessage(go2 go2Var, ByteBuffer byteBuffer) {
        onMessage(byteBuffer);
    }

    public void send(byte[] bArr) {
        this.engine.G(bArr);
    }

    public void sendFrame(Collection<th0> collection) {
        this.engine.I(collection);
    }

    public void close(int i, String str) {
        this.engine.b(i, str);
    }

    public void send(ByteBuffer byteBuffer) {
        this.engine.E(byteBuffer);
    }

    public boolean connectBlocking(long j, TimeUnit timeUnit) throws InterruptedException {
        connect();
        return this.connectLatch.await(j, timeUnit) && this.engine.B();
    }
}
