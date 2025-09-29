package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class qi2 implements vx1 {

    public static final class a implements px1 {
        public final Bitmap a;

        public a(Bitmap bitmap) {
            this.a = bitmap;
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

        @Override // defpackage.px1
        public void recycle() {
        }
    }

    @Override // defpackage.vx1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public px1 b(Bitmap bitmap, int i, int i2, ji1 ji1Var) {
        return new a(bitmap);
    }

    @Override // defpackage.vx1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Bitmap bitmap, ji1 ji1Var) {
        return true;
    }
}
