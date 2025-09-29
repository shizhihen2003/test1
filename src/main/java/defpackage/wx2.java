package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class wx2 extends ay2 {
    public Context c;
    public String d;
    public xw2 e;
    public Object[] f;

    public wx2(Context context, ay2 ay2Var, xw2 xw2Var, String str, Object... objArr) {
        super(ay2Var);
        this.c = context;
        this.d = str;
        this.e = xw2Var;
        this.f = objArr;
    }

    @Override // defpackage.ay2
    public final byte[] b(byte[] bArr) {
        String strG = mv2.g(bArr);
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        return mv2.o("{\"pinfo\":\"" + mv2.g(this.e.b(mv2.o(d()))) + "\",\"els\":[" + strG + "]}");
    }

    public final String d() {
        try {
            return String.format(mv2.u(this.d), this.f);
        } catch (Throwable th) {
            th.printStackTrace();
            mw2.o(th, "ofm", "gpj");
            return "";
        }
    }
}
