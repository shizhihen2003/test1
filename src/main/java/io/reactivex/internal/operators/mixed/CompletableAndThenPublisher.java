package io.reactivex.internal.operators.mixed;

import defpackage.ar1;
import defpackage.i82;
import defpackage.j82;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableAndThenPublisher<R> extends Flowable<R> {
    final ar1 other;
    final CompletableSource source;

    public CompletableAndThenPublisher(CompletableSource completableSource, ar1 ar1Var) {
        this.source = completableSource;
        this.other = ar1Var;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        this.source.subscribe(new AndThenPublisherSubscriber(i82Var, this.other));
    }

    public static final class AndThenPublisherSubscriber<R> extends AtomicReference<j82> implements FlowableSubscriber<R>, CompletableObserver, j82 {
        private static final long serialVersionUID = -8948264376121066672L;
        final i82 downstream;
        ar1 other;
        final AtomicLong requested = new AtomicLong();
        Disposable upstream;

        public AndThenPublisherSubscriber(i82 i82Var, ar1 ar1Var) {
            this.downstream = i82Var;
            this.other = ar1Var;
        }

        @Override // defpackage.j82
        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onComplete() {
            ar1 ar1Var = this.other;
            if (ar1Var == null) {
                this.downstream.onComplete();
            } else {
                this.other = null;
                ar1Var.subscribe(this);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.j82
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.requested, j);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onSubscribe(j82 j82Var) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, j82Var);
        }
    }
}
