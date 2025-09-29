package io.reactivex.internal.operators.flowable;

import defpackage.i82;
import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.EmptySubscription;

/* loaded from: classes2.dex */
public final class FlowableNever extends Flowable<Object> {
    public static final Flowable<Object> INSTANCE = new FlowableNever();

    private FlowableNever() {
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        i82Var.onSubscribe(EmptySubscription.INSTANCE);
    }
}
