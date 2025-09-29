package io.reactivex.internal.fuseable;

import defpackage.j82;

/* loaded from: classes2.dex */
public interface QueueSubscription<T> extends QueueFuseable<T>, j82 {
    @Override // defpackage.j82
    /* synthetic */ void cancel();

    @Override // defpackage.j82
    /* synthetic */ void request(long j);
}
