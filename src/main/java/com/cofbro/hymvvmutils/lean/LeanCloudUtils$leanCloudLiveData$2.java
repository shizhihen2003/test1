package com.cofbro.hymvvmutils.lean;

import androidx.lifecycle.MutableLiveData;
import com.cofbro.hymvvmutils.base.LoadingState;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class LeanCloudUtils$leanCloudLiveData$2 extends u01 implements Function0<MutableLiveData<LoadingState>> {
    public static final LeanCloudUtils$leanCloudLiveData$2 INSTANCE = new LeanCloudUtils$leanCloudLiveData$2();

    public LeanCloudUtils$leanCloudLiveData$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final MutableLiveData<LoadingState> invoke() {
        return new MutableLiveData<>();
    }
}
