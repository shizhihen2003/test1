package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;

/* loaded from: classes2.dex */
public final class FlowableConcatMapPublisher<T, R> extends Flowable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends ar1> mapper;
    final int prefetch;
    final ar1 source;

    public FlowableConcatMapPublisher(ar1 ar1Var, Function<? super T, ? extends ar1> function, int i, ErrorMode errorMode) {
        this.source = ar1Var;
        this.mapper = function;
        this.prefetch = i;
        this.errorMode = errorMode;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe(this.source, i82Var, this.mapper)) {
            return;
        }
        this.source.subscribe(FlowableConcatMap.subscribe(i82Var, this.mapper, this.prefetch, this.errorMode));
    }
}
