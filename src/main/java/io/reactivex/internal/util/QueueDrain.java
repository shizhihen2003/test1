package io.reactivex.internal.util;

import defpackage.i82;

/* loaded from: classes2.dex */
public interface QueueDrain<T, U> {
    boolean accept(i82 i82Var, T t);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int i);

    long produced(long j);

    long requested();
}
