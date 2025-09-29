package defpackage;

import android.graphics.Matrix;

/* loaded from: classes.dex */
public final class cb extends or0 {
    public final hb2 a;
    public final long b;
    public final int c;
    public final Matrix d;

    public cb(hb2 hb2Var, long j, int i, Matrix matrix) {
        if (hb2Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.a = hb2Var;
        this.b = j;
        this.c = i;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.d = matrix;
    }

    @Override // defpackage.or0, defpackage.bq0
    public hb2 b() {
        return this.a;
    }

    @Override // defpackage.or0, defpackage.bq0
    public int c() {
        return this.c;
    }

    @Override // defpackage.or0, defpackage.bq0
    public Matrix d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof or0)) {
            return false;
        }
        or0 or0Var = (or0) obj;
        return this.a.equals(or0Var.b()) && this.b == or0Var.getTimestamp() && this.c == or0Var.c() && this.d.equals(or0Var.d());
    }

    @Override // defpackage.or0, defpackage.bq0
    public long getTimestamp() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return ((((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.a + ", timestamp=" + this.b + ", rotationDegrees=" + this.c + ", sensorToBufferTransformMatrix=" + this.d + "}";
    }
}
