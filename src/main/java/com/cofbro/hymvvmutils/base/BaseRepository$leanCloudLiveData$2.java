package com.cofbro.hymvvmutils.base;

import androidx.lifecycle.MutableLiveData;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class BaseRepository$leanCloudLiveData$2 extends u01 implements Function0<MutableLiveData<LoadingState>> {
    final /* synthetic */ BaseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRepository$leanCloudLiveData$2(BaseRepository baseRepository) {
        super(0);
        this.this$0 = baseRepository;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final MutableLiveData<LoadingState> invoke() {
        return this.this$0.getLeanCloudUtils().getLeanCloudLiveData();
    }
}
