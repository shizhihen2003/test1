package defpackage;

import com.facebook.common.time.Clock;
import defpackage.wx;

/* loaded from: classes2.dex */
public abstract class y10 {
    public static final Object a(long j, fx fxVar) {
        if (j <= 0) {
            return pi2.a;
        }
        no noVar = new no(tt0.b(fxVar), 1);
        noVar.z();
        if (j < Clock.MAX_TIME) {
            b(noVar.getContext()).d(j, noVar);
        }
        Object objW = noVar.w();
        if (objW == ut0.c()) {
            xz.c(fxVar);
        }
        return objW == ut0.c() ? objW : pi2.a;
    }

    public static final x10 b(wx wxVar) {
        wx.b bVar = wxVar.get(ix.k);
        x10 x10Var = bVar instanceof x10 ? (x10) bVar : null;
        return x10Var == null ? l00.a() : x10Var;
    }
}
