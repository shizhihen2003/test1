package defpackage;

import cn.leancloud.websocket.OKWebSocketClient;
import com.hyphenate.EMError;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.net.ssl.SSLSession;

/* loaded from: classes2.dex */
public class jo2 implements go2 {
    public final BlockingQueue b;
    public final BlockingQueue c;
    public final ko2 d;
    public SelectionKey e;
    public ByteChannel f;
    public List j;
    public f60 m;
    public sy1 n;
    public Object x;
    public final a41 a = c41.i(jo2.class);
    public boolean g = false;
    public volatile dv1 i = dv1.NOT_YET_CONNECTED;
    public ByteBuffer p = ByteBuffer.allocate(0);
    public ns q = null;
    public String r = null;
    public Integer s = null;
    public Boolean t = null;
    public String u = null;
    public long v = System.nanoTime();
    public final Object w = new Object();

    public jo2(ko2 ko2Var, f60 f60Var) {
        this.m = null;
        if (ko2Var == null || (f60Var == null && this.n == sy1.SERVER)) {
            throw new IllegalArgumentException("parameters must not be null");
        }
        this.b = new LinkedBlockingQueue();
        this.c = new LinkedBlockingQueue();
        this.d = ko2Var;
        this.n = sy1.CLIENT;
        if (f60Var != null) {
            this.m = f60Var.f();
        }
    }

    public boolean A() {
        return this.g;
    }

    public boolean B() {
        return this.i == dv1.OPEN;
    }

    public final void C(fl0 fl0Var) {
        this.a.c("open using draft: {}", this.m);
        this.i = dv1.OPEN;
        try {
            this.d.onWebsocketOpen(this, fl0Var);
        } catch (RuntimeException e) {
            this.d.onWebsocketError(this, e);
        }
    }

    public void D(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        F(this.m.h(str, this.n == sy1.CLIENT));
    }

    public void E(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        F(this.m.i(byteBuffer, this.n == sy1.CLIENT));
    }

