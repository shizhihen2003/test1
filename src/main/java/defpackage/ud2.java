package defpackage;

import defpackage.wx;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class ud2 {
    public static final ha2 a = new ha2("NO_THREAD_ELEMENTS");
    public static final Function2 b = a.a;
    public static final Function2 c = b.a;
    public static final Function2 d = c.a;

    public static final class a extends u01 implements Function2 {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, wx.b bVar) {
            if (!(bVar instanceof td2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    }

    public static final class b extends u01 implements Function2 {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final td2 invoke(td2 td2Var, wx.b bVar) {
            if (td2Var != null) {
                return td2Var;
            }
            if (bVar instanceof td2) {
                return (td2) bVar;
            }
            return null;
        }
    }

    public static final class c extends u01 implements Function2 {
        public static final c a = new c();

        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final yd2 invoke(yd2 yd2Var, wx.b bVar) {
            if (bVar instanceof td2) {
                td2 td2Var = (td2) bVar;
                yd2Var.a(td2Var, td2Var.r(yd2Var.a));
            }
            return yd2Var;
        }
    }

    public static final void a(wx wxVar, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof yd2) {
            ((yd2) obj).b(wxVar);
            return;
        }
        Object objFold = wxVar.fold(null, c);
        if (objFold == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((td2) objFold).p(wxVar, obj);
    }

    public static final Object b(wx wxVar) {
        Object objFold = wxVar.fold(0, b);
        rt0.c(objFold);
        return objFold;
    }

    public static final Object c(wx wxVar, Object obj) {
        if (obj == null) {
            obj = b(wxVar);
        }
        return obj == 0 ? a : obj instanceof Integer ? wxVar.fold(new yd2(wxVar, ((Number) obj).intValue()), d) : ((td2) obj).r(wxVar);
    }
}
