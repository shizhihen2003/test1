package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import defpackage.r10;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public abstract class w10 {

    public class a implements ni0 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ nh.a b;
        public final /* synthetic */ ScheduledFuture c;

        public a(boolean z, nh.a aVar, ScheduledFuture scheduledFuture) {
            this.a = z;
            this.b = aVar;
            this.c = scheduledFuture;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            ArrayList arrayList = new ArrayList(list);
            if (this.a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.b.c(arrayList);
            this.c.cancel(true);
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            this.b.c(Collections.unmodifiableList(Collections.emptyList()));
            this.c.cancel(true);
        }
    }

    public static void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((r10) it.next()).d();
        }
    }

    public static void f(List list) throws r10.a {
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        do {
            try {
                ((r10) list.get(i)).j();
                i++;
            } catch (r10.a e) {
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    ((r10) list.get(i2)).d();
                }
                throw e;
            }
        } while (i < list.size());
    }

    public static /* synthetic */ void g(ListenableFuture listenableFuture, nh.a aVar, long j) {
        if (listenableFuture.isDone()) {
            return;
        }
        aVar.f(new TimeoutException("Cannot complete surfaceList within " + j));
        listenableFuture.cancel(true);
    }

    public static /* synthetic */ void h(Executor executor, final ListenableFuture listenableFuture, final nh.a aVar, final long j) {
        executor.execute(new Runnable() { // from class: v10
            @Override // java.lang.Runnable
            public final void run() {
                w10.g(listenableFuture, aVar, j);
            }
        });
    }

    public static /* synthetic */ Object j(List list, ScheduledExecutorService scheduledExecutorService, final Executor executor, final long j, boolean z, final nh.a aVar) {
        final ListenableFuture listenableFutureN = ri0.n(list);
        ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: t10
            @Override // java.lang.Runnable
            public final void run() {
                w10.h(executor, listenableFutureN, aVar, j);
            }
        }, j, TimeUnit.MILLISECONDS);
        aVar.a(new Runnable() { // from class: u10
            @Override // java.lang.Runnable
            public final void run() {
                listenableFutureN.cancel(true);
            }
        }, executor);
        ri0.b(listenableFutureN, new a(z, aVar, scheduledFutureSchedule), executor);
        return "surfaceList";
    }

    public static ListenableFuture k(Collection collection, final boolean z, final long j, final Executor executor, final ScheduledExecutorService scheduledExecutorService) {
        final ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(ri0.j(((r10) it.next()).h()));
        }
        return nh.a(new nh.c() { // from class: s10
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return w10.j(arrayList, scheduledExecutorService, executor, j, z, aVar);
            }
        });
    }
}
