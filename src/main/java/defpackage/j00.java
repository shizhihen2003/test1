package defpackage;

import android.content.Context;
import defpackage.uv;

/* loaded from: classes.dex */
public class j00 implements vv {
    @Override // defpackage.vv
    public uv a(Context context, uv.a aVar) {
        return yw.a(context, "android.permission.ACCESS_NETWORK_STATE") == 0 ? new i00(context, aVar) : new pf1();
    }
}
