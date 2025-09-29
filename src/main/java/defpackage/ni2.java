package defpackage;

import defpackage.wx;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public final class ni2 implements wx.b, wx.c {
    public static final ni2 a = new ni2();

    @Override // defpackage.wx
    public Object fold(Object obj, Function2 function2) {
        return wx.b.a.a(this, obj, function2);
    }

    @Override // wx.b, defpackage.wx
    public wx.b get(wx.c cVar) {
        return wx.b.a.b(this, cVar);
    }

    @Override // wx.b
    public wx.c getKey() {
        return this;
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
