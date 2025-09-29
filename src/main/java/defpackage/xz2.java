package defpackage;

/* loaded from: classes.dex */
public final class xz2 extends vz2 {
    public int m;
    public int n;
    public int p;
    public int q;
    public int r;
    public int s;

    public xz2(boolean z, boolean z2) {
        super(z, z2);
        this.m = 0;
        this.n = 0;
        this.p = Integer.MAX_VALUE;
        this.q = Integer.MAX_VALUE;
        this.r = Integer.MAX_VALUE;
        this.s = Integer.MAX_VALUE;
    }

    @Override // defpackage.vz2
    /* renamed from: b */
    public final vz2 clone() {
        xz2 xz2Var = new xz2(this.i, this.j);
        xz2Var.c(this);
        xz2Var.m = this.m;
        xz2Var.n = this.n;
        xz2Var.p = this.p;
        xz2Var.q = this.q;
        xz2Var.r = this.r;
        xz2Var.s = this.s;
        return xz2Var;
    }

    public final String toString() {
        return "AmapCellGsm{lac=" + this.m + ", cid=" + this.n + ", psc=" + this.p + ", arfcn=" + this.q + ", bsic=" + this.r + ", timingAdvance=" + this.s + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.i + ", newApi=" + this.j + '}';
    }
}
