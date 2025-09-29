package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.j;

/* loaded from: classes.dex */
public abstract class ij1 {
    public static ij1 j(Bitmap bitmap, la0 la0Var, Rect rect, int i, Matrix matrix, vk vkVar) {
        return new fb(bitmap, la0Var, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i, matrix, vkVar);
    }

    public static ij1 k(j jVar, la0 la0Var, Rect rect, int i, Matrix matrix, vk vkVar) {
        if (jVar.S() == 256) {
            rn1.h(la0Var, "JPEG image must have Exif.");
        }
        return new fb(jVar, la0Var, jVar.S(), new Size(jVar.getWidth(), jVar.getHeight()), rect, i, matrix, vkVar);
    }

    public static ij1 l(byte[] bArr, la0 la0Var, int i, Size size, Rect rect, int i2, Matrix matrix, vk vkVar) {
        return new fb(bArr, la0Var, i, size, rect, i2, matrix, vkVar);
    }

    public abstract vk a();

    public abstract Rect b();

    public abstract Object c();

    public abstract la0 d();

    public abstract int e();

    public abstract int f();

    public abstract Matrix g();

    public abstract Size h();

    public boolean i() {
        return zf2.e(b(), h());
    }
}
