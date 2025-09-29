package io.reactivex.internal.operators.flowable;

import defpackage.a;
import defpackage.ar1;
import defpackage.i82;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class FlowableScalarXMap {

    public static final class ScalarXMapFlowable<T, R> extends Flowable<R> {
        final Function<? super T, ? extends ar1> mapper;
        final T value;

        public ScalarXMapFlowable(T t, Function<? super T, ? extends ar1> function) {
            this.value = t;
            this.mapper = function;
        }

        @Override // io.reactivex.Flowable
        public void subscribeActual(i82 i82Var) {
            try {
                ar1 ar1Var = (ar1) ObjectHelper.requireNonNull(this.mapper.apply(this.value), "The mapper returned a null Publisher");
                if (!(ar1Var instanceof Callable)) {
                    ar1Var.subscribe(i82Var);
                    return;
                }
                try {
                    Object objCall = ((Callable) ar1Var).call();
                    if (objCall == null) {
                        EmptySubscription.complete(i82Var);
                    } else {
                        i82Var.onSubscribe(new ScalarSubscription(i82Var, objCall));
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    EmptySubscription.error(th, i82Var);
                }
            } catch (Throwable th2) {
                EmptySubscription.error(th2, i82Var);
            }
        }
    }

    private FlowableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> Flowable<U> scalarXMap(T t, Function<? super T, ? extends ar1> function) {
        return RxJavaPlugins.onAssembly(new ScalarXMapFlowable(t, function));
    }

    public static <T, R> boolean tryScalarXMapSubscribe(ar1 ar1Var, i82 i82Var, Function<? super T, ? extends ar1> function) {
        if (!(ar1Var instanceof Callable)) {
            return false;
        }
        try {
            a aVar = (Object) ((Callable) ar1Var).call();
            if (aVar == null) {
                EmptySubscription.complete(i82Var);
                return true;
            }
            try {
                ar1 ar1Var2 = (ar1) ObjectHelper.requireNonNull(function.apply(aVar), "The mapper returned a null Publisher");
                if (ar1Var2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) ar1Var2).call();
                        if (objCall == null) {
                            EmptySubscription.complete(i82Var);
                            return true;
                        }
                        i82Var.onSubscribe(new ScalarSubscription(i82Var, objCall));
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        EmptySubscription.error(th, i82Var);
                        return true;
                    }
                } else {
                    ar1Var2.subscribe(i82Var);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                EmptySubscription.error(th2, i82Var);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.throwIfFatal(th3);
            EmptySubscription.error(th3, i82Var);
            return true;
        }
    }
}
