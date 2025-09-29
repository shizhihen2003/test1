package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public class ge implements px1, as0 {
    public final Bitmap a;
    public final ee b;

    public ge(Bitmap bitmap, ee eeVar) {
        this.a = (Bitmap) qn1.e(bitmap, "Bitmap must not be null");
        this.b = (ee) qn1.e(eeVar, "BitmapPool must not be null");
    }

    public static ge c(Bitmap bitmap, ee eeVar) {
        if (bitmap == null) {
            return null;
        }
        return new ge(bitmap, eeVar);
    }

    @Override // defpackage.px1
    public Class a() {
        return Bitmap.class;
    }

    @Override // defpackage.px1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.a;
    }

    @Override // defpackage.px1
    public int getSize() {
        return ck2.h(this.a);
    }

    @Override // defpackage.as0
    public void initialize() {
        this.a.prepareToDraw();
    }

    @Override // defpackage.px1
    public void recycle() {
        this.b.c(this.a);
    }
}
