package com.amap.api.col.p0002sl;

import android.text.TextUtils;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import defpackage.k33;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class mt extends Inner_3dMap_location {
    public String C;
    public String D;
    public int E;
    public String F;
    public String G;
    public JSONObject H;
    public String I;
    public boolean J;
    public String K;
    public long L;
    public String M;

    public mt(String str) {
        super(str);
        this.C = null;
        this.D = "";
        this.F = "";
        this.G = "new";
        this.H = null;
        this.I = "";
        this.J = true;
        this.K = "";
        this.L = 0L;
        this.M = null;
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_location
    public final void D(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.replace("F", "");
            try {
                Integer.parseInt(str);
            } catch (Throwable th) {
                k33.b(th, "MapLocationModel", "setFloor");
                str = null;
            }
        }
        this.A = str;
    }

    public final String O() {
        return this.C;
    }

    public final void P(String str) {
        this.C = str;
    }

    public final String Q() {
        return this.D;
    }

    public final void R(String str) {
        this.D = str;
    }

    public final int S() {
        return this.E;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T(java.lang.String r3) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L2d
            java.lang.String r0 = r2.getProvider()
            java.lang.String r1 = "gps"
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 == 0) goto L16
            r2.E = r1
            return
        L16:
            java.lang.String r0 = "0"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L21
            r2.E = r1
            return
        L21:
            java.lang.String r0 = "1"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L2d
            r3 = 1
        L2a:
            r2.E = r3
            return
        L2d:
            r3 = -1
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0002sl.mt.T(java.lang.String):void");
    }

    public final String U() {
        return this.F;
    }

    public final void V(String str) {
        this.F = str;
    }

    public final JSONObject W() {
        return this.H;
    }

    public final void X(String str) {
        this.B = str;
    }
}
