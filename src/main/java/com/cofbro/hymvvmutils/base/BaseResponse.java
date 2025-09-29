package com.cofbro.hymvvmutils.base;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class BaseResponse<T> {
    public static final Companion Companion = new Companion(null);
    public static final int ERROR_CODE_SUCCESS = 0;
    private int code;
    private T data;
    private DataState dataState;
    private Throwable exception;
    private String message;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BaseResponse() {
        this(0, null, null, null, null, 31, null);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final DataState getDataState() {
        return this.dataState;
    }

    public final Throwable getException() {
        return this.exception;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getSuccess() {
        return this.code == 0;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(T t) {
        this.data = t;
    }

    public final void setDataState(DataState dataState) {
        this.dataState = dataState;
    }

    public final void setException(Throwable th) {
        this.exception = th;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public BaseResponse(int i, String str, T t, DataState dataState, Throwable th) {
        this.code = i;
        this.message = str;
        this.data = t;
        this.dataState = dataState;
        this.exception = th;
    }

    public /* synthetic */ BaseResponse(int i, String str, Object obj, DataState dataState, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : obj, (i2 & 8) != 0 ? null : dataState, (i2 & 16) == 0 ? th : null);
    }
}
