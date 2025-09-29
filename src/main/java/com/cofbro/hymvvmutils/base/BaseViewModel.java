package com.cofbro.hymvvmutils.base;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.cofbro.hymvvmutils.base.BaseRepository;
import defpackage.a11;
import defpackage.f11;
import defpackage.rt0;

/* loaded from: classes.dex */
public abstract class BaseViewModel<T extends BaseRepository> extends ViewModel {
    private final a11 repository$delegate = f11.a(new BaseViewModel$repository$2(this));
    private final a11 leanCloudLiveData$delegate = f11.a(new BaseViewModel$leanCloudLiveData$2(this));
    private final a11 loadingDataState$delegate = f11.a(new BaseViewModel$loadingDataState$2(this));

    public T createRepository() throws IllegalAccessException, InstantiationException {
        Class clsFindActualGenericsClass = UtilsKt.findActualGenericsClass(this, BaseRepository.class);
        if (clsFindActualGenericsClass != null) {
            Object objNewInstance = clsFindActualGenericsClass.newInstance();
            rt0.e(objNewInstance, "baseRepository.newInstance()");
            return (T) objNewInstance;
        }
        throw new NullPointerException("Can not find a BaseRepository Generics in " + getClass().getSimpleName());
    }

    public final MutableLiveData<LoadingState> getLeanCloudLiveData() {
        return (MutableLiveData) this.leanCloudLiveData$delegate.getValue();
    }

    public final LiveData<LoadingState> getLoadingDataState() {
        return (LiveData) this.loadingDataState$delegate.getValue();
    }

    public final T getRepository() {
        return (T) this.repository$delegate.getValue();
    }
}
