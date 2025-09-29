package io.reactivex.internal.operators.flowable;

import defpackage.i82;
import defpackage.j82;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class FlowableDelay<T> extends AbstractFlowableWithUpstream<T, T> {
    final long delay;
    final boolean delayError;
    final Scheduler scheduler;
    final TimeUnit unit;

    public static final class DelaySubscriber<T> implements FlowableSubscriber<T>, j82 {
        final long delay;
        final boolean delayError;
        final i82 downstream;
        final TimeUnit unit;
        j82 upstream;
        final Scheduler.Worker w;

        public final class OnComplete implements Runnable {
            public OnComplete() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelaySubscriber.this.downstream.onComplete();
                } finally {
                    DelaySubscriber.this.w.dispose();
                }
            }
        }

        public final class OnError implements Runnable {
            private final Throwable t;

            public OnError(Throwable th) {
                this.t = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelaySubscriber.this.downstream.onError(this.t);
                } finally {
                    DelaySubscriber.this.w.dispose();
                }
            }
        }

        public final class OnNext implements Runnable {
            private final T t;

            public OnNext(T t) {
                this.t = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                DelaySubscriber.this.downstream.onNext(this.t);
            }
        }

        public DelaySubscriber(i82 i82Var, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.downstream = i82Var;
            this.delay = j;
            this.unit = timeUnit;
            this.w = worker;
            this.delayError = z;
        }

        @Override // defpackage.j82
        public void cancel() {
            this.upstream.cancel();
            this.w.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onComplete() {
            this.w.schedule(new OnComplete(), this.delay, this.unit);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onError(Throwable th) {
            this.w.schedule(new OnError(th), this.delayError ? this.delay : 0L, this.unit);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onNext(T t) {
            this.w.schedule(new OnNext(t), this.delay, this.unit);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onSubscribe(j82 j82Var) {
            if (SubscriptionHelper.validate(this.upstream, j82Var)) {
                this.upstream = j82Var;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.j82
        public void request(long j) {
            this.upstream.request(j);
        }
    }

    public FlowableDelay(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        super(flowable);
        this.delay = j;
        this.unit = timeUnit;
        this.scheduler = scheduler;
        this.delayError = z;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        this.source.subscribe((FlowableSubscriber) new DelaySubscriber(this.delayError ? i82Var : new SerializedSubscriber(i82Var), this.delay, this.unit, this.scheduler.createWorker(), this.delayError));
    }
}
