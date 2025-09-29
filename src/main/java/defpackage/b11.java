package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes.dex */
public final class b11 implements px1, as0 {
    public final Resources a;
    public final px1 b;

    public b11(Resources resources, px1 px1Var) {
        this.a = (Resources) qn1.d(resources);
        this.b = (px1) qn1.d(px1Var);
    }

    public static px1 c(Resources resources, px1 px1Var) {
        if (px1Var == null) {
            return null;
        }
        return new b11(resources, px1Var);
    }

    @Override // defpackage.px1
    public Class a() {
        return BitmapDrawable.class;
    }

    @Override // defpackage.px1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.a, (Bitmap) this.b.get());
    }

    @Override // defpackage.px1
    public int getSize() {
        return this.b.getSize();
    }

    @Override // defpackage.as0
    public void initialize() {
        px1 px1Var = this.b;
        if (px1Var instanceof as0) {
            ((as0) px1Var).initialize();
        }
    }

    @Override // defpackage.px1
    public void recycle() {
        this.b.recycle();
    }
}
