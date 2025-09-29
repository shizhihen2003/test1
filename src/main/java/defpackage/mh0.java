package defpackage;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class mh0 {
    public static final oh0 a = new nh0();
    public static final oh0 b = b();

    public static void a(Fragment fragment, Fragment fragment2, boolean z, q8 q8Var, boolean z2) {
        if (z) {
            fragment2.getEnterTransitionCallback();
        } else {
            fragment.getEnterTransitionCallback();
        }
    }

    public static oh0 b() {
        try {
            return (oh0) ph0.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void c(q8 q8Var, q8 q8Var2) {
        for (int size = q8Var.size() - 1; size >= 0; size--) {
            if (!q8Var2.containsKey((String) q8Var.m(size))) {
                q8Var.k(size);
            }
        }
    }

    public static void d(ArrayList arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i);
        }
    }
}
