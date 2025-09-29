package com.amap.api.col.p0002sl;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import defpackage.d23;
import defpackage.l23;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class lf extends AMapLocation {
    public String N;
    public String O;
    public String P;
    public int Q;
    public String R;
    public int S;
    public String T;
    public JSONObject U;
    public String V;
    public boolean W;
    public String X;
    public String Y;
    public String Z;

    public lf(String str) {
        super(str);
        this.N = "";
        this.O = null;
        this.P = "";
        this.R = "";
        this.S = 0;
        this.T = "new";
        this.U = null;
        this.V = "";
        this.W = true;
        this.X = String.valueOf(AMapLocationClientOption.e.DEFAULT);
        this.Y = "";
        this.Z = null;
    }

    @Override // com.amap.api.location.AMapLocation
    public final JSONObject B0(int i) {
        try {
            JSONObject jSONObjectB0 = super.B0(i);
            if (i == 1) {
                jSONObjectB0.put("retype", this.R);
                jSONObjectB0.put("cens", this.Y);
                jSONObjectB0.put("coord", this.Q);
                jSONObjectB0.put("mcell", this.V);
                jSONObjectB0.put("desc", this.N);
                jSONObjectB0.put("address", v());
                if (this.U != null && l23.t(jSONObjectB0, "offpct")) {
                    jSONObjectB0.put("offpct", this.U.getString("offpct"));
                }
            } else if (i != 2 && i != 3) {
                return jSONObjectB0;
            }
            jSONObjectB0.put("type", this.T);
            jSONObjectB0.put("isReversegeo", this.W);
            jSONObjectB0.put("geoLanguage", this.X);
            return jSONObjectB0;
        } catch (Throwable th) {
            d23.h(th, "AmapLoc", "toStr");
            return null;
        }
    }

    @Override // com.amap.api.location.AMapLocation
    public final String C0() {
        return D0(1);
    }

    @Override // com.amap.api.location.AMapLocation
    public final String D0(int i) {
        JSONObject jSONObjectB0;
        try {
            jSONObjectB0 = B0(i);
            jSONObjectB0.put("nb", this.Z);
        } catch (Throwable th) {
            d23.h(th, "AMapLocation", "toStr part2");
            jSONObjectB0 = null;
        }
        if (jSONObjectB0 == null) {
            return null;
        }
        return jSONObjectB0.toString();
    }

    public final String E0() {
        return this.O;
    }

    public final void F0(int i) {
        this.S = i;
    }

    public final void G0(String str) {
        this.O = str;
    }

    public final void H0(JSONObject jSONObject) {
        this.U = jSONObject;
    }

    public final void I0(boolean z) {
        this.W = z;
    }

    public final String J0() {
        return this.P;
    }

    public final void K0(String str) {
        this.P = str;
    }

    public final void L0(JSONObject jSONObject) {
        try {
            d23.f(this, jSONObject);
            R0(jSONObject.optString("type", this.T));
            P0(jSONObject.optString("retype", this.R));
            b1(jSONObject.optString("cens", this.Y));
            V0(jSONObject.optString("desc", this.N));
            N0(jSONObject.optString("coord", String.valueOf(this.Q)));
            Y0(jSONObject.optString("mcell", this.V));
            I0(jSONObject.optBoolean("isReversegeo", this.W));
            T0(jSONObject.optString("geoLanguage", this.X));
            if (l23.t(jSONObject, "poiid")) {
                d0(jSONObject.optString("poiid"));
            }
            if (l23.t(jSONObject, "pid")) {
                d0(jSONObject.optString("pid"));
            }
            if (l23.t(jSONObject, "floor")) {
                o0(jSONObject.optString("floor"));
            }
            if (l23.t(jSONObject, "flr")) {
                o0(jSONObject.optString("flr"));
            }
        } catch (Throwable th) {
            d23.h(th, "AmapLoc", "AmapLoc");
        }
    }

    public final int M0() {
        return this.Q;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N0(java.lang.String r2) {
        /*
            r1 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L1e
            java.lang.String r0 = "0"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L12
            r2 = 0
            r1.Q = r2
            goto L21
        L12:
            java.lang.String r0 = "1"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L1e
            r2 = 1
            r1.Q = r2
            goto L21
        L1e:
            r2 = -1
            r1.Q = r2
        L21:
            int r2 = r1.Q
            if (r2 != 0) goto L2b
            java.lang.String r2 = "WGS84"
            super.h0(r2)
            return
        L2b:
            java.lang.String r2 = "GCJ02"
            super.h0(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0002sl.lf.N0(java.lang.String):void");
    }

    public final String O0() {
        return this.R;
    }

    public final void P0(String str) {
        this.R = str;
    }

    public final String Q0() {
        return this.T;
    }

    public final void R0(String str) {
        this.T = str;
    }

    public final JSONObject S0() {
        return this.U;
    }

    public final void T0(String str) {
        this.X = str;
    }

    public final String U0() {
        return this.V;
    }

    public final void V0(String str) {
        this.N = str;
    }

    public final lf W0() {
        String strU0 = U0();
        if (TextUtils.isEmpty(strU0)) {
            return null;
        }
        String[] strArrSplit = strU0.split(",");
        if (strArrSplit.length != 3) {
            return null;
        }
        lf lfVar = new lf("");
        lfVar.setProvider(getProvider());
        lfVar.setLongitude(l23.I(strArrSplit[0]));
        lfVar.setLatitude(l23.I(strArrSplit[1]));
        lfVar.setAccuracy(l23.N(strArrSplit[2]));
        lfVar.f0(z());
        lfVar.a0(u());
        lfVar.i0(B());
        lfVar.w0(K());
        lfVar.e0(y());
        lfVar.setTime(getTime());
        lfVar.R0(Q0());
        lfVar.N0(String.valueOf(M0()));
        if (l23.p(lfVar)) {
            return lfVar;
        }
        return null;
    }

    public final void X0(String str) {
        this.Z = str;
    }

    public final void Y0(String str) {
        this.V = str;
    }

    public final boolean Z0() {
        return this.W;
    }

    public final String a1() {
        return this.X;
    }

    public final void b1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split("\\*");
        int length = strArrSplit.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String str2 = strArrSplit[i];
            if (!TextUtils.isEmpty(str2)) {
                String[] strArrSplit2 = str2.split(",");
                setLongitude(l23.I(strArrSplit2[0]));
                setLatitude(l23.I(strArrSplit2[1]));
                setAccuracy(l23.R(strArrSplit2[2]));
                break;
            }
            i++;
        }
        this.Y = str;
    }

    public final String c1() {
        return this.Z;
    }

    public final int d1() {
        return this.S;
    }
}
