package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import defpackage.j82;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class FlowableSubscribeOn<T> extends AbstractFlowableWithUpstream<T, T> {
    final boolean nonScheduledRequests;
    final Scheduler scheduler;

    public static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements FlowableSubscriber<T>, j82, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final i82 downstream;
        final boolean nonScheduledRequests;
        ar1 source;
        final Scheduler.Worker worker;
        final AtomicReference<j82> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        public static final class Request implements Runnable {
            final long n;
            final j82 upstream;

            public Request(j82 j82Var, long j) {
                this.upstream = j82Var;
                this.n = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.upstream.request(this.n);
            }
        }

        public SubscribeOnSubscriber(i82 i82Var, Scheduler.Worker worker, ar1 ar1Var, boolean z) {
            this.downstream = i82Var;
            this.worker = worker;
            this.source = ar1Var;
            this.nonScheduledRequests = !z;
        }

        @Override // defpackage.j82
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onSubscribe(j82 j82Var) {
            if (SubscriptionHelper.setOnce(this.upstream, j82Var)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, j82Var);
                }
            }
        }

        @Override // defpackage.j82
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                j82 j82Var = this.upstream.get();
                if (j82Var != null) {
                    requestUpstream(j, j82Var);
                    return;
                }
                BackpressureHelper.add(this.requested, j);
                j82 j82Var2 = this.upstream.get();
                if (j82Var2 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, j82Var2);
                    }
                }
            }
        }

        public void requestUpstream(long j, j82 j82Var) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                j82Var.request(j);
            } else {
                this.worker.schedule(new Request(j82Var, j));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            ar1 ar1Var = this.source;
            this.source = null;
            ar1Var.subscribe(this);
        }
    }

    public FlowableSubscribeOn(Flowable<T> flowable, Scheduler scheduler, boolean z) {
        super(flowable);
        this.scheduler = scheduler;
        this.nonScheduledRequests = z;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        Scheduler.Worker workerCreateWorker = this.scheduler.createWorker();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(i82Var, workerCreateWorker, this.source, this.nonScheduledRequests);
        i82Var.onSubscribe(subscribeOnSubscriber);
        workerCreateWorker.schedule(subscribeOnSubscriber);
    }
}
