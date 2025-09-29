package io.reactivex.subscribers;

import com.facebook.common.time.Clock;
import defpackage.j82;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;

/* loaded from: classes2.dex */
public abstract class DefaultSubscriber<T> implements FlowableSubscriber<T> {
    j82 upstream;

    public final void cancel() {
        j82 j82Var = this.upstream;
        this.upstream = SubscriptionHelper.CANCELLED;
        j82Var.cancel();
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.i82
    public abstract /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, defpackage.i82
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // io.reactivex.FlowableSubscriber, defpackage.i82
    public abstract /* synthetic */ void onNext(Object obj);

    public void onStart() {
        request(Clock.MAX_TIME);
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.i82
    public final void onSubscribe(j82 j82Var) {
        if (EndConsumerHelper.validate(this.upstream, j82Var, getClass())) {
            this.upstream = j82Var;
            onStart();
        }
    }

    public final void request(long j) {
        j82 j82Var = this.upstream;
        if (j82Var != null) {
            j82Var.request(j);
        }
    }
}
