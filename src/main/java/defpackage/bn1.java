package defpackage;

import androidx.core.util.Pools$SimplePool;

/* loaded from: classes.dex */
public class bn1 extends Pools$SimplePool {
    public final Object c;

    public bn1(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, defpackage.ym1
    public Object acquire() {
        Object objAcquire;
        synchronized (this.c) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }

    @Override // androidx.core.util.Pools$SimplePool, defpackage.ym1
    public boolean release(Object obj) {
        boolean zRelease;
        synchronized (this.c) {
            zRelease = super.release(obj);
        }
        return zRelease;
    }
}
