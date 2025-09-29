package io.reactivex;

import defpackage.ar1;
import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public interface FlowableTransformer<Upstream, Downstream> {
    @NonNull
    ar1 apply(@NonNull Flowable<Upstream> flowable);
}
