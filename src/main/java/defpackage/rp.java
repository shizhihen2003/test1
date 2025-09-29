package defpackage;

import defpackage.ov;
import defpackage.rp;

/* loaded from: classes.dex */
public class rp implements bv1 {
    public final ov A;

    public static final class a implements cb0 {
        public final nc1 a = nc1.P();

        public static a e(final ov ovVar) {
            final a aVar = new a();
            ovVar.e("camera2.captureRequest.option.", new ov.b() { // from class: qp
                @Override // ov.b
                public final boolean a(ov.a aVar2) {
                    return rp.a.f(this.a, ovVar, aVar2);
                }
            });
            return aVar;
        }

        public static /* synthetic */ boolean f(a aVar, ov ovVar, ov.a aVar2) {
            aVar.b().C(aVar2, ovVar.h(aVar2), ovVar.f(aVar2));
            return true;
        }

        @Override // defpackage.cb0
        public mc1 b() {
            return this.a;
        }

        public rp d() {
            return new rp(si1.N(this.a));
        }
    }

    public rp(ov ovVar) {
        this.A = ovVar;
    }

    @Override // defpackage.bv1
    public ov n() {
        return this.A;
    }
}
