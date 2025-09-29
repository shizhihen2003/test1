package defpackage;

import defpackage.my1;
import defpackage.q31;

/* loaded from: classes2.dex */
public class l12 extends j12 {
    public final Object d;
    public final mo e;

    public l12(Object obj, mo moVar) {
        this.d = obj;
        this.e = moVar;
    }

    @Override // defpackage.j12
    public void A(ts tsVar) {
        mo moVar = this.e;
        my1.a aVar = my1.a;
        moVar.resumeWith(my1.a(oy1.a(tsVar.G())));
    }

    @Override // defpackage.j12
    public ha2 B(q31.b bVar) {
        if (this.e.c(pi2.a, null) == null) {
            return null;
        }
        return oo.a;
    }

    @Override // defpackage.q31
    public String toString() {
        return yz.a(this) + '@' + yz.b(this) + '(' + z() + ')';
    }

    @Override // defpackage.j12
    public void y() {
        this.e.t(oo.a);
    }

    @Override // defpackage.j12
    public Object z() {
        return this.d;
    }
}
