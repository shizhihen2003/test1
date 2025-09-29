package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import defpackage.cg;
import defpackage.dy0;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.ut0;
import defpackage.vz;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class PausingDispatcherKt {

    @vz(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {203}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2, reason: invalid class name */
    public static final class AnonymousClass2 extends fa2 implements Function2<ey, fx, Object> {
        final /* synthetic */ Function2<ey, fx, Object> $block;
        final /* synthetic */ Lifecycle.State $minState;
        final /* synthetic */ Lifecycle $this_whenStateAtLeast;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Lifecycle lifecycle, Lifecycle.State state, Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
            super(2, fxVar);
            this.$this_whenStateAtLeast = lifecycle;
            this.$minState = state;
            this.$block = function2;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_whenStateAtLeast, this.$minState, this.$block, fxVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((AnonymousClass2) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            LifecycleController lifecycleController;
            Object objC = ut0.c();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lifecycleController = (LifecycleController) this.L$0;
                try {
                    oy1.b(obj);
                    lifecycleController.finish();
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    lifecycleController.finish();
                    throw th;
                }
            }
            oy1.b(obj);
            dy0 dy0Var = (dy0) ((ey) this.L$0).getCoroutineContext().get(dy0.o);
            if (dy0Var == null) {
                throw new IllegalStateException("when[State] methods should have a parent job".toString());
            }
            PausingDispatcher pausingDispatcher = new PausingDispatcher();
            LifecycleController lifecycleController2 = new LifecycleController(this.$this_whenStateAtLeast, this.$minState, pausingDispatcher.dispatchQueue, dy0Var);
            try {
                Function2<ey, fx, Object> function2 = this.$block;
                this.L$0 = lifecycleController2;
                this.label = 1;
                obj = cg.e(pausingDispatcher, function2, this);
                if (obj == objC) {
                    return objC;
                }
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                throw th;
            }
        }
    }

    public static final <T> Object whenCreated(LifecycleOwner lifecycleOwner, Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
        return whenCreated(lifecycleOwner.getLifecycle(), function2, fxVar);
    }

    public static final <T> Object whenResumed(LifecycleOwner lifecycleOwner, Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
        return whenResumed(lifecycleOwner.getLifecycle(), function2, fxVar);
    }

    public static final <T> Object whenStarted(LifecycleOwner lifecycleOwner, Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
        return whenStarted(lifecycleOwner.getLifecycle(), function2, fxVar);
    }

    public static final <T> Object whenStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
        return cg.e(q40.c().g(), new AnonymousClass2(lifecycle, state, function2, null), fxVar);
    }

    public static final <T> Object whenCreated(Lifecycle lifecycle, Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.CREATED, function2, fxVar);
    }

    public static final <T> Object whenResumed(Lifecycle lifecycle, Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.RESUMED, function2, fxVar);
    }

    public static final <T> Object whenStarted(Lifecycle lifecycle, Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.STARTED, function2, fxVar);
    }
}
