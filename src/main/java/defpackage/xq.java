package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class xq implements ze0 {
    public final wx a;
    public final int b;
    public final qf c;

    public static final class a extends fa2 implements Function2 {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ af0 c;
        public final /* synthetic */ xq d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(af0 af0Var, xq xqVar, fx fxVar) {
            super(2, fxVar);
            this.c = af0Var;
            this.d = xqVar;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            a aVar = new a(this.c, this.d, fxVar);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                ey eyVar = (ey) this.b;
                af0 af0Var = this.c;
                fv1 fv1VarG = this.d.g(eyVar);
                this.a = 1;
                if (bf0.c(af0Var, fv1VarG, this) == objC) {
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

    public static final class b extends fa2 implements Function2 {
        public int a;
        public /* synthetic */ Object b;

        public b(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            b bVar = xq.this.new b(fxVar);
            bVar.b = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(rp1 rp1Var, fx fxVar) {
            return ((b) create(rp1Var, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                rp1 rp1Var = (rp1) this.b;
                xq xqVar = xq.this;
                this.a = 1;
                if (xqVar.d(rp1Var, this) == objC) {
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

    public xq(wx wxVar, int i, qf qfVar) {
        this.a = wxVar;
        this.b = i;
        this.c = qfVar;
    }

    public static /* synthetic */ Object c(xq xqVar, af0 af0Var, fx fxVar) {
        Object objB = fy.b(new a(af0Var, xqVar, null), fxVar);
        return objB == ut0.c() ? objB : pi2.a;
    }

    @Override // defpackage.ze0
    public Object a(af0 af0Var, fx fxVar) {
        return c(this, af0Var, fxVar);
    }

    public String b() {
        return null;
    }

    public abstract Object d(rp1 rp1Var, fx fxVar);

    public final Function2 e() {
        return new b(null);
    }

    public final int f() {
        int i = this.b;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public fv1 g(ey eyVar) {
        return pp1.b(eyVar, this.a, f(), this.c, iy.ATOMIC, null, e(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strB = b();
        if (strB != null) {
            arrayList.add(strB);
        }
        if (this.a != p80.a) {
            arrayList.add("context=" + this.a);
        }
        if (this.b != -3) {
            arrayList.add("capacity=" + this.b);
        }
        if (this.c != qf.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.c);
        }
        return yz.a(this) + '[' + vt.I(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
