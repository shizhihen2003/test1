package androidx.lifecycle;

import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.ut0;
import defpackage.vz;
import kotlin.jvm.functions.Function2;

@vz(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {111}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 extends fa2 implements Function2<ey, fx, Object> {
    final /* synthetic */ Function2<ey, fx, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
        super(2, fxVar);
        this.$block = function2;
    }

    @Override // defpackage.fc
    public final fx create(Object obj, fx fxVar) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(this.$block, fxVar);
        repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1.L$0 = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ey eyVar, fx fxVar) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1) create(eyVar, fxVar)).invokeSuspend(pi2.a);
    }

    @Override // defpackage.fc
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objC = ut0.c();
        int i = this.label;
        if (i == 0) {
            oy1.b(obj);
            ey eyVar = (ey) this.L$0;
            Function2<ey, fx, Object> function2 = this.$block;
            this.label = 1;
            if (function2.invoke(eyVar, this) == objC) {
                return objC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oy1.b(obj);
        }
        return pi2.a;
    }
}
