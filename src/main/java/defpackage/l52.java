package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes.dex */
public class l52 extends oc {
    public final RectF D;
    public final Paint E;
    public final float[] F;
    public final Path G;
    public final v01 H;
    public mc I;

    public l52(x51 x51Var, v01 v01Var) {
        super(x51Var, v01Var);
        this.D = new RectF();
        q01 q01Var = new q01();
        this.E = q01Var;
        this.F = new float[8];
        this.G = new Path();
        this.H = v01Var;
        q01Var.setAlpha(0);
        q01Var.setStyle(Paint.Style.FILL);
        q01Var.setColor(v01Var.o());
    }

    @Override // defpackage.oc, defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        this.D.set(0.0f, 0.0f, this.H.q(), this.H.p());
        this.o.mapRect(this.D);
        rectF.set(this.D);
    }

    @Override // defpackage.oc, defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        super.g(obj, m61Var);
        if (obj == f61.K) {
            if (m61Var == null) {
                this.I = null;
            } else {
                this.I = new jk2(m61Var);
            }
        }
    }

    @Override // defpackage.oc
    public void u(Canvas canvas, Matrix matrix, int i) {
        int iAlpha = Color.alpha(this.H.o());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.x.h() == null ? 100 : ((Integer) this.x.h().h()).intValue())) / 100.0f) * 255.0f);
        this.E.setAlpha(iIntValue);
        mc mcVar = this.I;
        if (mcVar != null) {
            this.E.setColorFilter((ColorFilter) mcVar.h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.H.q();
            float[] fArr2 = this.F;
            fArr2[3] = 0.0f;
            fArr2[4] = this.H.q();
            this.F[5] = this.H.p();
            float[] fArr3 = this.F;
            fArr3[6] = 0.0f;
            fArr3[7] = this.H.p();
            matrix.mapPoints(this.F);
            this.G.reset();
            Path path = this.G;
            float[] fArr4 = this.F;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.G;
            float[] fArr5 = this.F;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.G;
            float[] fArr6 = this.F;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.G;
            float[] fArr7 = this.F;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.G;
            float[] fArr8 = this.F;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.G.close();
            canvas.drawPath(this.G, this.E);
        }
    }
}
