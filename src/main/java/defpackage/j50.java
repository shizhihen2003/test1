package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class j50 {
    public static final j50 a = new j50();
    public static String b = System.getProperty(n72.a("eW3GAkX+k4B0dskTBP8=\n", "FQSoZ2uN9vA=\n"));
    public static final u31 c = new u31();

    public static final void a(String str, String str2, Object... objArr) {
        rt0.f(str, n72.a("86khj7KMww==\n", "nsxS/NPrpsQ=\n"));
        rt0.f(str2, n72.a("E2/Y\n", "Zw6/JD6uC3s=\n"));
        rt0.f(objArr, n72.a("sR4QVw==\n", "0Gx3JF0hXNA=\n"));
        e(a, 3, str, str2, Arrays.copyOf(objArr, objArr.length), null, 16, null);
    }

    public static /* synthetic */ void e(j50 j50Var, int i, String str, String str2, Object[] objArr, Throwable th, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            th = null;
        }
        j50Var.d(i, str, str2, objArr, th);
    }

    public final String b(String str, Object... objArr) {
        rt0.f(str, n72.a("/D7IQBR/\n", "wEqgKWdBhp0=\n"));
        rt0.f(objArr, n72.a("cjGBkw==\n", "E0Pm4Ir8bes=\n"));
        if (objArr.length == 0) {
            return str;
        }
        m72 m72Var = m72.a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        rt0.e(str2, n72.a("3yF5+lALkjKXYCI=\n", "uU4LlzF/uhw=\n"));
        return str2;
    }

    public final String c(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        rt0.e(string, n72.a("V3MmzJyaISsLMluWxw==\n", "Ixx1uO7zT0w=\n"));
        return string;
    }

    public final synchronized void d(int i, String str, String str2, Object[] objArr, Throwable th) {
        try {
            String strB = b(str, Arrays.copyOf(objArr, objArr.length));
            if (th != null) {
                strB = strB + c(th);
            }
            c.a(i, str2, strB);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
