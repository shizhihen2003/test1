package defpackage;

import defpackage.my1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class u62 extends e0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(u62.class, Object.class, "_state");
    volatile /* synthetic */ Object _state = null;

    @Override // defpackage.e0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(s62 s62Var) {
        if (this._state != null) {
            return false;
        }
        this._state = t62.a;
        return true;
    }

    public final Object d(fx fxVar) {
        no noVar = new no(tt0.b(fxVar), 1);
        noVar.z();
        if (!a0.a(a, this, t62.a, noVar)) {
            my1.a aVar = my1.a;
            noVar.resumeWith(my1.a(pi2.a));
        }
        Object objW = noVar.w();
        if (objW == ut0.c()) {
            xz.c(fxVar);
        }
        return objW == ut0.c() ? objW : pi2.a;
    }

    @Override // defpackage.e0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public fx[] b(s62 s62Var) {
        this._state = null;
        return d0.a;
    }

    public final void f() {
        while (true) {
            Object obj = this._state;
            if (obj == null || obj == t62.b) {
                return;
            }
            if (obj == t62.a) {
                if (a0.a(a, this, obj, t62.b)) {
                    return;
                }
            } else if (a0.a(a, this, obj, t62.a)) {
                my1.a aVar = my1.a;
                ((no) obj).resumeWith(my1.a(pi2.a));
                return;
            }
        }
    }

    public final boolean g() {
        Object andSet = a.getAndSet(this, t62.a);
        rt0.c(andSet);
        return andSet == t62.b;
    }
}
