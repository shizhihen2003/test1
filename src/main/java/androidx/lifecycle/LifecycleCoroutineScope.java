package androidx.lifecycle;

import cn.leancloud.command.BlacklistCommandPacket;
import defpackage.dy0;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.ut0;
import defpackage.vz;
import defpackage.wx;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public abstract class LifecycleCoroutineScope implements ey {

    @vz(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.kt", l = {337}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fa2 implements Function2<ey, fx, Object> {
        final /* synthetic */ Function2<ey, fx, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
            super(2, fxVar);
            this.$block = function2;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return LifecycleCoroutineScope.this.new AnonymousClass1(this.$block, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((AnonymousClass1) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.label;
            if (i == 0) {
                oy1.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                Function2<ey, fx, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenCreated(lifecycle$lifecycle_common, function2, this) == objC) {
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

    @vz(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.kt", l = {375}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01231 extends fa2 implements Function2<ey, fx, Object> {
        final /* synthetic */ Function2<ey, fx, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01231(Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
            super(2, fxVar);
            this.$block = function2;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return LifecycleCoroutineScope.this.new C01231(this.$block, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((C01231) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.label;
            if (i == 0) {
                oy1.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                Function2<ey, fx, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_common, function2, this) == objC) {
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

    @vz(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.kt", l = {356}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01241 extends fa2 implements Function2<ey, fx, Object> {
        final /* synthetic */ Function2<ey, fx, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01241(Function2<? super ey, ? super fx, ? extends Object> function2, fx fxVar) {
            super(2, fxVar);
            this.$block = function2;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return LifecycleCoroutineScope.this.new C01241(this.$block, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((C01241) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.label;
            if (i == 0) {
                oy1.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                Function2<ey, fx, Object> function2 = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_common, function2, this) == objC) {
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

    @Override // defpackage.ey
    public abstract /* synthetic */ wx getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_common();

    public final dy0 launchWhenCreated(Function2<? super ey, ? super fx, ? extends Object> function2) {
        rt0.f(function2, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        return eg.b(this, null, null, new AnonymousClass1(function2, null), 3, null);
    }

    public final dy0 launchWhenResumed(Function2<? super ey, ? super fx, ? extends Object> function2) {
        rt0.f(function2, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        return eg.b(this, null, null, new C01231(function2, null), 3, null);
    }

    public final dy0 launchWhenStarted(Function2<? super ey, ? super fx, ? extends Object> function2) {
        rt0.f(function2, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        return eg.b(this, null, null, new C01241(function2, null), 3, null);
    }
}
