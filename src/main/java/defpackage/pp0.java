package defpackage;

import defpackage.ep;
import defpackage.hk;

/* loaded from: classes.dex */
public final class pp0 extends mj {
    public static final pp0 c = new pp0(new rp0());
    public final rp0 b;

    public pp0(rp0 rp0Var) {
        this.b = rp0Var;
    }

    @Override // defpackage.mj, ep.b
    public void a(nj2 nj2Var, ep.a aVar) {
        super.a(nj2Var, aVar);
        if (!(nj2Var instanceof kp0)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        kp0 kp0Var = (kp0) nj2Var;
        hk.a aVar2 = new hk.a();
        if (kp0Var.U()) {
            this.b.a(kp0Var.M(), aVar2);
        }
        aVar.e(aVar2.a());
    }
}
