package com.cofbro.hymvvmutils.base;

import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* JADX INFO: Add missing generic type declarations: [VM] */
/* loaded from: classes.dex */
public final class BaseActivity$viewModel$2<VM> extends u01 implements Function0<VM> {
    final /* synthetic */ BaseActivity<VM, VB> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseActivity$viewModel$2(BaseActivity<VM, VB> baseActivity) {
        super(0);
        this.this$0 = baseActivity;
    }

    /* JADX WARN: Incorrect return type in method signature: ()TVM; */
    @Override // kotlin.jvm.functions.Function0
    public final BaseViewModel invoke() {
        return this.this$0.createViewModel();
    }
}
