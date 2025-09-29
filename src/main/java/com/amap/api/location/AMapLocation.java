package com.amap.api.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.hyphenate.chat.MessageEncoder;
import defpackage.d23;
import defpackage.l23;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AMapLocation extends Location implements Parcelable, Cloneable {
    public static final Parcelable.Creator<AMapLocation> CREATOR = new a();
    public String A;
    public int B;
    public String C;
    public int D;
    public boolean E;
    public String F;
    public boolean G;
    public String H;
    public String I;
    public com.amap.api.location.a J;
    public String K;
    public int L;
    public int M;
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
    public double w;
    public float x;
    public float y;
    public Bundle z;

    public class a implements Parcelable.Creator {
        public static AMapLocation a(Parcel parcel) {
            AMapLocation aMapLocation = new AMapLocation((Location) Location.CREATOR.createFromParcel(parcel));
            aMapLocation.e = parcel.readString();
            aMapLocation.f = parcel.readString();
            aMapLocation.C = parcel.readString();
            aMapLocation.H = parcel.readString();
            aMapLocation.b = parcel.readString();
            aMapLocation.d = parcel.readString();
            aMapLocation.i = parcel.readString();
            aMapLocation.c = parcel.readString();
            aMapLocation.q = parcel.readInt();
            aMapLocation.r = parcel.readString();
            aMapLocation.I = parcel.readString();
            aMapLocation.G = parcel.readInt() != 0;
            aMapLocation.p = parcel.readInt() != 0;
            aMapLocation.u = parcel.readDouble();
            aMapLocation.s = parcel.readString();
            aMapLocation.t = parcel.readInt();
            aMapLocation.v = parcel.readDouble();
            aMapLocation.E = parcel.readInt() != 0;
            aMapLocation.n = parcel.readString();
            aMapLocation.g = parcel.readString();
            aMapLocation.a = parcel.readString();
            aMapLocation.j = parcel.readString();
            aMapLocation.B = parcel.readInt();
            aMapLocation.D = parcel.readInt();
            aMapLocation.m = parcel.readString();
            aMapLocation.F = parcel.readString();
            aMapLocation.K = parcel.readString();
            aMapLocation.L = parcel.readInt();
            aMapLocation.M = parcel.readInt();
            return aMapLocation;
        }

        public static AMapLocation[] b(int i) {
            return new AMapLocation[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i) {
            return b(i);
        }
    }

    public AMapLocation(String str) {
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
        this.w = 0.0d;
        this.x = 0.0f;
        this.y = 0.0f;
        this.z = null;
        this.B = 0;
        this.C = "";
        this.D = -1;
        this.E = false;
        this.F = "";
        this.G = false;
        this.H = "";
        this.I = "";
        this.J = new com.amap.api.location.a();
        this.K = "GCJ02";
        this.L = 1;
        this.A = str;
    }

    public String A() {
        return this.K;
    }

    public void A0(int i) {
        this.L = i;
    }

    public String B() {
        return this.i;
    }

    public JSONObject B0(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return jSONObject;
                    }
                }
                jSONObject.put("provider", getProvider());
                jSONObject.put("lon", getLongitude());
                jSONObject.put(MessageEncoder.ATTR_LATITUDE, getLatitude());
                jSONObject.put("accuracy", getAccuracy());
                jSONObject.put("isOffset", this.p);
                jSONObject.put("isFixLastLocation", this.G);
                jSONObject.put("coordType", this.K);
                return jSONObject;
            }
            try {
                jSONObject.put("altitude", getAltitude());
                jSONObject.put("speed", getSpeed());
                jSONObject.put("bearing", getBearing());
            } catch (Throwable unused) {
            }
            jSONObject.put("citycode", this.d);
            jSONObject.put("adcode", this.e);
            jSONObject.put("country", this.i);
            jSONObject.put("province", this.a);
            jSONObject.put("city", this.b);
            jSONObject.put("district", this.c);
            jSONObject.put("road", this.j);
            jSONObject.put("street", this.m);
            jSONObject.put("number", this.n);
            jSONObject.put("poiname", this.g);
            jSONObject.put("errorCode", this.q);
            jSONObject.put("errorInfo", this.r);
            jSONObject.put("locationType", this.t);
            jSONObject.put("locationDetail", this.s);
            jSONObject.put("aoiname", this.C);
            jSONObject.put("address", this.f);
            jSONObject.put("poiid", this.H);
            jSONObject.put("floor", this.I);
            jSONObject.put("description", this.F);
            jSONObject.put("time", getTime());
            jSONObject.put("provider", getProvider());
            jSONObject.put("lon", getLongitude());
            jSONObject.put(MessageEncoder.ATTR_LATITUDE, getLatitude());
            jSONObject.put("accuracy", getAccuracy());
            jSONObject.put("isOffset", this.p);
            jSONObject.put("isFixLastLocation", this.G);
            jSONObject.put("coordType", this.K);
            return jSONObject;
        } catch (Throwable th) {
            d23.h(th, "AmapLoc", "toStr");
            return null;
        }
    }

    public String C() {
        return this.F;
    }

    public String C0() {
        return D0(1);
    }

    public String D() {
        return this.c;
    }

    public String D0(int i) {
        JSONObject jSONObjectB0;
        try {
            jSONObjectB0 = B0(i);
        } catch (Throwable th) {
            d23.h(th, "AMapLocation", "toStr part2");
            jSONObjectB0 = null;
        }
        if (jSONObjectB0 == null) {
            return null;
        }
        return jSONObjectB0.toString();
    }

    public int E() {
        return this.q;
    }

    public String F() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.r);
        if (this.q != 0) {
            sb.append(" 请到http://lbs.amap.com/api/android-location-sdk/guide/utilities/errorcode/查看错误码说明");
            sb.append(",错误详细信息:" + this.s);
        }
        return sb.toString();
    }

    public String G() {
        return this.I;
    }

    public String H() {
        return this.s;
    }

    public int I() {
        return this.t;
    }

    public String J() {
        return this.g;
    }

    public String K() {
        return this.a;
    }

    public String L() {
        return this.j;
    }

    public int M() {
        return this.B;
    }

    public String N() {
        return this.m;
    }

    public String O() {
        return this.n;
    }

    public boolean R() {
        return this.G;
    }

    public boolean S() {
        return this.p;
    }

    public void a0(String str) {
        this.e = str;
    }

    public void b0(String str) {
        this.f = str;
    }

    public void c0(String str) {
        this.C = str;
    }

    public void d0(String str) {
        this.H = str;
    }

    @Override // android.location.Location, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e0(String str) {
        this.b = str;
    }

    public void f0(String str) {
        this.d = str;
    }

    public void g0(int i) {
        this.M = i;
    }

    @Override // android.location.Location
    public float getAccuracy() {
        return super.getAccuracy();
    }

    @Override // android.location.Location
    public double getAltitude() {
        return this.w;
    }

    @Override // android.location.Location
    public float getBearing() {
        return this.y;
    }

    @Override // android.location.Location
    public Bundle getExtras() {
        return this.z;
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
        return this.A;
    }

    @Override // android.location.Location
    public float getSpeed() {
        return this.x;
    }

    public void h0(String str) {
        this.K = str;
    }

    public void i0(String str) {
        this.i = str;
    }

    @Override // android.location.Location
    public boolean isMock() {
        return this.E;
    }

    public void j0(String str) {
        this.F = str;
    }

    public void k0(String str) {
        this.c = str;
    }

    public void l0(int i) {
        if (this.q != 0) {
            return;
        }
        this.r = l23.h(i);
        this.q = i;
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public AMapLocation clone() {
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        AMapLocation aMapLocation = new AMapLocation(this);
        try {
            aMapLocation.setLatitude(this.u);
            aMapLocation.setLongitude(this.v);
            aMapLocation.a0(this.e);
            aMapLocation.b0(this.f);
            aMapLocation.c0(this.C);
            aMapLocation.d0(this.H);
            aMapLocation.e0(this.b);
            aMapLocation.f0(this.d);
            aMapLocation.i0(this.i);
            aMapLocation.k0(this.c);
            aMapLocation.l0(this.q);
            aMapLocation.m0(this.r);
            aMapLocation.o0(this.I);
            aMapLocation.n0(this.G);
            aMapLocation.u0(this.p);
            aMapLocation.q0(this.s);
            aMapLocation.s0(this.t);
            aMapLocation.setMock(this.E);
            aMapLocation.t0(this.n);
            aMapLocation.v0(this.g);
            aMapLocation.w0(this.a);
            aMapLocation.x0(this.j);
            aMapLocation.y0(this.B);
            aMapLocation.p0(this.D);
            aMapLocation.z0(this.m);
            aMapLocation.j0(this.F);
            aMapLocation.setExtras(getExtras());
            com.amap.api.location.a aVar = this.J;
            if (aVar != null) {
                aMapLocation.r0(aVar.clone());
            }
            aMapLocation.h0(this.K);
            aMapLocation.A0(this.L);
            aMapLocation.g0(this.M);
        } catch (Throwable th) {
            d23.h(th, "AMapLocation", "clone");
        }
        return aMapLocation;
    }

    public void m0(String str) {
        this.r = str;
    }

    public void n0(boolean z) {
        this.G = z;
    }

    public void o0(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.replace("F", "");
            try {
                Integer.parseInt(str);
            } catch (Throwable th) {
                d23.h(th, "AmapLoc", "setFloor");
                str = null;
            }
        }
        this.I = str;
    }

    public void p0(int i) {
        this.D = i;
    }

    public void q0(String str) {
        this.s = str;
    }

    public void r0(com.amap.api.location.a aVar) {
        if (aVar == null) {
            return;
        }
        this.J = aVar;
    }

    public void s0(int i) {
        this.t = i;
    }

    @Override // android.location.Location
    public void setAltitude(double d) {
        super.setAltitude(d);
        this.w = d;
    }

    @Override // android.location.Location
    public void setBearing(float f) {
        super.setBearing(f);
        while (f < 0.0f) {
            f += 360.0f;
        }
        while (f >= 360.0f) {
            f -= 360.0f;
        }
        this.y = f;
    }

    @Override // android.location.Location
    public void setExtras(Bundle bundle) {
        super.setExtras(bundle);
        this.z = bundle == null ? null : new Bundle(bundle);
    }

    @Override // android.location.Location
    public void setLatitude(double d) {
        this.u = d;
    }

    @Override // android.location.Location
    public void setLongitude(double d) {
        this.v = d;
    }

    @Override // android.location.Location
    public void setMock(boolean z) {
        this.E = z;
    }

    @Override // android.location.Location
    public void setProvider(String str) {
        super.setProvider(str);
        this.A = str;
    }

    @Override // android.location.Location
    public void setSpeed(float f) {
        super.setSpeed(f);
        this.x = f;
    }

    public void t0(String str) {
        this.n = str;
    }

    @Override // android.location.Location
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("latitude=" + this.u + "#");
            stringBuffer.append("longitude=" + this.v + "#");
            stringBuffer.append("province=" + this.a + "#");
            stringBuffer.append("coordType=" + this.K + "#");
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
            stringBuffer.append("aoiName=" + this.C + "#");
            stringBuffer.append("poiid=" + this.H + "#");
            stringBuffer.append("floor=" + this.I + "#");
            stringBuffer.append("errorCode=" + this.q + "#");
            stringBuffer.append("errorInfo=" + this.r + "#");
            stringBuffer.append("locationDetail=" + this.s + "#");
            stringBuffer.append("description=" + this.F + "#");
            stringBuffer.append("locationType=" + this.t + "#");
            StringBuilder sb = new StringBuilder("conScenario=");
            sb.append(this.M);
            stringBuffer.append(sb.toString());
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    public String u() {
        return this.e;
    }

    public void u0(boolean z) {
        this.p = z;
    }

    public String v() {
        return this.f;
    }

    public void v0(String str) {
        this.g = str;
    }

    public String w() {
        return this.C;
    }

    public void w0(String str) {
        this.a = str;
    }

    @Override // android.location.Location, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.e);
            parcel.writeString(this.f);
            parcel.writeString(this.C);
            parcel.writeString(this.H);
            parcel.writeString(this.b);
            parcel.writeString(this.d);
            parcel.writeString(this.i);
            parcel.writeString(this.c);
            parcel.writeInt(this.q);
            parcel.writeString(this.r);
            parcel.writeString(this.I);
            parcel.writeInt(this.G ? 1 : 0);
            parcel.writeInt(this.p ? 1 : 0);
            parcel.writeDouble(this.u);
            parcel.writeString(this.s);
            parcel.writeInt(this.t);
            parcel.writeDouble(this.v);
            parcel.writeInt(this.E ? 1 : 0);
            parcel.writeString(this.n);
            parcel.writeString(this.g);
            parcel.writeString(this.a);
            parcel.writeString(this.j);
            parcel.writeInt(this.B);
            parcel.writeInt(this.D);
            parcel.writeString(this.m);
            parcel.writeString(this.F);
            parcel.writeString(this.K);
            parcel.writeInt(this.L);
            parcel.writeInt(this.M);
        } catch (Throwable th) {
            d23.h(th, "AMapLocation", "writeToParcel");
        }
    }

    public String x() {
        return this.H;
    }

    public void x0(String str) {
        this.j = str;
    }

    public String y() {
        return this.b;
    }

    public void y0(int i) {
        this.B = i;
    }

    public String z() {
        return this.d;
    }

    public void z0(String str) {
        this.m = str;
    }

    public AMapLocation(Location location) {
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
        this.w = 0.0d;
        this.x = 0.0f;
        this.y = 0.0f;
        this.z = null;
        this.B = 0;
        this.C = "";
        this.D = -1;
        this.E = false;
        this.F = "";
        this.G = false;
        this.H = "";
        this.I = "";
        this.J = new com.amap.api.location.a();
        this.K = "GCJ02";
        this.L = 1;
        this.u = location.getLatitude();
        this.v = location.getLongitude();
        this.w = location.getAltitude();
        this.y = location.getBearing();
        this.x = location.getSpeed();
        this.A = location.getProvider();
        this.z = location.getExtras() != null ? new Bundle(location.getExtras()) : null;
    }
}
