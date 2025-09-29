package com.cofbro.hymvvmutils.base;

import androidx.lifecycle.Observer;
import defpackage.af2;

/* loaded from: classes.dex */
public abstract class ResponseObserver<T> implements Observer<BaseResponse<T>> {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataState.values().length];
            try {
                iArr[DataState.STATE_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataState.STATE_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataState.STATE_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DataState.STATE_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void onException(Throwable th) {
        af2.g(String.valueOf(th));
    }

    public void onFailure(String str, int i) {
        af2.g("Login Failed, errorCode: " + i + ", errorMsg: " + str);
    }

    public abstract void onSuccess(T t);

    @Override // androidx.lifecycle.Observer
    public final void onChanged(BaseResponse<T> baseResponse) {
        if (baseResponse != null) {
            DataState dataState = baseResponse.getDataState();
            int i = dataState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dataState.ordinal()];
            if (i == 1 || i == 2) {
                onSuccess(baseResponse.getData());
            } else if (i == 3) {
                onFailure(baseResponse.getMessage(), baseResponse.getCode());
            } else {
                if (i != 4) {
                    return;
                }
                onException(baseResponse.getException());
            }
        }
    }
}
