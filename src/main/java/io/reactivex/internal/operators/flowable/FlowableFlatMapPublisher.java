package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;

/* loaded from: classes2.dex */
public final class FlowableFlatMapPublisher<T, U> extends Flowable<U> {
    final int bufferSize;
    final boolean delayErrors;
    final Function<? super T, ? extends ar1> mapper;
    final int maxConcurrency;
    final ar1 source;

    public FlowableFlatMapPublisher(ar1 ar1Var, Function<? super T, ? extends ar1> function, boolean z, int i, int i2) {
        this.source = ar1Var;
        this.mapper = function;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe(this.source, i82Var, this.mapper)) {
            return;
        }
        this.source.subscribe(FlowableFlatMap.subscribe(i82Var, this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
    }
}
