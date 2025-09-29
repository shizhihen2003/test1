package defpackage;

import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class tt0 {

    public static final class a extends ky1 {
        public int a;
        public final /* synthetic */ Function2 b;
        public final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(fx fxVar, Function2 function2, Object obj) {
            super(fxVar);
            this.b = function2;
            this.c = obj;
            rt0.d(fxVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.fc
        public Object invokeSuspend(Object obj) throws Throwable {
            int i = this.a;
            if (i == 0) {
                this.a = 1;
                oy1.b(obj);
                rt0.d(this.b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((Function2) yg2.b(this.b, 2)).invoke(this.c, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.a = 2;
            oy1.b(obj);
            return obj;
        }
    }

    public static final class b extends hx {
        public int a;
        public final /* synthetic */ Function2 b;
        public final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(fx fxVar, wx wxVar, Function2 function2, Object obj) {
            super(fxVar, wxVar);
            this.b = function2;
            this.c = obj;
            rt0.d(fxVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.fc
        public Object invokeSuspend(Object obj) throws Throwable {
            int i = this.a;
            if (i == 0) {
                this.a = 1;
                oy1.b(obj);
                rt0.d(this.b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((Function2) yg2.b(this.b, 2)).invoke(this.c, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.a = 2;
            oy1.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static fx a(Function2 function2, Object obj, fx fxVar) {
        rt0.f(function2, "<this>");
        rt0.f(fxVar, "completion");
        fx fxVarA = xz.a(fxVar);
        if (function2 instanceof fc) {
            return ((fc) function2).create(obj, fxVarA);
        }
        wx context = fxVarA.getContext();
        return context == p80.a ? new a(fxVarA, function2, obj) : new b(fxVarA, context, function2, obj);
    }

    public static fx b(fx fxVar) {
        fx fxVarIntercepted;
        rt0.f(fxVar, "<this>");
        hx hxVar = fxVar instanceof hx ? (hx) fxVar : null;
        return (hxVar == null || (fxVarIntercepted = hxVar.intercepted()) == null) ? fxVar : fxVarIntercepted;
    }
}
