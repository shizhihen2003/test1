package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;

/* loaded from: classes.dex */
public abstract class he implements ag2 {
    @Override // defpackage.ag2
    public final px1 a(Context context, px1 px1Var, int i, int i2) {
        if (!ck2.u(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        ee eeVarF = a.c(context).f();
        Bitmap bitmap = (Bitmap) px1Var.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(eeVarF, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? px1Var : ge.c(bitmapC, eeVarF);
    }

    public abstract Bitmap c(ee eeVar, Bitmap bitmap, int i, int i2);
}
