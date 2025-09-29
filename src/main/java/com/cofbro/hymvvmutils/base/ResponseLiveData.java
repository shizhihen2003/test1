package com.cofbro.hymvvmutils.base;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import cn.leancloud.LCStatus;
import defpackage.rt0;

/* loaded from: classes.dex */
public abstract class ResponseLiveData<T> extends LiveData<BaseResponse<T>> {
    public ResponseLiveData(BaseResponse<T> baseResponse) {
        super(baseResponse);
    }

    public final void observe(LifecycleOwner lifecycleOwner, ResponseObserver<T> responseObserver) {
        rt0.f(lifecycleOwner, LCStatus.ATTR_OWNER);
        rt0.f(responseObserver, "observer");
        super.observe(lifecycleOwner, (Observer) responseObserver);
    }

    public ResponseLiveData() {
    }
}
