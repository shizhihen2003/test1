package defpackage;

import defpackage.wx;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class r implements wx.b {
    private final wx.c key;

    public r(wx.c cVar) {
        rt0.f(cVar, "key");
        this.key = cVar;
    }

    @Override // defpackage.wx
    public <R> R fold(R r, Function2<? super R, ? super wx.b, ? extends R> function2) {
        return (R) wx.b.a.a(this, r, function2);
    }

    @Override // wx.b, defpackage.wx
    public wx.b get(wx.c cVar) {
        return wx.b.a.b(this, cVar);
    }

    @Override // wx.b
    public wx.c getKey() {
        return this.key;
    }

    @Override // defpackage.wx
    public wx minusKey(wx.c cVar) {
        return wx.b.a.c(this, cVar);
    }

    @Override // defpackage.wx
    public wx plus(wx wxVar) {
        return wx.b.a.d(this, wxVar);
    }
}
