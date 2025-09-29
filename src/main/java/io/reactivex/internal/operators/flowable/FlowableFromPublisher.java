package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import io.reactivex.Flowable;

/* loaded from: classes2.dex */
public final class FlowableFromPublisher<T> extends Flowable<T> {
    final ar1 publisher;

    public FlowableFromPublisher(ar1 ar1Var) {
        this.publisher = ar1Var;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        this.publisher.subscribe(i82Var);
    }
}
