package com.autonavi.amap.mapcore2d;

import android.location.Location;
import defpackage.o33;

/* loaded from: classes.dex */
public class Inner_3dMap_location extends Location implements Cloneable {
    public String A;
    public String B;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String i;
    public String j;
    public String m;
    public String n;
    public boolean p;
    public int q;
    public String r;
    public String s;
    public int t;
    public double u;
    public double v;
    public int w;
    public String x;
    public int y;
    public String z;

    public Inner_3dMap_location(Location location) {
        super(location);
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.i = "";
        this.j = "";
        this.m = "";
        this.n = "";
        this.p = true;
        this.q = 0;
        this.r = "success";
        this.s = "";
        this.t = 0;
        this.u = 0.0d;
        this.v = 0.0d;
        this.w = 0;
        this.x = "";
        this.y = -1;
        this.z = "";
        this.A = "";
        this.B = "";
        this.u = location.getLatitude();
        this.v = location.getLongitude();
    }

    public void A(String str) {
        this.c = str;
    }

    public void B(int i) {
        if (this.q != 0) {
            return;
        }
        this.r = o33.p(i);
        this.q = i;
    }

    public void C(String str) {
        this.r = str;
    }

    public void D(String str) {
        this.A = str;
    }

    public void E(int i) {
        this.y = i;
    }

    public void F(String str) {
        this.s = str;
    }

    public void G(int i) {
        this.t = i;
    }

    public void H(String str) {
        this.n = str;
    }

    public void I(boolean z) {
        this.p = z;
    }

    public void J(String str) {
        this.g = str;
    }

    public void K(String str) {
        this.a = str;
    }

    public void L(String str) {
        this.j = str;
    }

    public void M(int i) {
        this.w = i;
    }

    public void N(String str) {
        this.m = str;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Inner_3dMap_location clone() {
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location(this);
        inner_3dMap_location.K(this.a);
        inner_3dMap_location.x(this.b);
        inner_3dMap_location.A(this.c);
        inner_3dMap_location.y(this.d);
        inner_3dMap_location.t(this.e);
        inner_3dMap_location.u(this.f);
        inner_3dMap_location.J(this.g);
        inner_3dMap_location.z(this.i);
        inner_3dMap_location.L(this.j);
        inner_3dMap_location.N(this.m);
        inner_3dMap_location.H(this.n);
        inner_3dMap_location.I(this.p);
        inner_3dMap_location.B(this.q);
        inner_3dMap_location.C(this.r);
        inner_3dMap_location.F(this.s);
        inner_3dMap_location.G(this.t);
        inner_3dMap_location.setLatitude(this.u);
        inner_3dMap_location.setLongitude(this.v);
        inner_3dMap_location.M(this.w);
        inner_3dMap_location.v(this.x);
        inner_3dMap_location.w(this.z);
        inner_3dMap_location.D(this.A);
        inner_3dMap_location.E(this.y);
        inner_3dMap_location.setExtras(getExtras());
        return inner_3dMap_location;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.x;
    }

    public String f() {
        return this.z;
    }

    public String g() {
        return this.b;
    }

    @Override // android.location.Location
    public float getAccuracy() {
        return super.getAccuracy();
    }

    @Override // android.location.Location
    public double getAltitude() {
        return super.getAltitude();
    }

    @Override // android.location.Location
    public float getBearing() {
        return super.getBearing();
    }

    @Override // android.location.Location
    public double getLatitude() {
        return this.u;
    }

    @Override // android.location.Location
    public double getLongitude() {
        return this.v;
    }

    @Override // android.location.Location
    public String getProvider() {
        return super.getProvider();
    }

    @Override // android.location.Location
    public float getSpeed() {
        return super.getSpeed();
    }

    public String h() {
        return this.d;
    }

    public String i() {
        return this.i;
    }

    public String j() {
        return this.c;
    }

    public int k() {
        return this.q;
    }

    public String l() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.r);
        if (this.q != 0) {
            sb.append(" 请到http://lbs.amap.com/api/android-location-sdk/guide/utilities/errorcode/查看错误码说明");
            sb.append(",错误详细信息:" + this.s);
        }
        String string = sb.toString();
        this.r = string;
        return string;
    }

    public String m() {
        return this.A;
    }

    public String n() {
        return this.s;
    }

    public int o() {
        return this.t;
    }

    public String p() {
        return this.g;
    }

    public String q() {
        return this.a;
    }

    public String r() {
        return this.m;
    }

    public String s() {
        return this.n;
    }

    @Override // android.location.Location
    public void setLatitude(double d) {
        this.u = d;
    }

    @Override // android.location.Location
    public void setLongitude(double d) {
        this.v = d;
    }

    public void t(String str) {
        this.e = str;
    }

    @Override // android.location.Location
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("latitude=" + this.u + "#");
            stringBuffer.append("longitude=" + this.v + "#");
            stringBuffer.append("province=" + this.a + "#");
            stringBuffer.append("city=" + this.b + "#");
            stringBuffer.append("district=" + this.c + "#");
            stringBuffer.append("cityCode=" + this.d + "#");
            stringBuffer.append("adCode=" + this.e + "#");
            stringBuffer.append("address=" + this.f + "#");
            stringBuffer.append("country=" + this.i + "#");
            stringBuffer.append("road=" + this.j + "#");
            stringBuffer.append("poiName=" + this.g + "#");
            stringBuffer.append("street=" + this.m + "#");
            stringBuffer.append("streetNum=" + this.n + "#");
            stringBuffer.append("aoiName=" + this.x + "#");
            stringBuffer.append("poiid=" + this.z + "#");
            stringBuffer.append("floor=" + this.A + "#");
            stringBuffer.append("errorCode=" + this.q + "#");
            stringBuffer.append("errorInfo=" + this.r + "#");
            stringBuffer.append("locationDetail=" + this.s + "#");
            StringBuilder sb = new StringBuilder("locationType=");
            sb.append(this.t);
            stringBuffer.append(sb.toString());
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    public void u(String str) {
        this.f = str;
    }

    public void v(String str) {
        this.x = str;
    }

    public void w(String str) {
        this.z = str;
    }

    public void x(String str) {
        this.b = str;
    }

    public void y(String str) {
        this.d = str;
    }

    public void z(String str) {
        this.i = str;
    }

    public Inner_3dMap_location(String str) {
        super(str);
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.i = "";
        this.j = "";
        this.m = "";
        this.n = "";
        this.p = true;
        this.q = 0;
        this.r = "success";
        this.s = "";
        this.t = 0;
        this.u = 0.0d;
        this.v = 0.0d;
        this.w = 0;
        this.x = "";
        this.y = -1;
        this.z = "";
        this.A = "";
        this.B = "";
    }
}
