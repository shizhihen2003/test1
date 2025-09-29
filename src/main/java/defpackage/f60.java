package defpackage;

import com.hyphenate.util.HanziToPinyin;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class f60 {
    public sy1 a = null;
    public bi1 b = null;

    public static ByteBuffer p(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b = 48;
        while (byteBuffer.hasRemaining()) {
            byte b2 = byteBuffer.get();
            byteBufferAllocate.put(b2);
            if (b == 13 && b2 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                return byteBufferAllocate;
            }
            b = b2;
        }
        byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
        return null;
    }

    public static String q(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferP = p(byteBuffer);
        if (byteBufferP == null) {
            return null;
        }
        return mr.d(byteBufferP.array(), 0, byteBufferP.limit());
    }

    public static bl0 w(ByteBuffer byteBuffer, sy1 sy1Var) throws yt0 {
        String strQ = q(byteBuffer);
        if (strQ == null) {
            throw new tr0(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = strQ.split(HanziToPinyin.Token.SEPARATOR, 3);
        if (strArrSplit.length != 3) {
            throw new yt0();
        }
        bl0 bl0VarX = sy1Var == sy1.CLIENT ? x(strArrSplit, strQ) : y(strArrSplit, strQ);
        String strQ2 = q(byteBuffer);
        while (strQ2 != null && strQ2.length() > 0) {
            String[] strArrSplit2 = strQ2.split(":", 2);
            if (strArrSplit2.length != 2) {
                throw new yt0("not an http header");
            }
            if (bl0VarX.f(strArrSplit2[0])) {
                bl0VarX.d(strArrSplit2[0], bl0VarX.j(strArrSplit2[0]) + "; " + strArrSplit2[1].replaceFirst("^ +", ""));
            } else {
                bl0VarX.d(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", ""));
            }
            strQ2 = q(byteBuffer);
        }
        if (strQ2 != null) {
            return bl0VarX;
        }
        throw new tr0();
    }

    public static bl0 x(String[] strArr, String str) throws yt0 {
        if (!"101".equals(strArr[1])) {
            throw new yt0(String.format("Invalid status code received: %s Status line: %s", strArr[1], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[0])) {
            throw new yt0(String.format("Invalid status line received: %s Status line: %s", strArr[0], str));
        }
        dl0 dl0Var = new dl0();
        dl0Var.g(Short.parseShort(strArr[1]));
        dl0Var.i(strArr[2]);
        return dl0Var;
    }

    public static bl0 y(String[] strArr, String str) throws yt0 {
        if (!"GET".equalsIgnoreCase(strArr[0])) {
            throw new yt0(String.format("Invalid request method received: %s Status line: %s", strArr[0], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[2])) {
            throw new yt0(String.format("Invalid status line received: %s Status line: %s", strArr[2], str));
        }
        cl0 cl0Var = new cl0();
        cl0Var.h(strArr[1]);
        return cl0Var;
    }

    public abstract el0 a(ns nsVar, e22 e22Var);

    public abstract el0 b(ns nsVar);

    public boolean c(fl0 fl0Var) {
        return fl0Var.j("Upgrade").equalsIgnoreCase("websocket") && fl0Var.j("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade");
    }

    public int d(int i) throws vt0 {
        if (i >= 0) {
            return i;
        }
        throw new vt0(1002, "Negative count");
    }

    public List e(bi1 bi1Var, ByteBuffer byteBuffer, boolean z) {
        uh0 ndVar;
        bi1 bi1Var2 = bi1.BINARY;
        if (bi1Var != bi1Var2 && bi1Var != bi1.TEXT) {
            throw new IllegalArgumentException("Only Opcode.BINARY or  Opcode.TEXT are allowed");
        }
        if (this.b != null) {
            ndVar = new kx();
        } else {
            this.b = bi1Var;
            ndVar = bi1Var == bi1Var2 ? new nd() : bi1Var == bi1.TEXT ? new rc2() : null;
        }
        ndVar.j(byteBuffer);
        ndVar.i(z);
        try {
            ndVar.h();
            if (z) {
                this.b = null;
            } else {
                this.b = bi1Var;
            }
            return Collections.singletonList(ndVar);
        } catch (vt0 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract f60 f();

    public abstract ByteBuffer g(th0 th0Var);

    public abstract List h(String str, boolean z);

    public abstract List i(ByteBuffer byteBuffer, boolean z);

    public List j(fl0 fl0Var) {
        return k(fl0Var, true);
    }

    public List k(fl0 fl0Var, boolean z) {
        StringBuilder sb = new StringBuilder(100);
        if (fl0Var instanceof ns) {
            sb.append("GET ");
            sb.append(((ns) fl0Var).b());
            sb.append(" HTTP/1.1");
        } else {
            if (!(fl0Var instanceof e22)) {
                throw new IllegalArgumentException("unknown role");
            }
            sb.append("HTTP/1.1 101 ");
            sb.append(((e22) fl0Var).e());
        }
        sb.append("\r\n");
        Iterator itC = fl0Var.c();
        while (itC.hasNext()) {
            String str = (String) itC.next();
            String strJ = fl0Var.j(str);
            sb.append(str);
            sb.append(": ");
            sb.append(strJ);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        byte[] bArrA = mr.a(sb.toString());
        byte[] content = z ? fl0Var.getContent() : null;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((content == null ? 0 : content.length) + bArrA.length);
        byteBufferAllocate.put(bArrA);
        if (content != null) {
            byteBufferAllocate.put(content);
        }
        byteBufferAllocate.flip();
        return Collections.singletonList(byteBufferAllocate);
    }

    public abstract rs l();

    public abstract os m(os osVar);

    public abstract bl0 n(ns nsVar, f22 f22Var);

    public abstract void o(jo2 jo2Var, th0 th0Var);

    public int r(fl0 fl0Var) {
        String strJ = fl0Var.j("Sec-WebSocket-Version");
        if (strJ.length() > 0) {
            try {
                return new Integer(strJ.trim()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    public abstract void s();

    public void t(sy1 sy1Var) {
        this.a = sy1Var;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public abstract List u(ByteBuffer byteBuffer);

    public fl0 v(ByteBuffer byteBuffer) {
        return w(byteBuffer, this.a);
    }
}
