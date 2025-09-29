package io.reactivex;

import defpackage.i82;
import defpackage.j82;
import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public interface FlowableSubscriber<T> extends i82 {
    @Override // defpackage.i82
    /* synthetic */ void onComplete();

    @Override // defpackage.i82
    /* synthetic */ void onError(Throwable th);

    @Override // defpackage.i82
    /* synthetic */ void onNext(Object obj);

    @Override // defpackage.i82
    void onSubscribe(@NonNull j82 j82Var);
}
