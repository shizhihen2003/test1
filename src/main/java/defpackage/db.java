package defpackage;

/* loaded from: classes.dex */
public final class db extends pr0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public db(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.pr0, defpackage.er2
    public float a() {
        return this.b;
    }

    @Override // defpackage.pr0, defpackage.er2
    public float b() {
        return this.c;
    }

    @Override // defpackage.pr0, defpackage.er2
    public float c() {
        return this.a;
    }

    @Override // defpackage.pr0, defpackage.er2
    public float d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pr0)) {
            return false;
        }
        pr0 pr0Var = (pr0) obj;
        return Float.floatToIntBits(this.a) == Float.floatToIntBits(pr0Var.c()) && Float.floatToIntBits(this.b) == Float.floatToIntBits(pr0Var.a()) && Float.floatToIntBits(this.c) == Float.floatToIntBits(pr0Var.b()) && Float.floatToIntBits(this.d) == Float.floatToIntBits(pr0Var.d());
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c)) * 1000003) ^ Float.floatToIntBits(this.d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.a + ", maxZoomRatio=" + this.b + ", minZoomRatio=" + this.c + ", linearZoom=" + this.d + "}";
    }
}
