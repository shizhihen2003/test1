package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public abstract class in2 extends rn2 {
    public static boolean c = true;

    @Override // defpackage.rn2
    public void a(View view) {
    }

    @Override // defpackage.rn2
    public float b(View view) {
        if (c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // defpackage.rn2
    public void c(View view) {
    }

    @Override // defpackage.rn2
    public void e(View view, float f) {
        if (c) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                c = false;
            }
        }
        view.setAlpha(f);
    }
}
