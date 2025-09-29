package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import defpackage.j82;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class FlowableAmb<T> extends Flowable<T> {
    final ar1[] sources;
    final Iterable<? extends ar1> sourcesIterable;

    public static final class AmbCoordinator<T> implements j82 {
        final i82 downstream;
        final AmbInnerSubscriber<T>[] subscribers;
        final AtomicInteger winner = new AtomicInteger();

        public AmbCoordinator(i82 i82Var, int i) {
            this.downstream = i82Var;
            this.subscribers = new AmbInnerSubscriber[i];
        }

        @Override // defpackage.j82
        public void cancel() {
            if (this.winner.get() != -1) {
                this.winner.lazySet(-1);
                for (AmbInnerSubscriber<T> ambInnerSubscriber : this.subscribers) {
                    ambInnerSubscriber.cancel();
                }
            }
        }

        @Override // defpackage.j82
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                int i = this.winner.get();
                if (i > 0) {
                    this.subscribers[i - 1].request(j);
                    return;
                }
                if (i == 0) {
                    for (AmbInnerSubscriber<T> ambInnerSubscriber : this.subscribers) {
                        ambInnerSubscriber.request(j);
                    }
                }
            }
        }

        public void subscribe(ar1[] ar1VarArr) {
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.subscribers;
            int length = ambInnerSubscriberArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                ambInnerSubscriberArr[i] = new AmbInnerSubscriber<>(this, i2, this.downstream);
                i = i2;
            }
            this.winner.lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i3 = 0; i3 < length && this.winner.get() == 0; i3++) {
                ar1VarArr[i3].subscribe(ambInnerSubscriberArr[i3]);
            }
        }

        public boolean win(int i) {
            int i2 = 0;
            if (this.winner.get() != 0 || !this.winner.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.subscribers;
            int length = ambInnerSubscriberArr.length;
            while (i2 < length) {
                int i3 = i2 + 1;
                if (i3 != i) {
                    ambInnerSubscriberArr[i2].cancel();
                }
                i2 = i3;
            }
            return true;
        }
    }

    public static final class AmbInnerSubscriber<T> extends AtomicReference<j82> implements FlowableSubscriber<T>, j82 {
        private static final long serialVersionUID = -1185974347409665484L;
        final i82 downstream;
        final int index;
        final AtomicLong missedRequested = new AtomicLong();
        final AmbCoordinator<T> parent;
        boolean won;

        public AmbInnerSubscriber(AmbCoordinator<T> ambCoordinator, int i, i82 i82Var) {
            this.parent = ambCoordinator;
            this.index = i;
            this.downstream = i82Var;
        }

        @Override // defpackage.j82
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onComplete() {
            if (this.won) {
                this.downstream.onComplete();
            } else if (!this.parent.win(this.index)) {
                get().cancel();
            } else {
                this.won = true;
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onError(Throwable th) {
            if (this.won) {
                this.downstream.onError(th);
            } else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onError(th);
            } else {
                get().cancel();
                RxJavaPlugins.onError(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onNext(T t) {
            if (this.won) {
                this.downstream.onNext(t);
            } else if (!this.parent.win(this.index)) {
                get().cancel();
            } else {
                this.won = true;
                this.downstream.onNext(t);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.i82
        public void onSubscribe(j82 j82Var) {
            SubscriptionHelper.deferredSetOnce(this, this.missedRequested, j82Var);
        }

        @Override // defpackage.j82
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.missedRequested, j);
        }
    }

    public FlowableAmb(ar1[] ar1VarArr, Iterable<? extends ar1> iterable) {
        this.sources = ar1VarArr;
        this.sourcesIterable = iterable;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        int length;
        ar1[] ar1VarArr = this.sources;
        if (ar1VarArr == null) {
            ar1VarArr = new ar1[8];
            try {
                length = 0;
                for (ar1 ar1Var : this.sourcesIterable) {
                    if (ar1Var == null) {
                        EmptySubscription.error(new NullPointerException("One of the sources is null"), i82Var);
                        return;
                    }
                    if (length == ar1VarArr.length) {
                        ar1[] ar1VarArr2 = new ar1[(length >> 2) + length];
                        System.arraycopy(ar1VarArr, 0, ar1VarArr2, 0, length);
                        ar1VarArr = ar1VarArr2;
                    }
                    int i = length + 1;
                    ar1VarArr[length] = ar1Var;
                    length = i;
                }
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                EmptySubscription.error(th, i82Var);
                return;
            }
        } else {
            length = ar1VarArr.length;
        }
        if (length == 0) {
            EmptySubscription.complete(i82Var);
        } else if (length == 1) {
            ar1VarArr[0].subscribe(i82Var);
        } else {
            new AmbCoordinator(i82Var, length).subscribe(ar1VarArr);
        }
    }
}
