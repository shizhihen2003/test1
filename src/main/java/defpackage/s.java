package defpackage;

import defpackage.wx;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class s implements wx.c {
    public final Function1 a;
    public final wx.c b;

    public s(wx.c cVar, Function1 function1) {
        rt0.f(cVar, "baseKey");
        rt0.f(function1, "safeCast");
        this.a = function1;
        this.b = cVar instanceof s ? ((s) cVar).b : cVar;
    }

    public final boolean a(wx.c cVar) {
        rt0.f(cVar, "key");
        return cVar == this || this.b == cVar;
    }

    public final wx.b b(wx.b bVar) {
        rt0.f(bVar, "element");
        return (wx.b) this.a.invoke(bVar);
    }
}
