package defpackage;

/* loaded from: classes.dex */
public final class yz2 extends vz2 {
    public int m;
    public int n;
    public int p;
    public int q;
    public int r;

    public yz2(boolean z) {
        super(z, true);
        this.m = 0;
        this.n = 0;
        this.p = Integer.MAX_VALUE;
        this.q = Integer.MAX_VALUE;
        this.r = Integer.MAX_VALUE;
    }

    @Override // defpackage.vz2
    /* renamed from: b */
    public final vz2 clone() {
        yz2 yz2Var = new yz2(this.i);
        yz2Var.c(this);
        yz2Var.m = this.m;
        yz2Var.n = this.n;
        yz2Var.p = this.p;
        yz2Var.q = this.q;
        yz2Var.r = this.r;
        return yz2Var;
    }

    public final String toString() {
        return "AmapCellLte{tac=" + this.m + ", ci=" + this.n + ", pci=" + this.p + ", earfcn=" + this.q + ", timingAdvance=" + this.r + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.i + ", newApi=" + this.j + '}';
    }
}
