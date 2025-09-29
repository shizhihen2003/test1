package io.reactivex.internal.subscribers;

import com.facebook.common.time.Clock;
import defpackage.j82;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public abstract class BlockingBaseSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T> {
    volatile boolean cancelled;
    Throwable error;
    j82 upstream;
    T value;

    public BlockingBaseSubscriber() {
        super(1);
    }

    public final T blockingGet() throws InterruptedException {
        if (getCount() != 0) {
            try {
                BlockingHelper.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                j82 j82Var = this.upstream;
                this.upstream = SubscriptionHelper.CANCELLED;
                if (j82Var != null) {
                    j82Var.cancel();
                }
                throw ExceptionHelper.wrapOrThrow(e);
            }
        }
        Throwable th = this.error;
        if (th == null) {
            return this.value;
        }
        throw ExceptionHelper.wrapOrThrow(th);
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.i82
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.i82
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // io.reactivex.FlowableSubscriber, defpackage.i82
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // io.reactivex.FlowableSubscriber, defpackage.i82
    public final void onSubscribe(j82 j82Var) {
        if (SubscriptionHelper.validate(this.upstream, j82Var)) {
            this.upstream = j82Var;
            if (this.cancelled) {
                return;
            }
            j82Var.request(Clock.MAX_TIME);
            if (this.cancelled) {
                this.upstream = SubscriptionHelper.CANCELLED;
                j82Var.cancel();
            }
        }
    }
}
