package io.reactivex.internal.operators.flowable;

import defpackage.ar1;
import defpackage.i82;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class FlowableDefer<T> extends Flowable<T> {
    final Callable<? extends ar1> supplier;

    public FlowableDefer(Callable<? extends ar1> callable) {
        this.supplier = callable;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(i82 i82Var) {
        try {
            ((ar1) ObjectHelper.requireNonNull(this.supplier.call(), "The publisher supplied is null")).subscribe(i82Var);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptySubscription.error(th, i82Var);
        }
    }
}
