package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class t12 extends s12 {

    public static final class a implements n12 {
        public final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // defpackage.n12
        public Iterator iterator() {
            return this.a;
        }
    }

    public static final class b extends u01 implements Function0 {
        public final /* synthetic */ Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj) {
            super(0);
            this.a = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.a;
        }
    }

    public static n12 c(Iterator it) {
        rt0.f(it, "<this>");
        return d(new a(it));
    }

    public static final n12 d(n12 n12Var) {
        rt0.f(n12Var, "<this>");
        return n12Var instanceof xv ? n12Var : new xv(n12Var);
    }

    public static n12 e(Object obj, Function1 function1) {
        rt0.f(function1, "nextFunction");
        return obj == null ? u80.a : new ti0(new b(obj), function1);
    }
}
