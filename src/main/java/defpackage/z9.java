package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public abstract class z9 extends ai1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(z9.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = y9.a;

    @Override // defpackage.ai1
    public z9 a() {
        return this;
    }

    @Override // defpackage.ai1
    public final Object c(Object obj) {
        Object objE = this._consensus;
        if (objE == y9.a) {
            objE = e(g(obj));
        }
        d(obj, objE);
        return objE;
    }

    public abstract void d(Object obj, Object obj2);

    public final Object e(Object obj) {
        Object obj2 = this._consensus;
        Object obj3 = y9.a;
        return obj2 != obj3 ? obj2 : a0.a(a, this, obj3, obj) ? obj : this._consensus;
    }

    public long f() {
        return 0L;
    }

    public abstract Object g(Object obj);
}
