package defpackage;

import android.util.Log;
import com.alibaba.idst.nui.FileUtil;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class w31 {
    public static boolean a = true;
    public static int b = 1;

    public static void a(String str) {
        if (!a || b > 3) {
            return;
        }
        d();
    }

    public static void b(Throwable th) {
        if (!a || b > 6) {
            return;
        }
        d();
        f(th);
    }

    public static String c(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        return "CameraScan|" + String.format(Locale.getDefault(), "%s.%s(%s:%d)", className.substring(className.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR) + 1), stackTraceElement.getMethodName(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()));
    }

    public static String d() {
        return c(e(5));
    }

    public static StackTraceElement e(int i) {
        return Thread.currentThread().getStackTrace()[i];
    }

    public static String f(Throwable th) {
        return Log.getStackTraceString(th);
    }

    public static void g(Throwable th) {
        if (!a || b > 5) {
            return;
        }
        d();
        f(th);
    }
}
