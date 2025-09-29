package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableMap;

/* loaded from: classes2.dex */
public final class FlowableMapPublisher<T, U> extends Flowable<U> {
    final Function<? super T, ? extends U> mapper;
    final ar1 source;

    public FlowableMapPublisher(ar1 ar1Var, Function<? super T, ? extends U> function) {
        this.source = ar1Var;
        this.mapper = function;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        this.source.subscribe(new FlowableMap.MapSubscriber(i82Var, this.mapper));
    }
}
