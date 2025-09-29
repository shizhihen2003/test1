package io.reactivex.internal.operators.maybe;

import defpackage.ar1;
import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;

/* loaded from: classes2.dex */
public enum MaybeToPublisher implements Function<MaybeSource<Object>, ar1> {
    INSTANCE;

    public static <T> Function<MaybeSource<T>, ar1> instance() {
        return INSTANCE;
    }

    @Override // io.reactivex.functions.Function
    public ar1 apply(MaybeSource<Object> maybeSource) throws Exception {
        return new MaybeToFlowable(maybeSource);
    }
}
