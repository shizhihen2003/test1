package com.cofbro.hymvvmutils.base;

import defpackage.rt0;

/* loaded from: classes.dex */
public final class LoadingState {
    private final String msg;
    private final DataState state;

    public LoadingState(String str, DataState dataState) {
        rt0.f(dataState, "state");
        this.msg = str;
        this.state = dataState;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final DataState getState() {
        return this.state;
    }
}
