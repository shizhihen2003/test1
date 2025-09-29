package defpackage;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class pn2 extends nn2 {
    public static boolean g = true;

    @Override // defpackage.rn2
    public void f(View view, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i);
        } else if (g) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                g = false;
            }
        }
    }
}
