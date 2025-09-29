package com.cofbro.qian.record;

import androidx.lifecycle.MutableLiveData;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.qian.utils.DefaultRepository;
import defpackage.su0;

/* loaded from: classes.dex */
public final class SignRecordViewModel extends BaseViewModel<DefaultRepository> {
    private final MutableLiveData<su0> loadLiveData = new MutableLiveData<>();

    public final MutableLiveData<su0> getLoadLiveData() {
        return this.loadLiveData;
    }

    public final void notifyData() {
        this.loadLiveData.postValue(new su0());
    }
}
