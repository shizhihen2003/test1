package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public abstract class h20 {
    public static int a(Context context, float f) {
        return (int) ((f * context.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
