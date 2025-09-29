package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import defpackage.af0;
import defpackage.bf0;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.k12;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.rp1;
import defpackage.rt0;
import defpackage.ut0;
import defpackage.vz;
import defpackage.ze0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class FlowExtKt {

    @vz(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {91}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fa2 implements Function2<rp1, fx, Object> {
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Lifecycle.State $minActiveState;
        final /* synthetic */ ze0 $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        @vz(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {92}, m = "invokeSuspend")
        /* renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00251 extends fa2 implements Function2<ey, fx, Object> {
            final /* synthetic */ rp1 $$this$callbackFlow;
            final /* synthetic */ ze0 $this_flowWithLifecycle;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00251(ze0 ze0Var, rp1 rp1Var, fx fxVar) {
                super(2, fxVar);
                this.$this_flowWithLifecycle = ze0Var;
                this.$$this$callbackFlow = rp1Var;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C00251(this.$this_flowWithLifecycle, this.$$this$callbackFlow, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C00251) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objC = ut0.c();
                int i = this.label;
                if (i == 0) {
                    oy1.b(obj);
                    ze0 ze0Var = this.$this_flowWithLifecycle;
                    final rp1 rp1Var = this.$$this$callbackFlow;
                    af0 af0Var = new af0() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
                        @Override // defpackage.af0
                        public final Object emit(T t, fx fxVar) {
                            Object objG = rp1Var.g(t, fxVar);
                            return objG == ut0.c() ? objG : pi2.a;
                        }
                    };
                    this.label = 1;
                    if (ze0Var.a(af0Var, this) == objC) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, ze0 ze0Var, fx fxVar) {
            super(2, fxVar);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = ze0Var;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, fxVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(rp1 rp1Var, fx fxVar) {
            return ((AnonymousClass1) create(rp1Var, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            rp1 rp1Var;
            Object objC = ut0.c();
            int i = this.label;
            if (i == 0) {
                oy1.b(obj);
                rp1 rp1Var2 = (rp1) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                C00251 c00251 = new C00251(this.$this_flowWithLifecycle, rp1Var2, null);
                this.L$0 = rp1Var2;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c00251, this) == objC) {
                    return objC;
                }
                rp1Var = rp1Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rp1Var = (rp1) this.L$0;
                oy1.b(obj);
            }
            k12.a.a(rp1Var, null, 1, null);
            return pi2.a;
        }
    }

    public static final <T> ze0 flowWithLifecycle(ze0 ze0Var, Lifecycle lifecycle, Lifecycle.State state) {
        rt0.f(ze0Var, "<this>");
        rt0.f(lifecycle, "lifecycle");
        rt0.f(state, "minActiveState");
        return bf0.b(new AnonymousClass1(lifecycle, state, ze0Var, null));
    }

    public static /* synthetic */ ze0 flowWithLifecycle$default(ze0 ze0Var, Lifecycle lifecycle, Lifecycle.State state, int i, Object obj) {
        if ((i & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(ze0Var, lifecycle, state);
    }
}
