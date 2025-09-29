package androidx.lifecycle;

import defpackage.pi2;
import defpackage.u01;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Add missing generic type declarations: [Y] */
/* loaded from: classes.dex */
public final class Transformations$switchMap$1$onChanged$1<Y> extends u01 implements Function1<Y, pi2> {
    final /* synthetic */ MediatorLiveData<Y> $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transformations$switchMap$1$onChanged$1(MediatorLiveData<Y> mediatorLiveData) {
        super(1);
        this.$result = mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ pi2 invoke(Object obj) {
        invoke2((Transformations$switchMap$1$onChanged$1<Y>) obj);
        return pi2.a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Y y) {
        this.$result.setValue(y);
    }
}
