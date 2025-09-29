package defpackage;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public abstract class p50 {
    public final Executor a = bd0.a(10, "EventPool");
    public final HashMap b = new HashMap();

    public class a implements Runnable {
        public final /* synthetic */ xm0 a;

        public a(xm0 xm0Var) {
            this.a = xm0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            p50.this.b(this.a);
        }
    }

    public void a(xm0 xm0Var) {
        if (fd0.a) {
            fd0.h(this, "asyncPublishInNewThread %s", xm0Var.a());
        }
        if (xm0Var == null) {
            throw new IllegalArgumentException("event must not be null!");
        }
        this.a.execute(new a(xm0Var));
    }

    public boolean b(xm0 xm0Var) {
        if (fd0.a) {
            fd0.h(this, "publish %s", xm0Var.a());
        }
        if (xm0Var == null) {
            throw new IllegalArgumentException("event must not be null!");
        }
        String strA = xm0Var.a();
        LinkedList linkedList = (LinkedList) this.b.get(strA);
        if (linkedList == null) {
            synchronized (strA.intern()) {
                try {
                    linkedList = (LinkedList) this.b.get(strA);
                    if (linkedList == null) {
                        if (fd0.a) {
                            fd0.a(this, "No listener for this event %s", strA);
                        }
                        return false;
                    }
                } finally {
                }
            }
        }
        c(linkedList, xm0Var);
        return true;
    }

    public final void c(LinkedList linkedList, xm0 xm0Var) {
        for (Object obj : linkedList.toArray()) {
            if (obj != null) {
                df2.a(obj);
                throw null;
            }
        }
        Runnable runnable = xm0Var.a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
