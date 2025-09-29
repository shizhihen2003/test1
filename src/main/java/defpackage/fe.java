package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public class fe implements ee {
    @Override // defpackage.ee
    public void a(int i) {
    }

    @Override // defpackage.ee
    public void b() {
    }

    @Override // defpackage.ee
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.ee
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.ee
    public Bitmap e(int i, int i2, Bitmap.Config config) {
        return d(i, i2, config);
    }
}
