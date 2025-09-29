package androidx.lifecycle;

import defpackage.pi2;
import defpackage.u01;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class Transformations$switchMap$2$onChanged$1 extends u01 implements Function1 {
    final /* synthetic */ MediatorLiveData $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transformations$switchMap$2$onChanged$1(MediatorLiveData mediatorLiveData) {
        super(1);
        this.$result = mediatorLiveData;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m1invoke(obj);
        return pi2.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m1invoke(Object obj) {
        this.$result.setValue(obj);
    }
}
