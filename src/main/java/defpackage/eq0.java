package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes.dex */
public class eq0 extends oc {
    public final Paint D;
    public final Rect E;
    public final Rect F;
    public final a61 G;
    public mc H;
    public mc I;

    public eq0(x51 x51Var, v01 v01Var) {
        super(x51Var, v01Var);
        this.D = new q01(3);
        this.E = new Rect();
        this.F = new Rect();
        this.G = x51Var.M(v01Var.m());
    }

    public final Bitmap P() {
        Bitmap bitmap;
        mc mcVar = this.I;
        if (mcVar != null && (bitmap = (Bitmap) mcVar.h()) != null) {
            return bitmap;
        }
        Bitmap bitmapE = this.p.E(this.q.m());
        if (bitmapE != null) {
            return bitmapE;
        }
        a61 a61Var = this.G;
        if (a61Var != null) {
            return a61Var.a();
        }
        return null;
    }

    @Override // defpackage.oc, defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        if (this.G != null) {
            float fE = gk2.e();
            rectF.set(0.0f, 0.0f, this.G.e() * fE, this.G.c() * fE);
            this.o.mapRect(rectF);
        }
    }

    @Override // defpackage.oc, defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        super.g(obj, m61Var);
        if (obj == f61.K) {
            if (m61Var == null) {
                this.H = null;
                return;
            } else {
                this.H = new jk2(m61Var);
                return;
            }
        }
        if (obj == f61.N) {
            if (m61Var == null) {
                this.I = null;
            } else {
                this.I = new jk2(m61Var);
            }
        }
    }

    @Override // defpackage.oc
    public void u(Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmapP = P();
        if (bitmapP == null || bitmapP.isRecycled() || this.G == null) {
            return;
        }
        float fE = gk2.e();
        this.D.setAlpha(i);
        mc mcVar = this.H;
        if (mcVar != null) {
            this.D.setColorFilter((ColorFilter) mcVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.E.set(0, 0, bitmapP.getWidth(), bitmapP.getHeight());
        if (this.p.N()) {
            this.F.set(0, 0, (int) (this.G.e() * fE), (int) (this.G.c() * fE));
        } else {
            this.F.set(0, 0, (int) (bitmapP.getWidth() * fE), (int) (bitmapP.getHeight() * fE));
        }
        canvas.drawBitmap(bitmapP, this.E, this.F, this.D);
        canvas.restore();
    }
}
