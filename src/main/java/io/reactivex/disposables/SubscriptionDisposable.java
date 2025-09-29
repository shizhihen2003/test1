package io.reactivex.disposables;

import defpackage.j82;
import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
final class SubscriptionDisposable extends ReferenceDisposable<j82> {
    private static final long serialVersionUID = -707001650852963139L;

    public SubscriptionDisposable(j82 j82Var) {
        super(j82Var);
    }

    @Override // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(@NonNull j82 j82Var) {
        j82Var.cancel();
    }
}