    public final void F(Collection collection) {
        if (!B()) {
            throw new mo2();
        }
        if (collection == null) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            th0 th0Var = (th0) it.next();
            this.a.c("send frame: {}", th0Var);
            arrayList.add(this.m.g(th0Var));
        }
        O(arrayList);
    }

    public void G(byte[] bArr) {
        E(ByteBuffer.wrap(bArr));
    }

    public void H(bi1 bi1Var, ByteBuffer byteBuffer, boolean z) {
        F(this.m.e(bi1Var, byteBuffer, z));
    }

    public void I(Collection collection) {
        F(collection);
    }

    public void J() {
        bm1 bm1VarOnPreparePing = this.d.onPreparePing(this);
        if (bm1VarOnPreparePing == null) {
            throw new NullPointerException("onPreparePing(WebSocket) returned null. PingFrame to sent can't be null.");
        }
        sendFrame(bm1VarOnPreparePing);
    }

    public void K(Object obj) {
        this.x = obj;
    }

    public void L(os osVar) throws yt0 {
        this.q = this.m.m(osVar);
        this.u = osVar.b();
        try {
            this.d.onWebsocketHandshakeSentAsClient(this, this.q);
            O(this.m.j(this.q));
        } catch (RuntimeException e) {
            this.a.a("Exception in startHandshake", e);
            this.d.onWebsocketError(this, e);
            throw new yt0("rejected because of " + e);
        } catch (vt0 unused) {
            throw new yt0("Handshake data rejected by client.");
        }
    }

    public void M() {
        this.v = System.nanoTime();
    }

    public final void N(ByteBuffer byteBuffer) {
        this.a.d("write({}): {}", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
        this.b.add(byteBuffer);
        this.d.onWriteDemand(this);
    }

    public final void O(List list) {
        synchronized (this.w) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    N((ByteBuffer) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i) {
        c(i, "", false);
    }

    public void b(int i, String str) {
        c(i, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0041 A[Catch: all -> 0x001f, vt0 -> 0x0033, TRY_LEAVE, TryCatch #1 {vt0 -> 0x0033, blocks: (B:19:0x002d, B:25:0x003b, B:27:0x0041, B:24:0x0036), top: B:45:0x002d, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void c(int r6, java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            dv1 r0 = r5.i     // Catch: java.lang.Throwable -> L1f
            dv1 r1 = defpackage.dv1.CLOSING     // Catch: java.lang.Throwable -> L1f
            if (r0 == r1) goto L85
            dv1 r0 = r5.i     // Catch: java.lang.Throwable -> L1f
            dv1 r2 = defpackage.dv1.CLOSED     // Catch: java.lang.Throwable -> L1f
            if (r0 == r2) goto L85
            dv1 r0 = r5.i     // Catch: java.lang.Throwable -> L1f
            dv1 r2 = defpackage.dv1.OPEN     // Catch: java.lang.Throwable -> L1f
            r3 = 0
            if (r0 != r2) goto L68
            r0 = 1006(0x3ee, float:1.41E-42)
            if (r6 != r0) goto L21
            r5.i = r1     // Catch: java.lang.Throwable -> L1f
            r5.n(r6, r7, r3)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r5)
            return
        L1f:
            r6 = move-exception
            goto L87
        L21:
            f60 r1 = r5.m     // Catch: java.lang.Throwable -> L1f
            rs r1 = r1.l()     // Catch: java.lang.Throwable -> L1f
            rs r2 = defpackage.rs.NONE     // Catch: java.lang.Throwable -> L1f
            if (r1 == r2) goto L64
            if (r8 != 0) goto L3b
            ko2 r1 = r5.d     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33 java.lang.RuntimeException -> L35
            r1.onWebsocketCloseInitiated(r5, r6, r7)     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33 java.lang.RuntimeException -> L35
            goto L3b
        L33:
            r1 = move-exception
            goto L53
        L35:
            r1 = move-exception
            ko2 r2 = r5.d     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
            r2.onWebsocketError(r5, r1)     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
        L3b:
            boolean r1 = r5.B()     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
            if (r1 == 0) goto L64
            qs r1 = new qs     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
            r1.<init>()     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
            r1.r(r7)     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
            r1.q(r6)     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
            r1.h()     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
            r5.sendFrame(r1)     // Catch: java.lang.Throwable -> L1f defpackage.vt0 -> L33
            goto L64
        L53:
            a41 r2 = r5.a     // Catch: java.lang.Throwable -> L1f
            java.lang.String r4 = "generated frame is invalid"
            r2.a(r4, r1)     // Catch: java.lang.Throwable -> L1f
            ko2 r2 = r5.d     // Catch: java.lang.Throwable -> L1f
            r2.onWebsocketError(r5, r1)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = "generated frame is invalid"
            r5.n(r0, r1, r3)     // Catch: java.lang.Throwable -> L1f
        L64:
            r5.n(r6, r7, r8)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L68:
            r0 = -3
            if (r6 != r0) goto L70
            r6 = 1
            r5.n(r0, r7, r6)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L70:
            r0 = 1002(0x3ea, float:1.404E-42)
            if (r6 != r0) goto L78
            r5.n(r6, r7, r8)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L78:
            r6 = -1
            r5.n(r6, r7, r3)     // Catch: java.lang.Throwable -> L1f
        L7c:
            dv1 r6 = defpackage.dv1.CLOSING     // Catch: java.lang.Throwable -> L1f
            r5.i = r6     // Catch: java.lang.Throwable -> L1f
            r6 = 0
            r5.p = r6     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r5)
            return
        L85:
            monitor-exit(r5)
            return
        L87:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo2.c(int, java.lang.String, boolean):void");
    }

    public void d(vt0 vt0Var) {
        c(vt0Var.a(), vt0Var.getMessage(), false);
    }

    public void e(int i, String str) {
        f(i, str, false);
    }

    public synchronized void f(int i, String str, boolean z) {
        try {
            if (this.i == dv1.CLOSED) {
                return;
            }
            if (this.i == dv1.OPEN && i == 1006) {
                this.i = dv1.CLOSING;
            }
            SelectionKey selectionKey = this.e;
            if (selectionKey != null) {
                selectionKey.cancel();
            }
            ByteChannel byteChannel = this.f;
            if (byteChannel != null) {
                try {
                    byteChannel.close();
                } catch (IOException e) {
                    if (e.getMessage() == null || !e.getMessage().equals("Broken pipe")) {
                        this.a.a("Exception during channel.close()", e);
                        this.d.onWebsocketError(this, e);
                    } else {
                        this.a.f("Caught IOException: Broken pipe during closeConnection()", e);
                    }
                }
            }
            try {
                this.d.onWebsocketClose(this, i, str, z);
            } catch (RuntimeException e2) {
                this.d.onWebsocketError(this, e2);
            }
            f60 f60Var = this.m;
            if (f60Var != null) {
                f60Var.s();
            }
            this.q = null;
            this.i = dv1.CLOSED;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void g(int i, boolean z) {
        f(i, "", z);
    }

    public final void h(RuntimeException runtimeException) {
        N(o(500));
        n(-1, runtimeException.getMessage(), false);
    }

    public final void i(vt0 vt0Var) {
        N(o(EMError.FILE_DELETE_FAILED));
        n(vt0Var.a(), vt0Var.getMessage(), false);
    }

    public void j(ByteBuffer byteBuffer) {
        this.a.d("process({}): ({})", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
        if (this.i != dv1.NOT_YET_CONNECTED) {
            if (this.i == dv1.OPEN) {
                k(byteBuffer);
            }
        } else {
            if (!l(byteBuffer) || z() || y()) {
                return;
            }
            if (byteBuffer.hasRemaining()) {
                k(byteBuffer);
            } else if (this.p.hasRemaining()) {
                k(this.p);
            }
        }
    }

    public final void k(ByteBuffer byteBuffer) {
        try {
            for (th0 th0Var : this.m.u(byteBuffer)) {
                this.a.c("matched frame: {}", th0Var);
                this.m.o(this, th0Var);
            }
        } catch (s11 e) {
            if (e.b() == Integer.MAX_VALUE) {
                this.a.a("Closing due to invalid size of frame", e);
                this.d.onWebsocketError(this, e);
            }
            d(e);
        } catch (vt0 e2) {
            this.a.a("Closing due to invalid data in frame", e2);
            this.d.onWebsocketError(this, e2);
            d(e2);
        }
    }

    public final boolean l(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        sy1 sy1Var;
        fl0 fl0VarV;
        if (this.p.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.p.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.p.capacity() + byteBuffer.remaining());
                this.p.flip();
                byteBufferAllocate.put(this.p);
                this.p = byteBufferAllocate;
            }
            this.p.put(byteBuffer);
            this.p.flip();
            byteBuffer2 = this.p;
        }
        byteBuffer2.mark();
        try {
            try {
                sy1Var = this.n;
            } catch (yt0 e) {
                this.a.f("Closing due to invalid handshake", e);
                d(e);
            }
        } catch (tr0 e2) {
            if (this.p.capacity() == 0) {
                byteBuffer2.reset();
                int iA = e2.a();
                if (iA == 0) {
                    iA = byteBuffer2.capacity() + 16;
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iA);
                this.p = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            } else {
                ByteBuffer byteBuffer3 = this.p;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.p;
                byteBuffer4.limit(byteBuffer4.capacity());
            }
        }
        if (sy1Var != sy1.SERVER) {
            if (sy1Var == sy1.CLIENT) {
                this.m.t(sy1Var);
                fl0 fl0VarV2 = this.m.v(byteBuffer2);
                if (!(fl0VarV2 instanceof e22)) {
                    this.a.g("Closing due to protocol error: wrong http function");
                    n(1002, "wrong http function", false);
                    return false;
                }
                e22 e22Var = (e22) fl0VarV2;
                if (this.m.a(this.q, e22Var) == el0.MATCHED) {
                    try {
                        this.d.onWebsocketHandshakeReceivedAsClient(this, this.q, e22Var);
                        C(e22Var);
                        return true;
                    } catch (RuntimeException e3) {
                        this.a.a("Closing since client was never connected", e3);
                        this.d.onWebsocketError(this, e3);
                        n(-1, e3.getMessage(), false);
                        return false;
                    } catch (vt0 e4) {
                        this.a.f("Closing due to invalid data exception. Possible handshake rejection", e4);
                        n(e4.a(), e4.getMessage(), false);
                        return false;
                    }
                }
                this.a.c("Closing due to protocol error: draft {} refuses handshake", this.m);
                b(1002, "draft " + this.m + " refuses handshake");
            }
            return false;
        }
        f60 f60Var = this.m;
        if (f60Var != null) {
            fl0 fl0VarV3 = f60Var.v(byteBuffer2);
            if (!(fl0VarV3 instanceof ns)) {
                this.a.g("Closing due to protocol error: wrong http function");
                n(1002, "wrong http function", false);
                return false;
            }
            ns nsVar = (ns) fl0VarV3;
            if (this.m.b(nsVar) == el0.MATCHED) {
                C(nsVar);
                return true;
            }
            this.a.g("Closing due to protocol error: the handshake did finally not match");
            b(1002, "the handshake did finally not match");
            return false;
        }
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            f60 f60VarF = ((f60) it.next()).f();
            try {
                f60VarF.t(this.n);
                byteBuffer2.reset();
                fl0VarV = f60VarF.v(byteBuffer2);
            } catch (yt0 unused) {
            }
            if (!(fl0VarV instanceof ns)) {
                this.a.g("Closing due to wrong handshake");
                i(new vt0(1002, "wrong http function"));
                return false;
            }
            ns nsVar2 = (ns) fl0VarV;
            if (f60VarF.b(nsVar2) == el0.MATCHED) {
                this.u = nsVar2.b();
                try {
                    O(f60VarF.j(f60VarF.n(nsVar2, this.d.onWebsocketHandshakeReceivedAsServer(this, f60VarF, nsVar2))));
                    this.m = f60VarF;
                    C(nsVar2);
                    return true;
                } catch (RuntimeException e5) {
                    this.a.a("Closing due to internal server error", e5);
                    this.d.onWebsocketError(this, e5);
                    h(e5);
                    return false;
                } catch (vt0 e6) {
                    this.a.f("Closing due to wrong handshake. Possible handshake rejection", e6);
                    i(e6);
                    return false;
                }
            }
        }
        if (this.m == null) {
            this.a.g("Closing due to protocol error: no draft matches");
            i(new vt0(1002, "no draft matches"));
        }
        return false;
    }

    public void m() {
        if (this.i == dv1.NOT_YET_CONNECTED) {
            g(-1, true);
            return;
        }
        if (this.g) {
            f(this.s.intValue(), this.r, this.t.booleanValue());
            return;
        }
        if (this.m.l() == rs.NONE) {
            g(OKWebSocketClient.CODE.NORMAL_CLOSE, true);
            return;
        }
        if (this.m.l() != rs.ONEWAY) {
            g(1006, true);
        } else if (this.n == sy1.SERVER) {
            g(1006, true);
        } else {
            g(OKWebSocketClient.CODE.NORMAL_CLOSE, true);
        }
    }

    public synchronized void n(int i, String str, boolean z) {
        if (this.g) {
            return;
        }
        this.s = Integer.valueOf(i);
        this.r = str;
        this.t = Boolean.valueOf(z);
        this.g = true;
        this.d.onWriteDemand(this);
        try {
            this.d.onWebsocketClosing(this, i, str, z);
        } catch (RuntimeException e) {
            this.a.a("Exception in onWebsocketClosing", e);
            this.d.onWebsocketError(this, e);
        }
        f60 f60Var = this.m;
        if (f60Var != null) {
            f60Var.s();
        }
        this.q = null;
    }

    public final ByteBuffer o(int i) {
        String str = i != 404 ? "500 Internal Server Error" : "404 WebSocket Upgrade Failure";
        return ByteBuffer.wrap(mr.a("HTTP/1.1 " + str + "\r\nContent-Type: text/html\nServer: TooTallNate Java-WebSocket\r\nContent-Length: " + (str.length() + 48) + "\r\n\r\n<html><head></head><body><h1>" + str + "</h1></body></html>"));
    }

    public Object p() {
        return this.x;
    }

    public long q() {
        return this.v;
    }

    public InetSocketAddress r() {
        return this.d.getLocalSocketAddress(this);
    }

    public dv1 s() {
        return this.i;
    }

    @Override // defpackage.go2
    public void sendFrame(th0 th0Var) {
        F(Collections.singletonList(th0Var));
    }

    public InetSocketAddress t() {
        return this.d.getRemoteSocketAddress(this);
    }

    public String toString() {
        return super.toString();
    }

    public SSLSession u() {
        if (!x()) {
            throw new IllegalArgumentException("This websocket uses ws instead of wss. No SSLSession available.");
        }
        df2.a(this.f);
        throw null;
    }

    public ko2 v() {
        return this.d;
    }

    public boolean w() {
        return !this.b.isEmpty();
    }

    public boolean x() {
        return false;
    }

    public boolean y() {
        return this.i == dv1.CLOSED;
    }

    public boolean z() {
        return this.i == dv1.CLOSING;
    }
}
