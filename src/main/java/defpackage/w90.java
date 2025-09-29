package defpackage;

import defpackage.v90;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public abstract class w90 extends u90 {
    public abstract Thread B();

    public void C(long j, v90.b bVar) {
        k00.f.O(j, bVar);
    }

    public final void D() {
        Thread threadB = B();
        if (Thread.currentThread() != threadB) {
            g0.a();
            LockSupport.unpark(threadB);
        }
    }
}
