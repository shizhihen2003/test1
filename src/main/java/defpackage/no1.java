package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Size;
import androidx.camera.view.b;

/* loaded from: classes.dex */
public class no1 extends eb1 {
    public static final PointF d = new PointF(2.0f, 2.0f);
    public final b b;
    public Matrix c;

    public no1(b bVar) {
        this.b = bVar;
    }

    @Override // defpackage.eb1
    public PointF a(float f, float f2) {
        float[] fArr = {f, f2};
        synchronized (this) {
            try {
                Matrix matrix = this.c;
                if (matrix == null) {
                    return d;
                }
                matrix.mapPoints(fArr);
                return new PointF(fArr[0], fArr[1]);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(Size size, int i) {
        zd2.a();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0) {
                    this.c = this.b.c(size, i);
                    return;
                }
                this.c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
