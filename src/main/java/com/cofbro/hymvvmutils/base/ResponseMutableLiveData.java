package com.cofbro.hymvvmutils.base;

/* loaded from: classes.dex */
public final class ResponseMutableLiveData<T> extends ResponseLiveData<T> {
    public ResponseMutableLiveData(BaseResponse<T> baseResponse) {
        super(baseResponse);
    }

    public ResponseMutableLiveData() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.LiveData
    public void postValue(BaseResponse<T> baseResponse) {
        super.postValue((ResponseMutableLiveData<T>) baseResponse);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.LiveData
    public void setValue(BaseResponse<T> baseResponse) {
        super.setValue((ResponseMutableLiveData<T>) baseResponse);
    }
}
