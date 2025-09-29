package com.cofbro.hymvvmutils.base;

import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* loaded from: classes.dex */
public final class BaseViewModel$repository$2<T> extends u01 implements Function0<T> {
    final /* synthetic */ BaseViewModel<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel$repository$2(BaseViewModel<T> baseViewModel) {
        super(0);
        this.this$0 = baseViewModel;
    }

    /* JADX WARN: Incorrect return type in method signature: ()TT; */
    @Override // kotlin.jvm.functions.Function0
    public final BaseRepository invoke() {
        return this.this$0.createRepository();
    }
}
