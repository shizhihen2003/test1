package defpackage;

import android.content.Context;
import android.os.Build;
import cn.leancloud.ops.BaseOperation;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class pv2 extends uv2 {
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public byte[] v;

    public pv2(Context context) {
        super(context);
    }

    @Override // defpackage.lx2
    public final byte[] u() {
        byte[] bArr = this.v;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(BaseOperation.KEY_HTTP_METHOD, "create");
            jSONObject.put("package_name", yu2.f(this.l));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", "Android");
            jSONObject.put("sdk_version", "4.3.6");
            String strA = qv2.a();
            this.m = strA;
            jSONObject.put("t1", strA);
            String strE = qv2.e();
            this.n = strE;
            jSONObject.put("t2", strE);
            String strH = qv2.h();
            this.o = strH;
            jSONObject.put("t3", strH);
            String strI = qv2.i();
            this.p = strI;
            jSONObject.put("s1", strI);
            String strJ = qv2.j();
            this.q = strJ;
            jSONObject.put("s2", strJ);
            String strK = qv2.k();
            this.r = strK;
            jSONObject.put("s3", strK);
            String strL = qv2.l();
            this.s = strL;
            jSONObject.put("s4", strL);
            jSONObject.put("uuid", qv2.b(this.l));
            jSONObject.put("android_id", bv2.F());
            jSONObject.put("hostname", qv2.m());
            String strC0 = bv2.c0(this.l);
            this.t = strC0;
            jSONObject.put("gaid", strC0);
            String strC = bv2.C(this.l);
            this.u = strC;
            jSONObject.put("oaid", strC);
            this.v = qv2.d(mv2.z(jSONObject.toString().getBytes("utf-8")), mv2.u("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
        } catch (Throwable unused) {
        }
        return this.v;
    }
}
