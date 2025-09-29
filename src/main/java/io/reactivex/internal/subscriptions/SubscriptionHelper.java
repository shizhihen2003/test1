package io.reactivex.internal.subscriptions;

import defpackage.j82;
import defpackage.jo1;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public enum SubscriptionHelper implements j82 {
    CANCELLED;

    public static void deferredRequest(AtomicReference<j82> atomicReference, AtomicLong atomicLong, long j) {
        j82 j82Var = atomicReference.get();
        if (j82Var != null) {
            j82Var.request(j);
            return;
        }
        if (validate(j)) {
            BackpressureHelper.add(atomicLong, j);
            j82 j82Var2 = atomicReference.get();
            if (j82Var2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    j82Var2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<j82> atomicReference, AtomicLong atomicLong, j82 j82Var) {
        if (!setOnce(atomicReference, j82Var)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        j82Var.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<j82> atomicReference, j82 j82Var) {
        j82 j82Var2;
        do {
            j82Var2 = atomicReference.get();
            if (j82Var2 == CANCELLED) {
                if (j82Var == null) {
                    return false;
                }
                j82Var.cancel();
                return false;
            }
        } while (!jo1.a(atomicReference, j82Var2, j82Var));
        return true;
    }

    public static void reportMoreProduced(long j) {
        RxJavaPlugins.onError(new ProtocolViolationException("More produced than requested: " + j));
    }

    public static void reportSubscriptionSet() {
        RxJavaPlugins.onError(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<j82> atomicReference, j82 j82Var) {
        j82 j82Var2;
        do {
            j82Var2 = atomicReference.get();
            if (j82Var2 == CANCELLED) {
                if (j82Var == null) {
                    return false;
                }
                j82Var.cancel();
                return false;
            }
        } while (!jo1.a(atomicReference, j82Var2, j82Var));
        if (j82Var2 == null) {
            return true;
        }
        j82Var2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<j82> atomicReference, j82 j82Var) {
        ObjectHelper.requireNonNull(j82Var, "s is null");
        if (jo1.a(atomicReference, null, j82Var)) {
            return true;
        }
        j82Var.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(j82 j82Var, j82 j82Var2) {
        if (j82Var2 == null) {
            RxJavaPlugins.onError(new NullPointerException("next is null"));
            return false;
        }
        if (j82Var == null) {
            return true;
        }
        j82Var2.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // defpackage.j82
    public void cancel() {
    }

    @Override // defpackage.j82
    public void request(long j) {
    }

    public static boolean cancel(AtomicReference<j82> atomicReference) {
        j82 andSet;
        j82 j82Var = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (j82Var == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        RxJavaPlugins.onError(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static boolean setOnce(AtomicReference<j82> atomicReference, j82 j82Var, long j) {
        if (!setOnce(atomicReference, j82Var)) {
            return false;
        }
        j82Var.request(j);
        return true;
    }
}
