package defpackage;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import defpackage.oe;

/* loaded from: classes.dex */
public abstract class me {

    public static class a {
        public static ColorFilter a(int i, Object obj) {
            return new BlendModeColorFilter(i, (BlendMode) obj);
        }
    }

    public static ColorFilter a(int i, ne neVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object objA = oe.b.a(neVar);
            if (objA != null) {
                return a.a(i, objA);
            }
            return null;
        }
        PorterDuff.Mode modeA = oe.a(neVar);
        if (modeA != null) {
            return new PorterDuffColorFilter(i, modeA);
        }
        return null;
    }
}
