package com.cofbro.hymvvmutils.base;

import androidx.lifecycle.MutableLiveData;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class BaseRepository$loadingStateLiveData$2 extends u01 implements Function0<MutableLiveData<LoadingState>> {
    public static final BaseRepository$loadingStateLiveData$2 INSTANCE = new BaseRepository$loadingStateLiveData$2();

    public BaseRepository$loadingStateLiveData$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final MutableLiveData<LoadingState> invoke() {
        return new MutableLiveData<>();
    }
}
