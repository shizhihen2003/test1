package defpackage;

import cn.leancloud.websocket.OKWebSocketClient;

/* loaded from: classes.dex */
public abstract class zs2 extends lx2 {
    public boolean l;
    public Object m;
    public int n;
    public int o;

    public zs2(Object obj) {
        this();
        this.m = obj;
    }

    private byte[] O() {
        int iB = h81.b();
        kx2 kx2VarM = kx2.m();
        if (iB == 1) {
            return this.l ? kx2VarM.n(this) : kx2.q(this);
        }
        if (iB == 2) {
            return this.l ? ex2.e(this) : kx2.r(this);
        }
        return null;
    }

    public final Object J() {
        if (this.m != null) {
            return P();
        }
        return null;
    }

    public abstract Object K(byte[] bArr);

    public abstract Object L();

    public final Object M(byte[] bArr) {
        return K(bArr);
    }

    public byte[] N() throws c, InterruptedException {
        int i = 0;
        while (i < this.n) {
            try {
                return O();
            } catch (xu2 e) {
                i++;
                if (i >= this.n) {
                    throw new c(e.a());
                }
                try {
                    Thread.sleep(this.o * OKWebSocketClient.CODE.NORMAL_CLOSE);
                    ut2.j(e, "ProtocalHandler", "getData");
                } catch (InterruptedException unused) {
                    throw new c(e.getMessage());
                }
            }
        }
        return null;
    }

    public final Object P() throws c {
        try {
            return M(N());
        } catch (c e) {
            L();
            throw new c(e.a());
        } catch (Throwable th) {
            ut2.j(th, "ProtocalHandler", "GetDataMayThrow");
            return null;
        }
    }

    public zs2() {
        this.l = false;
        this.n = 1;
        this.o = 2;
    }
}
