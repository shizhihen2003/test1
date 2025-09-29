package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import cn.leancloud.websocket.OKWebSocketClient;
import defpackage.lx2;
import java.net.URL;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ex2 {
    public static int a = 0;
    public static String b = "";
    public static HashMap c;
    public static HashMap d;
    public static HashMap e;
    public static ex2 f;

    public interface a {
    }

    public ex2() {
        zu2.O();
    }

    public static int a(lx2 lx2Var, long j) {
        try {
            l(lx2Var);
            long jElapsedRealtime = 0;
            if (j != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            }
            int iY = lx2Var.y();
            if (lx2Var.A() != lx2.a.FIX && lx2Var.A() != lx2.a.SINGLE) {
                long j2 = iY;
                if (jElapsedRealtime < j2) {
                    long j3 = j2 - jElapsedRealtime;
                    if (j3 >= 1000) {
                        return (int) j3;
                    }
                }
                return Math.min(OKWebSocketClient.CODE.NORMAL_CLOSE, lx2Var.y());
            }
            return iY;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static ex2 b() {
        if (f == null) {
            f = new ex2();
        }
        return f;
    }

    private static mx2 c(lx2 lx2Var, lx2.b bVar, int i) throws xu2 {
        try {
            l(lx2Var);
            lx2Var.g(bVar);
            lx2Var.o(i);
            return new hx2().o(lx2Var);
        } catch (xu2 e2) {
            throw e2;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new xu2("未知的错误");
        }
    }

    public static mx2 d(lx2 lx2Var, boolean z) throws xu2 {
        byte[] bArr;
        l(lx2Var);
        lx2Var.h(z ? lx2.c.HTTPS : lx2.c.HTTP);
        mx2 mx2VarC = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (j(lx2Var)) {
            boolean zK = k(lx2Var);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                mx2VarC = c(lx2Var, f(lx2Var, zK), i(lx2Var, zK));
            } catch (xu2 e2) {
                if ((e2.h() == 21 && lx2Var.A() == lx2.a.INTERRUPT_IO) || !zK) {
                    throw e2;
                }
                z2 = true;
            }
        }
        return (mx2VarC == null || (bArr = mx2VarC.a) == null || bArr.length <= 0) ? c(lx2Var, g(lx2Var, z2), a(lx2Var, jElapsedRealtime)) : mx2VarC;
    }

    public static byte[] e(lx2 lx2Var) throws xu2 {
        try {
            mx2 mx2VarD = d(lx2Var, true);
            if (mx2VarD != null) {
                return mx2VarD.a;
            }
            return null;
        } catch (xu2 e2) {
            throw e2;
        }
    }

    public static lx2.b f(lx2 lx2Var, boolean z) {
        return lx2Var.A() == lx2.a.FIX ? lx2.b.FIX_NONDEGRADE : lx2Var.A() == lx2.a.SINGLE ? lx2.b.NEVER_GRADE : z ? lx2.b.FIRST_NONDEGRADE : lx2.b.NEVER_GRADE;
    }

    public static lx2.b g(lx2 lx2Var, boolean z) {
        return lx2Var.A() == lx2.a.FIX ? z ? lx2.b.FIX_DEGRADE_BYERROR : lx2.b.FIX_DEGRADE_ONLY : z ? lx2.b.DEGRADE_BYERROR : lx2.b.DEGRADE_ONLY;
    }

    public static mx2 h(lx2 lx2Var) {
        return d(lx2Var, lx2Var.D());
    }

    public static int i(lx2 lx2Var, boolean z) {
        try {
            l(lx2Var);
            int iY = lx2Var.y();
            int i = zu2.s;
            if (lx2Var.A() != lx2.a.FIX) {
                if (lx2Var.A() != lx2.a.SINGLE && iY >= i && z) {
                    return i;
                }
            }
            return iY;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static boolean j(lx2 lx2Var) throws xu2 {
        l(lx2Var);
        try {
            String strM = lx2Var.m();
            if (TextUtils.isEmpty(strM)) {
                return false;
            }
            String host = new URL(strM).getHost();
            if (!TextUtils.isEmpty(lx2Var.v())) {
                host = lx2Var.v();
            }
            return zu2.U(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean k(lx2 lx2Var) throws xu2 {
        l(lx2Var);
        if (!j(lx2Var)) {
            return true;
        }
        if (lx2Var.t().equals(lx2Var.m()) || lx2Var.A() == lx2.a.SINGLE) {
            return false;
        }
        return zu2.w;
    }

    public static void l(lx2 lx2Var) throws xu2 {
        if (lx2Var == null) {
            throw new xu2("requeust is null");
        }
        if (lx2Var.t() == null || "".equals(lx2Var.t())) {
            throw new xu2("request url is empty");
        }
    }
}
