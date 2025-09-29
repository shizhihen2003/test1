package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class hc2 {
    public final ArrayList a;
    public List b;
    public final ArrayList c;
    public final ScheduledExecutorService d;

    public hc2() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = Executors.newScheduledThreadPool(6);
    }

    public final List a() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            this.c.add(((Future) it.next()).get());
        }
        this.d.shutdown();
        return this.c;
    }

    public final List b() throws InterruptedException {
        List listInvokeAll = this.d.invokeAll(this.a);
        rt0.e(listInvokeAll, n72.a("xAiF0e1S9eHBTt2QqB4=\n", "rWbzvoY3tI0=\n"));
        this.b = listInvokeAll;
        return listInvokeAll;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hc2(List list) {
        this();
        rt0.f(list, n72.a("DTHOPUI=\n", "eVC9VjFn0yk=\n"));
        this.a.addAll(list);
    }
}
