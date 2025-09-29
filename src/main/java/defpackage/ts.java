package defpackage;

import defpackage.q31;

/* loaded from: classes2.dex */
public final class ts extends j12 implements gv1 {
    public final Throwable d;

    public ts(Throwable th) {
        this.d = th;
    }

    @Override // defpackage.j12
    public void A(ts tsVar) {
    }

    @Override // defpackage.j12
    public ha2 B(q31.b bVar) {
        return oo.a;
    }

    @Override // defpackage.gv1
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public ts b() {
        return this;
    }

    @Override // defpackage.j12
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public ts z() {
        return this;
    }

    public final Throwable F() {
        Throwable th = this.d;
        return th == null ? new ws("Channel was closed") : th;
    }

    public final Throwable G() {
        Throwable th = this.d;
        return th == null ? new xs("Channel was closed") : th;
    }

    @Override // defpackage.gv1
    public void e(Object obj) {
    }

    @Override // defpackage.gv1
    public ha2 f(Object obj, q31.b bVar) {
        return oo.a;
    }

    @Override // defpackage.q31
    public String toString() {
        return "Closed@" + yz.b(this) + '[' + this.d + ']';
    }

    @Override // defpackage.j12
    public void y() {
    }
}
