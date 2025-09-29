package defpackage;

import android.content.res.Resources;
import android.util.TypedValue;

/* loaded from: classes.dex */
public abstract class nu {
    public static void a(Resources resources, int i, int i2, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
        resources.getValueForDensity(i, i2, typedValue, z);
    }
}
