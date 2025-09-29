package defpackage;

import defpackage.wx;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public final class p80 implements wx, Serializable {
    public static final p80 a = new p80();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return a;
    }

    @Override // defpackage.wx
    public Object fold(Object obj, Function2 function2) {
        rt0.f(function2, "operation");
        return obj;
    }

    @Override // defpackage.wx
    public wx.b get(wx.c cVar) {
        rt0.f(cVar, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // defpackage.wx
    public wx minusKey(wx.c cVar) {
        rt0.f(cVar, "key");
        return this;
    }

    @Override // defpackage.wx
    public wx plus(wx wxVar) {
        rt0.f(wxVar, "context");
        return wxVar;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
