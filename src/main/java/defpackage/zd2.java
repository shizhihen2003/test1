package defpackage;

import android.os.Looper;

/* loaded from: classes.dex */
public abstract class zd2 {
    public static void a() {
        rn1.j(b(), "Not in application's main thread");
    }

    public static boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
