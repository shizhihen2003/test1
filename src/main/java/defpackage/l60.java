package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public abstract class l60 implements px1, as0 {
    public final Drawable a;

    public l60(Drawable drawable) {
        this.a = (Drawable) qn1.d(drawable);
    }

    @Override // defpackage.px1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.a.getConstantState();
        return constantState == null ? this.a : constantState.newDrawable();
    }

    public void initialize() {
        Drawable drawable = this.a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof fj0) {
            ((fj0) drawable).e().prepareToDraw();
        }
    }
}
