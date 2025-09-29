package defpackage;

import java.lang.Thread;

/* loaded from: classes.dex */
public abstract class hw2 {
    public static hw2 c;
    public Thread.UncaughtExceptionHandler a;
    public boolean b = true;

    public static void e(Throwable th, String str, String str2) {
        hw2 hw2Var = c;
        if (hw2Var != null) {
            hw2Var.d(th, 1, str, str2);
        }
    }

    public abstract void a();

    public abstract void b(lv2 lv2Var, String str, String str2);

    public abstract void c(lv2 lv2Var, boolean z);

    public abstract void d(Throwable th, int i, String str, String str2);
}
