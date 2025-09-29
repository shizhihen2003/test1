package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import io.reactivex.Flowable;
import io.reactivex.internal.operators.flowable.FlowableTake;

/* loaded from: classes2.dex */
public final class FlowableTakePublisher<T> extends Flowable<T> {
    final long limit;
    final ar1 source;

    public FlowableTakePublisher(ar1 ar1Var, long j) {
        this.source = ar1Var;
        this.limit = j;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        this.source.subscribe(new FlowableTake.TakeSubscriber(i82Var, this.limit));
    }
}
