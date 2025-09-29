package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.util.ErrorMode;

/* loaded from: classes2.dex */
public final class FlowableConcatMapEagerPublisher<T, R> extends Flowable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends ar1> mapper;
    final int maxConcurrency;
    final int prefetch;
    final ar1 source;

    public FlowableConcatMapEagerPublisher(ar1 ar1Var, Function<? super T, ? extends ar1> function, int i, int i2, ErrorMode errorMode) {
        this.source = ar1Var;
        this.mapper = function;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        this.source.subscribe(new FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(i82Var, this.mapper, this.maxConcurrency, this.prefetch, this.errorMode));
    }
}
