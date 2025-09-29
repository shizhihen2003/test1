package defpackage;

/* loaded from: classes.dex */
public final class wz2 extends vz2 {
    public int m;
    public int n;
    public int p;
    public int q;
    public int r;

    public wz2(boolean z, boolean z2) {
        super(z, z2);
        this.m = 0;
        this.n = 0;
        this.p = 0;
    }

    @Override // defpackage.vz2
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final vz2 clone() {
        wz2 wz2Var = new wz2(this.i, this.j);
        wz2Var.c(this);
        wz2Var.m = this.m;
        wz2Var.n = this.n;
        wz2Var.p = this.p;
        wz2Var.q = this.q;
        wz2Var.r = this.r;
        return wz2Var;
    }

    public final String toString() {
        return "AmapCellCdma{sid=" + this.m + ", nid=" + this.n + ", bid=" + this.p + ", latitude=" + this.q + ", longitude=" + this.r + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.i + ", newApi=" + this.j + '}';
    }
}
