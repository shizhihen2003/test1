package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public abstract class mu {
    public static void a(View view, Runnable runnable) {
        b(view, runnable);
    }

    public static void b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
