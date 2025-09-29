package com.cofbro.hymvvmutils.base;

import defpackage.ql2;
import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* JADX INFO: Add missing generic type declarations: [VB] */
/* loaded from: classes.dex */
public final class BaseFragment$binding$2<VB> extends u01 implements Function0<VB> {
    final /* synthetic */ BaseFragment<VM, VB> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFragment$binding$2(BaseFragment<VM, VB> baseFragment) {
        super(0);
        this.this$0 = baseFragment;
    }

    /* JADX WARN: Incorrect return type in method signature: ()TVB; */
    @Override // kotlin.jvm.functions.Function0
    public final ql2 invoke() {
        return this.this$0.createViewBinding();
    }
}
