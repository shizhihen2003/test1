package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.i;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class mb extends qb2 {
    public final Executor a;
    public final i.l b;
    public final i.m c;
    public final i.n d;
    public final Rect e;
    public final Matrix f;
    public final int g;
    public final int h;
    public final int i;
    public final List j;

    public mb(Executor executor, i.l lVar, i.m mVar, i.n nVar, Rect rect, Matrix matrix, int i, int i2, int i3, List list) {
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.a = executor;
        this.b = lVar;
        this.c = mVar;
        this.d = nVar;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.e = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f = matrix;
        this.g = i;
        this.h = i2;
        this.i = i3;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.j = list;
    }

    @Override // defpackage.qb2
    public Executor d() {
        return this.a;
    }

    @Override // defpackage.qb2
    public int e() {
        return this.i;
    }

    public boolean equals(Object obj) {
        i.l lVar;
        i.m mVar;
        i.n nVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qb2)) {
            return false;
        }
        qb2 qb2Var = (qb2) obj;
        return this.a.equals(qb2Var.d()) && ((lVar = this.b) != null ? lVar.equals(qb2Var.g()) : qb2Var.g() == null) && ((mVar = this.c) != null ? mVar.equals(qb2Var.i()) : qb2Var.i() == null) && ((nVar = this.d) != null ? nVar.equals(qb2Var.j()) : qb2Var.j() == null) && this.e.equals(qb2Var.f()) && this.f.equals(qb2Var.l()) && this.g == qb2Var.k() && this.h == qb2Var.h() && this.i == qb2Var.e() && this.j.equals(qb2Var.m());
    }

    @Override // defpackage.qb2
    public Rect f() {
        return this.e;
    }

    @Override // defpackage.qb2
    public i.l g() {
        return this.b;
    }

    @Override // defpackage.qb2
    public int h() {
        return this.h;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        i.l lVar = this.b;
        int iHashCode2 = (iHashCode ^ (lVar == null ? 0 : lVar.hashCode())) * 1000003;
        i.m mVar = this.c;
        int iHashCode3 = (iHashCode2 ^ (mVar == null ? 0 : mVar.hashCode())) * 1000003;
        i.n nVar = this.d;
        return ((((((((((((iHashCode3 ^ (nVar != null ? nVar.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g) * 1000003) ^ this.h) * 1000003) ^ this.i) * 1000003) ^ this.j.hashCode();
    }

    @Override // defpackage.qb2
    public i.m i() {
        return this.c;
    }

    @Override // defpackage.qb2
    public i.n j() {
        return this.d;
    }

    @Override // defpackage.qb2
    public int k() {
        return this.g;
    }

    @Override // defpackage.qb2
    public Matrix l() {
        return this.f;
    }

    @Override // defpackage.qb2
    public List m() {
        return this.j;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.a + ", inMemoryCallback=" + this.b + ", onDiskCallback=" + this.c + ", outputFileOptions=" + this.d + ", cropRect=" + this.e + ", sensorToBufferTransform=" + this.f + ", rotationDegrees=" + this.g + ", jpegQuality=" + this.h + ", captureMode=" + this.i + ", sessionConfigCameraCaptureCallbacks=" + this.j + "}";
    }
}
