package defpackage;

import defpackage.my1;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* loaded from: classes2.dex */
public abstract class ay {
    public static final List a = v12.p(t12.c(ServiceLoader.load(zx.class, zx.class.getClassLoader()).iterator()));

    public static final void a(wx wxVar, Throwable th) {
        Iterator it = a.iterator();
        while (it.hasNext()) {
            try {
                ((zx) it.next()).e(wxVar, th);
            } catch (Throwable th2) {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, cy.b(th, th2));
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            my1.a aVar = my1.a;
            ea0.a(th, new v30(wxVar));
            my1.a(pi2.a);
        } catch (Throwable th3) {
            my1.a aVar2 = my1.a;
            my1.a(oy1.a(th3));
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
