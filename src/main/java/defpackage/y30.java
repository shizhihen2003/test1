package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public class y30 {
    public final float a;

    public y30(float f) {
        this.a = f;
    }

    public static y30 a(Context context) {
        return new y30(context.getResources().getDisplayMetrics().density);
    }

    public int b(int i) {
        return (int) ((i * this.a) + 0.5f);
    }
}
