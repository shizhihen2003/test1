package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class re1 extends l60 {
    public re1(Drawable drawable) {
        super(drawable);
    }

    public static px1 c(Drawable drawable) {
        if (drawable != null) {
            return new re1(drawable);
        }
        return null;
    }

    @Override // defpackage.px1
    public Class a() {
        return this.a.getClass();
    }

    @Override // defpackage.px1
    public int getSize() {
        return Math.max(1, this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * 4);
    }

    @Override // defpackage.px1
    public void recycle() {
    }
}
