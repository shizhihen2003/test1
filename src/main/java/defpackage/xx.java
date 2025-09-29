package defpackage;

import defpackage.wx;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class xx {

    public static final class a extends u01 implements Function2 {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final wx invoke(wx wxVar, wx.b bVar) {
            return wxVar.plus(bVar);
        }
    }

    public static final class b extends u01 implements Function2 {
        public final /* synthetic */ tv1 a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(tv1 tv1Var, boolean z) {
            super(2);
            this.a = tv1Var;
            this.b = z;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final wx invoke(wx wxVar, wx.b bVar) {
            return wxVar.plus(bVar);
        }
    }

    public static final class c extends u01 implements Function2 {
        public static final c a = new c();

        public c() {
            super(2);
        }

        public final Boolean a(boolean z, wx.b bVar) {
            return Boolean.valueOf(z);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (wx.b) obj2);
        }
    }

    public static final wx a(wx wxVar, wx wxVar2, boolean z) {
        boolean zC = c(wxVar);
        boolean zC2 = c(wxVar2);
        if (!zC && !zC2) {
            return wxVar.plus(wxVar2);
        }
        tv1 tv1Var = new tv1();
        tv1Var.a = wxVar2;
        p80 p80Var = p80.a;
        wx wxVar3 = (wx) wxVar.fold(p80Var, new b(tv1Var, z));
        if (zC2) {
            tv1Var.a = ((wx) tv1Var.a).fold(p80Var, a.a);
        }
        return wxVar3.plus((wx) tv1Var.a);
    }

    public static final String b(wx wxVar) {
        return null;
    }

    public static final boolean c(wx wxVar) {
        return ((Boolean) wxVar.fold(Boolean.FALSE, c.a)).booleanValue();
    }

    public static final wx d(wx wxVar, wx wxVar2) {
        return !c(wxVar2) ? wxVar.plus(wxVar2) : a(wxVar, wxVar2, false);
    }

    public static final wx e(ey eyVar, wx wxVar) {
        wx wxVarA = a(eyVar.getCoroutineContext(), wxVar, true);
        return (wxVarA == q40.a() || wxVarA.get(ix.k) != null) ? wxVarA : wxVarA.plus(q40.a());
    }

    public static final li2 f(hy hyVar) {
        while (!(hyVar instanceof n40) && (hyVar = hyVar.getCallerFrame()) != null) {
            if (hyVar instanceof li2) {
                return (li2) hyVar;
            }
        }
        return null;
    }

    public static final li2 g(fx fxVar, wx wxVar, Object obj) {
        if (!(fxVar instanceof hy) || wxVar.get(ni2.a) == null) {
            return null;
        }
        li2 li2VarF = f((hy) fxVar);
        if (li2VarF != null) {
            li2VarF.C0(wxVar, obj);
        }
        return li2VarF;
    }
}
