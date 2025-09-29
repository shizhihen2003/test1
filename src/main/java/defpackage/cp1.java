package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.j;
import defpackage.ip1;
import java.io.IOException;

/* loaded from: classes.dex */
public final class cp1 implements ei1 {
    public static Matrix b(int i, Size size, int i2) {
        int i3 = i - i2;
        Size size2 = zf2.f(zf2.p(i3)) ? new Size(size.getHeight(), size.getWidth()) : size;
        return zf2.c(new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), i3);
    }

    public static Rect c(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    public static Matrix d(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    public static boolean e(la0 la0Var, j jVar) {
        return la0Var.u() == jVar.getWidth() && la0Var.p() == jVar.getHeight();
    }

    @Override // defpackage.ei1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ij1 apply(ip1.b bVar) throws mp0 {
        la0 la0VarJ;
        Matrix matrixD;
        int iS;
        j jVarA = bVar.a();
        jp1 jp1VarB = bVar.b();
        if (jVarA.S() == 256) {
            try {
                la0VarJ = la0.j(jVarA);
                jVarA.c()[0].getBuffer().rewind();
            } catch (IOException e) {
                throw new mp0(1, "Failed to extract EXIF data.", e);
            }
        } else {
            la0VarJ = null;
        }
        vk vkVarE = ((wk) jVarA.getImageInfo()).e();
        Rect rectA = jp1VarB.a();
        Matrix matrixE = jp1VarB.e();
        int iD = jp1VarB.d();
        if (lq0.g.b(jVarA)) {
            rn1.h(la0VarJ, "The image must have JPEG exif.");
            rn1.j(e(la0VarJ, jVarA), "Exif size does not match image size.");
            Matrix matrixB = b(jp1VarB.d(), new Size(la0VarJ.u(), la0VarJ.p()), la0VarJ.s());
            Rect rectC = c(jp1VarB.a(), matrixB);
            matrixD = d(jp1VarB.e(), matrixB);
            iS = la0VarJ.s();
            rectA = rectC;
        } else {
            matrixD = matrixE;
            iS = iD;
        }
        return ij1.k(jVarA, la0VarJ, rectA, iS, matrixD, vkVarE);
    }
}
