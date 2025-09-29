package defpackage;

import defpackage.ix;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public interface wx {

    public static final class a {

        /* renamed from: wx$a$a, reason: collision with other inner class name */
        public static final class C0118a extends u01 implements Function2 {
            public static final C0118a a = new C0118a();

            public C0118a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final wx invoke(wx wxVar, b bVar) {
                gu guVar;
                rt0.f(wxVar, "acc");
                rt0.f(bVar, "element");
                wx wxVarMinusKey = wxVar.minusKey(bVar.getKey());
                p80 p80Var = p80.a;
                if (wxVarMinusKey == p80Var) {
                    return bVar;
                }
                ix.b bVar2 = ix.k;
                ix ixVar = (ix) wxVarMinusKey.get(bVar2);
                if (ixVar == null) {
                    guVar = new gu(wxVarMinusKey, bVar);
                } else {
                    wx wxVarMinusKey2 = wxVarMinusKey.minusKey(bVar2);
                    if (wxVarMinusKey2 == p80Var) {
                        return new gu(bVar, ixVar);
                    }
                    guVar = new gu(new gu(wxVarMinusKey2, bVar), ixVar);
                }
                return guVar;
            }
        }

        public static wx a(wx wxVar, wx wxVar2) {
            rt0.f(wxVar2, "context");
            return wxVar2 == p80.a ? wxVar : (wx) wxVar2.fold(wxVar, C0118a.a);
        }
    }

    public interface b extends wx {

        public static final class a {
            public static Object a(b bVar, Object obj, Function2 function2) {
                rt0.f(function2, "operation");
                return function2.invoke(obj, bVar);
            }

            public static b b(b bVar, c cVar) {
                rt0.f(cVar, "key");
                if (!rt0.a(bVar.getKey(), cVar)) {
                    return null;
                }
                rt0.d(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static wx c(b bVar, c cVar) {
                rt0.f(cVar, "key");
                return rt0.a(bVar.getKey(), cVar) ? p80.a : bVar;
            }

            public static wx d(b bVar, wx wxVar) {
                rt0.f(wxVar, "context");
                return a.a(bVar, wxVar);
            }
        }

        @Override // defpackage.wx
        b get(c cVar);

        c getKey();
    }

    public interface c {
    }

    Object fold(Object obj, Function2 function2);

    b get(c cVar);

    wx minusKey(c cVar);

    wx plus(wx wxVar);
}
