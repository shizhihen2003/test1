package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import defpackage.lx2;

/* loaded from: classes.dex */
public final class kx2 extends ex2 {
    public static kx2 h;
    public Handler g;

    public static class a extends Handler {
        public /* synthetic */ a(Looper looper, byte b) {
            this(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                int i = message.what;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public a(Looper looper) {
            super(looper);
        }

        public a() {
        }
    }

    public kx2() {
        try {
            if (Looper.myLooper() == null) {
                this.g = new a(Looper.getMainLooper(), (byte) 0);
            } else {
                this.g = new a();
            }
        } catch (Throwable th) {
            mw2.o(th, "NetManger", "NetManger1");
            th.printStackTrace();
        }
    }

    public static mx2 c(lx2 lx2Var, lx2.b bVar, int i) throws xu2 {
        try {
            ex2.l(lx2Var);
            lx2Var.g(bVar);
            lx2Var.o(i);
            return new hx2().d(lx2Var);
        } catch (xu2 e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new xu2("未知的错误");
        }
    }

    public static kx2 m() {
        return o();
    }

    public static synchronized kx2 o() {
        try {
        } finally {
            return h;
        }
        if (h == null) {
            h = new kx2();
        }
        return h;
    }

    public static mx2 p(lx2 lx2Var, boolean z) throws xu2 {
        byte[] bArr;
        ex2.l(lx2Var);
        lx2Var.h(z ? lx2.c.HTTPS : lx2.c.HTTP);
        mx2 mx2VarC = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (ex2.j(lx2Var)) {
            boolean zK = ex2.k(lx2Var);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                mx2VarC = c(lx2Var, ex2.f(lx2Var, zK), ex2.i(lx2Var, zK));
            } catch (xu2 e) {
                if ((e.h() == 21 && lx2Var.A() == lx2.a.INTERRUPT_IO) || !zK) {
                    throw e;
                }
                z2 = true;
            }
        }
        return (mx2VarC == null || (bArr = mx2VarC.a) == null || bArr.length <= 0) ? c(lx2Var, ex2.g(lx2Var, z2), ex2.a(lx2Var, jElapsedRealtime)) : mx2VarC;
    }

    public static byte[] q(lx2 lx2Var) throws xu2 {
        try {
            mx2 mx2VarP = p(lx2Var, false);
            if (mx2VarP != null) {
                return mx2VarP.a;
            }
            return null;
        } catch (xu2 e) {
            throw e;
        }
    }

    public static byte[] r(lx2 lx2Var) throws xu2 {
        try {
            mx2 mx2VarP = p(lx2Var, true);
            if (mx2VarP != null) {
                return mx2VarP.a;
            }
            return null;
        } catch (xu2 e) {
            throw e;
        }
    }

    public static mx2 s(lx2 lx2Var) {
        return p(lx2Var, lx2Var.D());
    }

    public final byte[] n(lx2 lx2Var) throws xu2 {
        try {
            mx2 mx2VarD = ex2.d(lx2Var, false);
            if (mx2VarD != null) {
                return mx2VarD.a;
            }
            return null;
        } catch (xu2 e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            mw2.p().m(th, "NetManager", "makeSyncPostRequest");
            throw new xu2("未知的错误");
        }
    }
}
