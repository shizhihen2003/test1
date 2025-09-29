package defpackage;

import defpackage.wx;

/* loaded from: classes2.dex */
public interface ix extends wx.b {
    public static final b k = b.a;

    public static final class a {
        public static wx.b a(ix ixVar, wx.c cVar) {
            rt0.f(cVar, "key");
            if (!(cVar instanceof s)) {
                if (ix.k != cVar) {
                    return null;
                }
                rt0.d(ixVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return ixVar;
            }
            s sVar = (s) cVar;
            if (!sVar.a(ixVar.getKey())) {
                return null;
            }
            wx.b bVarB = sVar.b(ixVar);
            if (bVarB instanceof wx.b) {
                return bVarB;
            }
            return null;
        }

        public static wx b(ix ixVar, wx.c cVar) {
            rt0.f(cVar, "key");
            if (!(cVar instanceof s)) {
                return ix.k == cVar ? p80.a : ixVar;
            }
            s sVar = (s) cVar;
            return (!sVar.a(ixVar.getKey()) || sVar.b(ixVar) == null) ? ixVar : p80.a;
        }
    }

    public static final class b implements wx.c {
        public static final /* synthetic */ b a = new b();
    }

    fx interceptContinuation(fx fxVar);

    void releaseInterceptedContinuation(fx fxVar);
}
