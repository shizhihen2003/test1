package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.camera.core.q;
import androidx.camera.view.PreviewView;
import com.hyphenate.util.HanziToPinyin;
import defpackage.b41;
import defpackage.gn;
import defpackage.rn1;
import defpackage.zf2;

/* loaded from: classes.dex */
public final class b {
    public static final PreviewView.f g = PreviewView.f.FILL_CENTER;
    public Size a;
    public Rect b;
    public int c;
    public int d;
    public boolean e;
    public PreviewView.f f = g;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PreviewView.f.values().length];
            a = iArr;
            try {
                iArr[PreviewView.f.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PreviewView.f.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[PreviewView.f.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[PreviewView.f.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[PreviewView.f.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[PreviewView.f.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static RectF b(RectF rectF, float f) {
        float f2 = f + f;
        return new RectF(f2 - rectF.right, rectF.top, f2 - rectF.left, rectF.bottom);
    }

    public static void n(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.f fVar) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.a[fVar.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                b41.c("PreviewTransform", "Unexpected crop rect: " + fVar);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (fVar == PreviewView.f.FIT_CENTER || fVar == PreviewView.f.FIT_START || fVar == PreviewView.f.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    public Bitmap a(Bitmap bitmap, Size size, int i) {
        if (!k()) {
            return bitmap;
        }
        Matrix matrixI = i();
        RectF rectFJ = j(size, i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixI);
        matrix.postScale(rectFJ.width() / this.a.getWidth(), rectFJ.height() / this.a.getHeight());
        matrix.postTranslate(rectFJ.left, rectFJ.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public Matrix c(Size size, int i) {
        if (!k()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, this.a.getWidth(), this.a.getHeight()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    public RectF d(Size size, int i) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeE = e();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeE.getWidth(), sizeE.getHeight());
        Matrix matrix = new Matrix();
        n(matrix, rectF2, rectF, this.f);
        matrix.mapRect(rectF2);
        return i == 1 ? b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    public final Size e() {
        return zf2.f(this.c) ? new Size(this.b.height(), this.b.width()) : new Size(this.b.width(), this.b.height());
    }

    public PreviewView.f f() {
        return this.f;
    }

    public Rect g() {
        return this.b;
    }

    public Matrix h(Size size, int i) {
        rn1.i(k());
        Matrix matrixC = zf2.c(new RectF(this.b), l(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : d(size, i), this.c);
        if (this.e) {
            if (zf2.f(this.c)) {
                matrixC.preScale(1.0f, -1.0f, this.b.centerX(), this.b.centerY());
            } else {
                matrixC.preScale(-1.0f, 1.0f, this.b.centerX(), this.b.centerY());
            }
        }
        return matrixC;
    }

    public Matrix i() {
        rn1.i(k());
        RectF rectF = new RectF(0.0f, 0.0f, this.a.getWidth(), this.a.getHeight());
        return zf2.c(rectF, rectF, -gn.b(this.d));
    }

    public final RectF j(Size size, int i) {
        rn1.i(k());
        Matrix matrixH = h(size, i);
        RectF rectF = new RectF(0.0f, 0.0f, this.a.getWidth(), this.a.getHeight());
        matrixH.mapRect(rectF);
        return rectF;
    }

    public final boolean k() {
        return (this.b == null || this.a == null || this.d == -1) ? false : true;
    }

    public boolean l(Size size) {
        return zf2.g(size, true, e(), false);
    }

    public void m(int i, int i2) {
        this.c = i;
        this.d = i2;
    }

    public void o(PreviewView.f fVar) {
        this.f = fVar;
    }

    public void p(q.g gVar, Size size, boolean z) {
        b41.a("PreviewTransform", "Transformation info set: " + gVar + HanziToPinyin.Token.SEPARATOR + size + HanziToPinyin.Token.SEPARATOR + z);
        this.b = gVar.a();
        this.c = gVar.b();
        this.d = gVar.c();
        this.a = size;
        this.e = z;
    }

    public void q(Size size, int i, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            b41.k("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (k()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(i());
            } else {
                Display display = view.getDisplay();
                if (display != null && display.getRotation() != this.d) {
                    b41.c("PreviewTransform", "Non-display rotation not supported with SurfaceView / PERFORMANCE mode.");
                }
            }
            RectF rectFJ = j(size, i);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFJ.width() / this.a.getWidth());
            view.setScaleY(rectFJ.height() / this.a.getHeight());
            view.setTranslationX(rectFJ.left - view.getLeft());
            view.setTranslationY(rectFJ.top - view.getTop());
        }
    }
}
