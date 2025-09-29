package defpackage;

/* loaded from: classes.dex */
public final class zz2 extends vz2 {
    public int m;
    public int n;
    public int p;
    public int q;

    public zz2(boolean z, boolean z2) {
        super(z, z2);
        this.m = 0;
        this.n = 0;
        this.p = Integer.MAX_VALUE;
        this.q = Integer.MAX_VALUE;
    }

    @Override // defpackage.vz2
    /* renamed from: b */
    public final vz2 clone() {
        zz2 zz2Var = new zz2(this.i, this.j);
        zz2Var.c(this);
        zz2Var.m = this.m;
        zz2Var.n = this.n;
        zz2Var.p = this.p;
        zz2Var.q = this.q;
        return zz2Var;
    }

    public final String toString() {
        return "AmapCellWcdma{lac=" + this.m + ", cid=" + this.n + ", psc=" + this.p + ", uarfcn=" + this.q + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.i + ", newApi=" + this.j + '}';
    }
}
