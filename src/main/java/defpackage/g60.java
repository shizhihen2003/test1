package defpackage;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes2.dex */
public class g60 extends f60 {
    public final a41 c;
    public zm0 d;
    public List e;
    public un0 f;
    public List g;
    public th0 h;
    public final List i;
    public ByteBuffer j;
    public final Random k;
    public int l;

    public class a {
        public int a;
        public int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public final int c() {
            return this.a;
        }

        public final int d() {
            return this.b;
        }
    }

    public g60(List list, List list2) {
        this(list, list2, Integer.MAX_VALUE);
    }

    public final void A() throws s11 {
        long jG = G();
        if (jG <= this.l) {
            return;
        }
        B();
        this.c.d("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(this.l), Long.valueOf(jG));
        throw new s11(this.l);
    }

    public final void B() {
        synchronized (this.i) {
            this.i.clear();
        }
    }

    public final el0 C(String str) {
        for (un0 un0Var : this.g) {
            if (un0Var.c(str)) {
                this.f = un0Var;
                this.c.c("acceptHandshake - Matching protocol found: {}", un0Var);
                return el0.MATCHED;
            }
        }
        return el0.NOT_MATCHED;
    }

    public final ByteBuffer D(th0 th0Var) {
        ByteBuffer byteBufferF = th0Var.f();
        int i = 0;
        boolean z = this.a == sy1.CLIENT;
        int iP = P(byteBufferF);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((iP > 1 ? iP + 1 : iP) + 1 + (z ? 4 : 0) + byteBufferF.remaining());
        byteBufferAllocate.put((byte) (((byte) (th0Var.e() ? -128 : 0)) | E(th0Var.c())));
        byte[] bArrX = X(byteBufferF.remaining(), iP);
        if (iP == 1) {
            byteBufferAllocate.put((byte) (bArrX[0] | K(z)));
        } else if (iP == 2) {
            byteBufferAllocate.put((byte) (K(z) | 126));
            byteBufferAllocate.put(bArrX);
        } else {
            if (iP != 8) {
                throw new IllegalStateException("Size representation not supported/specified");
            }
            byteBufferAllocate.put((byte) (K(z) | 127));
            byteBufferAllocate.put(bArrX);
        }
        if (z) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.putInt(this.k.nextInt());
            byteBufferAllocate.put(byteBufferAllocate2.array());
            while (byteBufferF.hasRemaining()) {
                byteBufferAllocate.put((byte) (byteBufferF.get() ^ byteBufferAllocate2.get(i % 4)));
                i++;
            }
        } else {
            byteBufferAllocate.put(byteBufferF);
            byteBufferF.flip();
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public final byte E(bi1 bi1Var) {
        if (bi1Var == bi1.CONTINUOUS) {
            return (byte) 0;
        }
        if (bi1Var == bi1.TEXT) {
            return (byte) 1;
        }
        if (bi1Var == bi1.BINARY) {
            return (byte) 2;
        }
        if (bi1Var == bi1.CLOSING) {
            return (byte) 8;
        }
        if (bi1Var == bi1.PING) {
            return (byte) 9;
        }
        if (bi1Var == bi1.PONG) {
            return (byte) 10;
        }
        throw new IllegalArgumentException("Don't know how to handle " + bi1Var.toString());
    }

    public final String F(String str) throws NoSuchAlgorithmException {
        try {
            return ub.g(MessageDigest.getInstance("SHA1").digest((str.trim() + WebSocketProtocol.ACCEPT_MAGIC).getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public final long G() {
        long jLimit;
        synchronized (this.i) {
            try {
                jLimit = 0;
                while (this.i.iterator().hasNext()) {
                    jLimit += ((ByteBuffer) r1.next()).limit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jLimit;
    }

    public zm0 H() {
        return this.d;
    }

    public List I() {
        return this.e;
    }

    public List J() {
        return this.g;
    }

    public final byte K(boolean z) {
        return z ? (byte) -128 : (byte) 0;
    }

    public int L() {
        return this.l;
    }

    public final ByteBuffer M() {
        ByteBuffer byteBufferAllocate;
        synchronized (this.i) {
            try {
                long jLimit = 0;
                while (this.i.iterator().hasNext()) {
                    jLimit += ((ByteBuffer) r1.next()).limit();
                }
                A();
                byteBufferAllocate = ByteBuffer.allocate((int) jLimit);
                Iterator it = this.i.iterator();
                while (it.hasNext()) {
                    byteBufferAllocate.put((ByteBuffer) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public un0 N() {
        return this.f;
    }

    public final String O() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(calendar.getTime());
    }

    public final int P(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 125) {
            return 1;
        }
        return byteBuffer.remaining() <= 65535 ? 2 : 8;
    }

    public final void Q(jo2 jo2Var, RuntimeException runtimeException) {
        this.c.a("Runtime exception during onWebsocketMessage", runtimeException);
        jo2Var.v().onWebsocketError(jo2Var, runtimeException);
    }

    public final void R(jo2 jo2Var, th0 th0Var) {
        try {
            jo2Var.v().onWebsocketMessage(jo2Var, th0Var.f());
        } catch (RuntimeException e) {
            Q(jo2Var, e);
        }
    }

    public final void S(jo2 jo2Var, th0 th0Var) {
        int iO;
        String strP;
        if (th0Var instanceof qs) {
            qs qsVar = (qs) th0Var;
            iO = qsVar.o();
            strP = qsVar.p();
        } else {
            iO = WebSocketProtocol.CLOSE_NO_STATUS_CODE;
            strP = "";
        }
        if (jo2Var.s() == dv1.CLOSING) {
            jo2Var.f(iO, strP, true);
        } else if (l() == rs.TWOWAY) {
            jo2Var.c(iO, strP, true);
        } else {
            jo2Var.n(iO, strP, false);
        }
    }

    public final void T(jo2 jo2Var, th0 th0Var, bi1 bi1Var) throws vt0 {
        bi1 bi1Var2 = bi1.CONTINUOUS;
        if (bi1Var != bi1Var2) {
            V(th0Var);
        } else if (th0Var.e()) {
            U(jo2Var, th0Var);
        } else if (this.h == null) {
            this.c.b("Protocol error: Continuous frame sequence was not started.");
            throw new vt0(1002, "Continuous frame sequence was not started.");
        }
        if (bi1Var == bi1.TEXT && !mr.b(th0Var.f())) {
            this.c.b("Protocol error: Payload is not UTF8");
            throw new vt0(1007);
        }
        if (bi1Var != bi1Var2 || this.h == null) {
            return;
        }
        z(th0Var.f());
    }

    public final void U(jo2 jo2Var, th0 th0Var) throws vt0 {
        if (this.h == null) {
            this.c.g("Protocol error: Previous continuous frame sequence not completed.");
            throw new vt0(1002, "Continuous frame sequence was not started.");
        }
        z(th0Var.f());
        A();
        if (this.h.c() == bi1.TEXT) {
            ((uh0) this.h).j(M());
            ((uh0) this.h).h();
            try {
                jo2Var.v().onWebsocketMessage(jo2Var, mr.e(this.h.f()));
            } catch (RuntimeException e) {
                Q(jo2Var, e);
            }
        } else if (this.h.c() == bi1.BINARY) {
            ((uh0) this.h).j(M());
            ((uh0) this.h).h();
            try {
                jo2Var.v().onWebsocketMessage(jo2Var, this.h.f());
            } catch (RuntimeException e2) {
                Q(jo2Var, e2);
            }
        }
        this.h = null;
        B();
    }

    public final void V(th0 th0Var) throws vt0 {
        if (this.h != null) {
            this.c.g("Protocol error: Previous continuous frame sequence not completed.");
            throw new vt0(1002, "Previous continuous frame sequence not completed.");
        }
        this.h = th0Var;
        z(th0Var.f());
        A();
    }

    public final void W(jo2 jo2Var, th0 th0Var) {
        try {
            jo2Var.v().onWebsocketMessage(jo2Var, mr.e(th0Var.f()));
        } catch (RuntimeException e) {
            Q(jo2Var, e);
        }
    }

    public final byte[] X(long j, int i) {
        byte[] bArr = new byte[i];
        int i2 = (i * 8) - 8;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) (j >>> (i2 - (i3 * 8)));
        }
        return bArr;
    }

    public final bi1 Y(byte b) throws xt0 {
        if (b == 0) {
            return bi1.CONTINUOUS;
        }
        if (b == 1) {
            return bi1.TEXT;
        }
        if (b == 2) {
            return bi1.BINARY;
        }
        switch (b) {
            case 8:
                return bi1.CLOSING;
            case 9:
                return bi1.PING;
            case 10:
                return bi1.PONG;
            default:
                throw new xt0("Unknown opcode " + ((int) b));
        }
    }

    public final th0 Z(ByteBuffer byteBuffer) throws sr0, s11, xt0 {
        if (byteBuffer == null) {
            throw new IllegalArgumentException();
        }
        int iRemaining = byteBuffer.remaining();
        int iD = 2;
        b0(iRemaining, 2);
        byte b = byteBuffer.get();
        boolean z = (b >> 8) != 0;
        boolean z2 = (b & 64) != 0;
        boolean z3 = (b & 32) != 0;
        boolean z4 = (b & 16) != 0;
        byte b2 = byteBuffer.get();
        boolean z5 = (b2 & (-128)) != 0;
        int iC = (byte) (b2 & 127);
        bi1 bi1VarY = Y((byte) (b & 15));
        if (iC < 0 || iC > 125) {
            a aVarC0 = c0(byteBuffer, bi1VarY, iC, iRemaining, 2);
            iC = aVarC0.c();
            iD = aVarC0.d();
        }
        a0(iC);
        b0(iRemaining, iD + (z5 ? 4 : 0) + iC);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(d(iC));
        if (z5) {
            byte[] bArr = new byte[4];
            byteBuffer.get(bArr);
            for (int i = 0; i < iC; i++) {
                byteBufferAllocate.put((byte) (byteBuffer.get() ^ bArr[i % 4]));
            }
        } else {
            byteBufferAllocate.put(byteBuffer.array(), byteBuffer.position(), byteBufferAllocate.limit());
            byteBuffer.position(byteBuffer.position() + byteBufferAllocate.limit());
        }
        uh0 uh0VarG = uh0.g(bi1VarY);
        uh0VarG.i(z);
        uh0VarG.k(z2);
        uh0VarG.l(z3);
        uh0VarG.m(z4);
        byteBufferAllocate.flip();
        uh0VarG.j(byteBufferAllocate);
        H().c(uh0VarG);
        H().g(uh0VarG);
        if (this.c.e()) {
            this.c.d("afterDecoding({}): {}", Integer.valueOf(uh0VarG.f().remaining()), uh0VarG.f().remaining() > 1000 ? "too big to display" : new String(uh0VarG.f().array()));
        }
        uh0VarG.h();
        return uh0VarG;
    }

    @Override // defpackage.f60
    public el0 a(ns nsVar, e22 e22Var) {
        if (!c(e22Var)) {
            this.c.g("acceptHandshakeAsClient - Missing/wrong upgrade or connection in handshake.");
            return el0.NOT_MATCHED;
        }
        if (!nsVar.f("Sec-WebSocket-Key") || !e22Var.f("Sec-WebSocket-Accept")) {
            this.c.g("acceptHandshakeAsClient - Missing Sec-WebSocket-Key or Sec-WebSocket-Accept");
            return el0.NOT_MATCHED;
        }
        if (!F(nsVar.j("Sec-WebSocket-Key")).equals(e22Var.j("Sec-WebSocket-Accept"))) {
            this.c.g("acceptHandshakeAsClient - Wrong key for Sec-WebSocket-Key.");
            return el0.NOT_MATCHED;
        }
        el0 el0Var = el0.NOT_MATCHED;
        String strJ = e22Var.j("Sec-WebSocket-Extensions");
        Iterator it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zm0 zm0Var = (zm0) it.next();
            if (zm0Var.d(strJ)) {
                this.d = zm0Var;
                el0Var = el0.MATCHED;
                this.c.c("acceptHandshakeAsClient - Matching extension found: {}", zm0Var);
                break;
            }
        }
        el0 el0VarC = C(e22Var.j("Sec-WebSocket-Protocol"));
        el0 el0Var2 = el0.MATCHED;
        if (el0VarC == el0Var2 && el0Var == el0Var2) {
            return el0Var2;
        }
        this.c.g("acceptHandshakeAsClient - No matching extension or protocol found.");
        return el0.NOT_MATCHED;
    }

    public final void a0(long j) throws s11 {
        if (j > 2147483647L) {
            this.c.g("Limit exedeed: Payloadsize is to big...");
            throw new s11("Payloadsize is to big...");
        }
        int i = this.l;
        if (j > i) {
            this.c.d("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(i), Long.valueOf(j));
            throw new s11("Payload limit reached.", this.l);
        }
        if (j >= 0) {
            return;
        }
        this.c.g("Limit underflow: Payloadsize is to little...");
        throw new s11("Payloadsize is to little...");
    }

    @Override // defpackage.f60
    public el0 b(ns nsVar) {
        if (r(nsVar) != 13) {
            this.c.g("acceptHandshakeAsServer - Wrong websocket version.");
            return el0.NOT_MATCHED;
        }
        el0 el0Var = el0.NOT_MATCHED;
        String strJ = nsVar.j("Sec-WebSocket-Extensions");
        Iterator it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zm0 zm0Var = (zm0) it.next();
            if (zm0Var.b(strJ)) {
                this.d = zm0Var;
                el0Var = el0.MATCHED;
                this.c.c("acceptHandshakeAsServer - Matching extension found: {}", zm0Var);
                break;
            }
        }
        el0 el0VarC = C(nsVar.j("Sec-WebSocket-Protocol"));
        el0 el0Var2 = el0.MATCHED;
        if (el0VarC == el0Var2 && el0Var == el0Var2) {
            return el0Var2;
        }
        this.c.g("acceptHandshakeAsServer - No matching extension or protocol found.");
        return el0.NOT_MATCHED;
    }

    public final void b0(int i, int i2) throws sr0 {
        if (i >= i2) {
            return;
        }
        this.c.g("Incomplete frame: maxpacketsize < realpacketsize");
        throw new sr0(i2);
    }

    public final a c0(ByteBuffer byteBuffer, bi1 bi1Var, int i, int i2, int i3) throws sr0, s11, xt0 {
        int i4;
        int iIntValue;
        if (bi1Var == bi1.PING || bi1Var == bi1.PONG || bi1Var == bi1.CLOSING) {
            this.c.g("Invalid frame: more than 125 octets");
            throw new xt0("more than 125 octets");
        }
        if (i == 126) {
            i4 = i3 + 2;
            b0(i2, i4);
            iIntValue = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
        } else {
            i4 = i3 + 8;
            b0(i2, i4);
            byte[] bArr = new byte[8];
            for (int i5 = 0; i5 < 8; i5++) {
                bArr[i5] = byteBuffer.get();
            }
            long jLongValue = new BigInteger(bArr).longValue();
            a0(jLongValue);
            iIntValue = (int) jLongValue;
        }
        return new a(iIntValue, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g60 g60Var = (g60) obj;
        if (this.l != g60Var.L()) {
            return false;
        }
        zm0 zm0Var = this.d;
        if (zm0Var == null ? g60Var.H() != null : !zm0Var.equals(g60Var.H())) {
            return false;
        }
        un0 un0Var = this.f;
        un0 un0VarN = g60Var.N();
        return un0Var != null ? un0Var.equals(un0VarN) : un0VarN == null;
    }

    @Override // defpackage.f60
    public f60 f() {
        ArrayList arrayList = new ArrayList();
        Iterator it = I().iterator();
        while (it.hasNext()) {
            arrayList.add(((zm0) it.next()).a());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = J().iterator();
        while (it2.hasNext()) {
            arrayList2.add(((un0) it2.next()).a());
        }
        return new g60(arrayList, arrayList2, this.l);
    }

    @Override // defpackage.f60
    public ByteBuffer g(th0 th0Var) {
        H().f(th0Var);
        if (this.c.e()) {
            this.c.d("afterEnconding({}): {}", Integer.valueOf(th0Var.f().remaining()), th0Var.f().remaining() > 1000 ? "too big to display" : new String(th0Var.f().array()));
        }
        return D(th0Var);
    }

    @Override // defpackage.f60
    public List h(String str, boolean z) {
        rc2 rc2Var = new rc2();
        rc2Var.j(ByteBuffer.wrap(mr.f(str)));
        rc2Var.n(z);
        try {
            rc2Var.h();
            return Collections.singletonList(rc2Var);
        } catch (vt0 e) {
            throw new ve1(e);
        }
    }

    public int hashCode() {
        zm0 zm0Var = this.d;
        int iHashCode = (zm0Var != null ? zm0Var.hashCode() : 0) * 31;
        un0 un0Var = this.f;
        int iHashCode2 = (iHashCode + (un0Var != null ? un0Var.hashCode() : 0)) * 31;
        int i = this.l;
        return iHashCode2 + (i ^ (i >>> 32));
    }

    @Override // defpackage.f60
    public List i(ByteBuffer byteBuffer, boolean z) {
        nd ndVar = new nd();
        ndVar.j(byteBuffer);
        ndVar.n(z);
        try {
            ndVar.h();
            return Collections.singletonList(ndVar);
        } catch (vt0 e) {
            throw new ve1(e);
        }
    }

    @Override // defpackage.f60
    public rs l() {
        return rs.TWOWAY;
    }

    @Override // defpackage.f60
    public os m(os osVar) {
        osVar.d("Upgrade", "websocket");
        osVar.d("Connection", "Upgrade");
        byte[] bArr = new byte[16];
        this.k.nextBytes(bArr);
        osVar.d("Sec-WebSocket-Key", ub.g(bArr));
        osVar.d("Sec-WebSocket-Version", "13");
        StringBuilder sb = new StringBuilder();
        for (zm0 zm0Var : this.e) {
            if (zm0Var.e() != null && zm0Var.e().length() != 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(zm0Var.e());
            }
        }
        if (sb.length() != 0) {
            osVar.d("Sec-WebSocket-Extensions", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        for (un0 un0Var : this.g) {
            if (un0Var.b().length() != 0) {
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(un0Var.b());
            }
        }
        if (sb2.length() != 0) {
            osVar.d("Sec-WebSocket-Protocol", sb2.toString());
        }
        return osVar;
    }

    @Override // defpackage.f60
    public bl0 n(ns nsVar, f22 f22Var) throws yt0 {
        f22Var.d("Upgrade", "websocket");
        f22Var.d("Connection", nsVar.j("Connection"));
        String strJ = nsVar.j("Sec-WebSocket-Key");
        if (strJ == null) {
            throw new yt0("missing Sec-WebSocket-Key");
        }
        f22Var.d("Sec-WebSocket-Accept", F(strJ));
        if (H().h().length() != 0) {
            f22Var.d("Sec-WebSocket-Extensions", H().h());
        }
        if (N() != null && N().b().length() != 0) {
            f22Var.d("Sec-WebSocket-Protocol", N().b());
        }
        f22Var.i("Web Socket Protocol Handshake");
        f22Var.d("Server", "TooTallNate Java-WebSocket");
        f22Var.d("Date", O());
        return f22Var;
    }

    @Override // defpackage.f60
    public void o(jo2 jo2Var, th0 th0Var) throws vt0 {
        bi1 bi1VarC = th0Var.c();
        if (bi1VarC == bi1.CLOSING) {
            S(jo2Var, th0Var);
            return;
        }
        if (bi1VarC == bi1.PING) {
            jo2Var.v().onWebsocketPing(jo2Var, th0Var);
            return;
        }
        if (bi1VarC == bi1.PONG) {
            jo2Var.M();
            jo2Var.v().onWebsocketPong(jo2Var, th0Var);
            return;
        }
        if (!th0Var.e() || bi1VarC == bi1.CONTINUOUS) {
            T(jo2Var, th0Var, bi1VarC);
            return;
        }
        if (this.h != null) {
            this.c.b("Protocol error: Continuous frame sequence not completed.");
            throw new vt0(1002, "Continuous frame sequence not completed.");
        }
        if (bi1VarC == bi1.TEXT) {
            W(jo2Var, th0Var);
        } else if (bi1VarC == bi1.BINARY) {
            R(jo2Var, th0Var);
        } else {
            this.c.b("non control or continious frame expected");
            throw new vt0(1002, "non control or continious frame expected");
        }
    }

    @Override // defpackage.f60
    public void s() {
        this.j = null;
        zm0 zm0Var = this.d;
        if (zm0Var != null) {
            zm0Var.reset();
        }
        this.d = new m00();
        this.f = null;
    }

    @Override // defpackage.f60
    public String toString() {
        String string = super.toString();
        if (H() != null) {
            string = string + " extension: " + H().toString();
        }
        if (N() != null) {
            string = string + " protocol: " + N().toString();
        }
        return string + " max frame size: " + this.l;
    }

    @Override // defpackage.f60
    public List u(ByteBuffer byteBuffer) {
        LinkedList linkedList;
        while (true) {
            linkedList = new LinkedList();
            if (this.j == null) {
                break;
            }
            try {
                byteBuffer.mark();
                int iRemaining = byteBuffer.remaining();
                int iRemaining2 = this.j.remaining();
                if (iRemaining2 > iRemaining) {
                    this.j.put(byteBuffer.array(), byteBuffer.position(), iRemaining);
                    byteBuffer.position(byteBuffer.position() + iRemaining);
                    return Collections.emptyList();
                }
                this.j.put(byteBuffer.array(), byteBuffer.position(), iRemaining2);
                byteBuffer.position(byteBuffer.position() + iRemaining2);
                linkedList.add(Z((ByteBuffer) this.j.duplicate().position(0)));
                this.j = null;
            } catch (sr0 e) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(d(e.a()));
                this.j.rewind();
                byteBufferAllocate.put(this.j);
                this.j = byteBufferAllocate;
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(Z(byteBuffer));
            } catch (sr0 e2) {
                byteBuffer.reset();
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(d(e2.a()));
                this.j = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            }
        }
        return linkedList;
    }

    public final void z(ByteBuffer byteBuffer) {
        synchronized (this.i) {
            this.i.add(byteBuffer);
        }
    }

    public g60(List list, List list2, int i) {
        this.c = c41.i(g60.class);
        this.d = new m00();
        this.k = new Random();
        if (list == null || list2 == null || i < 1) {
            throw new IllegalArgumentException();
        }
        this.e = new ArrayList(list.size());
        this.g = new ArrayList(list2.size());
        this.i = new ArrayList();
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((zm0) it.next()).getClass().equals(m00.class)) {
                z = true;
            }
        }
        this.e.addAll(list);
        if (!z) {
            List list3 = this.e;
            list3.add(list3.size(), this.d);
        }
        this.g.addAll(list2);
        this.l = i;
    }
}
