package defpackage;

import defpackage.wx;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class gu implements wx, Serializable {
    public final wx a;
    public final wx.b b;

    public static final class a implements Serializable {
        public static final C0100a b = new C0100a(null);
        private static final long serialVersionUID = 0;
        public final wx[] a;

        /* renamed from: gu$a$a, reason: collision with other inner class name */
        public static final class C0100a {
            public C0100a() {
            }

            public /* synthetic */ C0100a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public a(wx[] wxVarArr) {
            rt0.f(wxVarArr, "elements");
            this.a = wxVarArr;
        }

        private final Object readResolve() {
            wx[] wxVarArr = this.a;
            wx wxVarPlus = p80.a;
            for (wx wxVar : wxVarArr) {
                wxVarPlus = wxVarPlus.plus(wxVar);
            }
            return wxVarPlus;
        }
    }

    public static final class b extends u01 implements Function2 {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, wx.b bVar) {
            rt0.f(str, "acc");
            rt0.f(bVar, "element");
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public static final class c extends u01 implements Function2 {
        public final /* synthetic */ wx[] a;
        public final /* synthetic */ rv1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(wx[] wxVarArr, rv1 rv1Var) {
            super(2);
            this.a = wxVarArr;
            this.b = rv1Var;
        }

        public final void a(pi2 pi2Var, wx.b bVar) {
            rt0.f(pi2Var, "<anonymous parameter 0>");
            rt0.f(bVar, "element");
            wx[] wxVarArr = this.a;
            rv1 rv1Var = this.b;
            int i = rv1Var.a;
            rv1Var.a = i + 1;
            wxVarArr[i] = bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((pi2) obj, (wx.b) obj2);
            return pi2.a;
        }
    }

    public gu(wx wxVar, wx.b bVar) {
        rt0.f(wxVar, "left");
        rt0.f(bVar, "element");
        this.a = wxVar;
        this.b = bVar;
    }

    private final int g() {
        int i = 2;
        gu guVar = this;
        while (true) {
            wx wxVar = guVar.a;
            guVar = wxVar instanceof gu ? (gu) wxVar : null;
            if (guVar == null) {
                return i;
            }
            i++;
        }
    }

    private final Object writeReplace() {
        int iG = g();
        wx[] wxVarArr = new wx[iG];
        rv1 rv1Var = new rv1();
        fold(pi2.a, new c(wxVarArr, rv1Var));
        if (rv1Var.a == iG) {
            return new a(wxVarArr);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final boolean c(wx.b bVar) {
        return rt0.a(get(bVar.getKey()), bVar);
    }

    public final boolean d(gu guVar) {
        while (c(guVar.b)) {
            wx wxVar = guVar.a;
            if (!(wxVar instanceof gu)) {
                rt0.d(wxVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return c((wx.b) wxVar);
            }
            guVar = (gu) wxVar;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gu) {
                gu guVar = (gu) obj;
                if (guVar.g() != g() || !guVar.d(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.wx
    public Object fold(Object obj, Function2 function2) {
        rt0.f(function2, "operation");
        return function2.invoke(this.a.fold(obj, function2), this.b);
    }

    @Override // defpackage.wx
    public wx.b get(wx.c cVar) {
        rt0.f(cVar, "key");
        gu guVar = this;
        while (true) {
            wx.b bVar = guVar.b.get(cVar);
            if (bVar != null) {
                return bVar;
            }
            wx wxVar = guVar.a;
            if (!(wxVar instanceof gu)) {
                return wxVar.get(cVar);
            }
            guVar = (gu) wxVar;
        }
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    @Override // defpackage.wx
    public wx minusKey(wx.c cVar) {
        rt0.f(cVar, "key");
        if (this.b.get(cVar) != null) {
            return this.a;
        }
        wx wxVarMinusKey = this.a.minusKey(cVar);
        return wxVarMinusKey == this.a ? this : wxVarMinusKey == p80.a ? this.b : new gu(wxVarMinusKey, this.b);
    }

    @Override // defpackage.wx
    public wx plus(wx wxVar) {
        return wx.a.a(this, wxVar);
    }

    public String toString() {
        return '[' + ((String) fold("", b.a)) + ']';
    }
}
