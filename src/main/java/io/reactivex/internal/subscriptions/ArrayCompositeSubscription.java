package io.reactivex.internal.subscriptions;

import defpackage.j82;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes2.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<j82> implements Disposable {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeSubscription(int i) {
        super(i);
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        j82 andSet;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                j82 j82Var = get(i);
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (j82Var != subscriptionHelper && (andSet = getAndSet(i, subscriptionHelper)) != subscriptionHelper && andSet != null) {
                    andSet.cancel();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return get(0) == SubscriptionHelper.CANCELLED;
    }

    public j82 replaceResource(int i, j82 j82Var) {
        j82 j82Var2;
        do {
            j82Var2 = get(i);
            if (j82Var2 == SubscriptionHelper.CANCELLED) {
                if (j82Var == null) {
                    return null;
                }
                j82Var.cancel();
                return null;
            }
        } while (!compareAndSet(i, j82Var2, j82Var));
        return j82Var2;
    }

    public boolean setResource(int i, j82 j82Var) {
        j82 j82Var2;
        do {
            j82Var2 = get(i);
            if (j82Var2 == SubscriptionHelper.CANCELLED) {
                if (j82Var == null) {
                    return false;
                }
                j82Var.cancel();
                return false;
            }
        } while (!compareAndSet(i, j82Var2, j82Var));
        if (j82Var2 == null) {
            return true;
        }
        j82Var2.cancel();
        return true;
    }
}
