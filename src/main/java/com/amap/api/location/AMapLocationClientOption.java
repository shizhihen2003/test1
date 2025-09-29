package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d23;

/* loaded from: classes.dex */
public class AMapLocationClientOption implements Parcelable, Cloneable {
    public boolean A;
    public float B;
    public d C;
    public boolean D;
    public String E;
    public long a;
    public long b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public b i;
    public boolean j;
    public boolean m;
    public boolean n;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public long t;
    public long u;
    public e v;
    public boolean w;
    public int x;
    public int y;
    public boolean z;
    public static c F = c.HTTP;
    public static String G = "";
    public static final Parcelable.Creator<AMapLocationClientOption> CREATOR = new a();
    public static boolean H = true;
    public static long I = 30000;

    public class a implements Parcelable.Creator {
        public static AMapLocationClientOption a(Parcel parcel) {
            return new AMapLocationClientOption(parcel);
        }

        public static AMapLocationClientOption[] b(int i) {
            return new AMapLocationClientOption[i];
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

    public enum b {
        Battery_Saving,
        Device_Sensors,
        Hight_Accuracy
    }

    public enum c {
        HTTP(0),
        HTTPS(1);

        public int a;

        c(int i) {
            this.a = i;
        }
    }

    public enum d {
        SignIn,
        Transport,
        Sport
    }

    public enum e {
        DEFAULT,
        ZH,
        EN
    }

    public AMapLocationClientOption() {
        this.a = 2000L;
        this.b = d23.j;
        this.c = false;
        this.d = true;
        this.e = true;
        this.f = true;
        this.g = true;
        this.i = b.Hight_Accuracy;
        this.j = false;
        this.m = false;
        this.n = true;
        this.p = true;
        this.q = false;
        this.r = false;
        this.s = true;
        this.t = 30000L;
        this.u = 30000L;
        this.v = e.DEFAULT;
        this.w = false;
        this.x = 1500;
        this.y = 21600000;
        this.z = false;
        this.A = true;
        this.B = 0.0f;
        this.C = null;
        this.D = false;
        this.E = null;
    }

    public static void E(boolean z) {
    }

    public static void J(c cVar) {
        F = cVar;
    }

    public static void M(boolean z) {
        H = z;
    }

    public static void N(long j) {
        I = j;
    }

    public static String d() {
        return G;
    }

    public static boolean q() {
        return false;
    }

    public static boolean z() {
        return H;
    }

    public boolean A() {
        return this.A;
    }

    public boolean B() {
        return this.r;
    }

    public boolean C() {
        return this.f;
    }

    public boolean D() {
        return this.s;
    }

    public AMapLocationClientOption F(long j) {
        this.b = j;
        return this;
    }

    public AMapLocationClientOption G(long j) {
        if (j <= 800) {
            j = 800;
        }
        this.a = j;
        return this;
    }

    public AMapLocationClientOption H(boolean z) {
        this.p = z;
        return this;
    }

    public AMapLocationClientOption I(b bVar) {
        this.i = bVar;
        return this;
    }

    public AMapLocationClientOption K(boolean z) {
        this.e = z;
        return this;
    }

    public AMapLocationClientOption L(boolean z) {
        this.c = z;
        return this;
    }

    public final AMapLocationClientOption b(AMapLocationClientOption aMapLocationClientOption) {
        this.a = aMapLocationClientOption.a;
        this.c = aMapLocationClientOption.c;
        this.i = aMapLocationClientOption.i;
        this.d = aMapLocationClientOption.d;
        this.j = aMapLocationClientOption.j;
        this.m = aMapLocationClientOption.m;
        this.z = aMapLocationClientOption.z;
        this.e = aMapLocationClientOption.e;
        this.f = aMapLocationClientOption.f;
        this.b = aMapLocationClientOption.b;
        this.n = aMapLocationClientOption.n;
        this.p = aMapLocationClientOption.p;
        this.q = aMapLocationClientOption.q;
        this.r = aMapLocationClientOption.B();
        this.s = aMapLocationClientOption.D();
        this.t = aMapLocationClientOption.t;
        J(aMapLocationClientOption.o());
        this.v = aMapLocationClientOption.v;
        E(q());
        this.B = aMapLocationClientOption.B;
        this.C = aMapLocationClientOption.C;
        M(z());
        N(aMapLocationClientOption.p());
        this.u = aMapLocationClientOption.u;
        this.y = aMapLocationClientOption.g();
        this.w = aMapLocationClientOption.e();
        this.x = aMapLocationClientOption.f();
        this.A = aMapLocationClientOption.A();
        return this;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AMapLocationClientOption clone() {
        try {
            super.clone();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new AMapLocationClientOption().b(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        return this.w;
    }

    public int f() {
        return this.x;
    }

    public int g() {
        return this.y;
    }

    public float h() {
        return this.B;
    }

    public e i() {
        return this.v;
    }

    public long j() {
        return this.u;
    }

    public long k() {
        return this.b;
    }

    public long l() {
        return this.a;
    }

    public long m() {
        return this.t;
    }

    public b n() {
        return this.i;
    }

    public c o() {
        return F;
    }

    public long p() {
        return I;
    }

    public boolean r() {
        return this.m;
    }

    public boolean s() {
        return this.j;
    }

    public boolean t() {
        return this.p;
    }

    public String toString() {
        return "interval:" + String.valueOf(this.a) + "#isOnceLocation:" + String.valueOf(this.c) + "#locationMode:" + String.valueOf(this.i) + "#locationProtocol:" + String.valueOf(F) + "#isMockEnable:" + String.valueOf(this.d) + "#isKillProcess:" + String.valueOf(this.j) + "#isGpsFirst:" + String.valueOf(this.m) + "#isBeidouFirst:" + String.valueOf(this.z) + "#isSelfStartServiceEnable:" + String.valueOf(this.A) + "#isNeedAddress:" + String.valueOf(this.e) + "#isWifiActiveScan:" + String.valueOf(this.f) + "#wifiScan:" + String.valueOf(this.s) + "#httpTimeOut:" + String.valueOf(this.b) + "#isLocationCacheEnable:" + String.valueOf(this.p) + "#isOnceLocationLatest:" + String.valueOf(this.q) + "#sensorEnable:" + String.valueOf(this.r) + "#geoLanguage:" + String.valueOf(this.v) + "#locationPurpose:" + String.valueOf(this.C) + "#callback:" + String.valueOf(this.w) + "#time:" + String.valueOf(this.x) + "#";
    }

    public boolean u() {
        return this.d;
    }

    public boolean v() {
        return this.e;
    }

    public boolean w() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        b bVar = this.i;
        parcel.writeInt(bVar == null ? -1 : bVar.ordinal());
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.z ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.t);
        parcel.writeInt(F == null ? -1 : o().ordinal());
        e eVar = this.v;
        parcel.writeInt(eVar == null ? -1 : eVar.ordinal());
        parcel.writeFloat(this.B);
        d dVar = this.C;
        parcel.writeInt(dVar != null ? dVar.ordinal() : -1);
        parcel.writeInt(H ? 1 : 0);
        parcel.writeLong(this.u);
    }

    public boolean x() {
        return this.c;
    }

    public boolean y() {
        return this.q;
    }

    public AMapLocationClientOption(Parcel parcel) {
        this.a = 2000L;
        this.b = d23.j;
        this.c = false;
        this.d = true;
        this.e = true;
        this.f = true;
        this.g = true;
        b bVar = b.Hight_Accuracy;
        this.i = bVar;
        this.j = false;
        this.m = false;
        this.n = true;
        this.p = true;
        this.q = false;
        this.r = false;
        this.s = true;
        this.t = 30000L;
        this.u = 30000L;
        e eVar = e.DEFAULT;
        this.v = eVar;
        this.w = false;
        this.x = 1500;
        this.y = 21600000;
        this.z = false;
        this.A = true;
        this.B = 0.0f;
        this.C = null;
        this.D = false;
        this.E = null;
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readByte() != 0;
        this.d = parcel.readByte() != 0;
        this.e = parcel.readByte() != 0;
        this.f = parcel.readByte() != 0;
        this.g = parcel.readByte() != 0;
        int i = parcel.readInt();
        this.i = i != -1 ? b.values()[i] : bVar;
        this.j = parcel.readByte() != 0;
        this.m = parcel.readByte() != 0;
        this.z = parcel.readByte() != 0;
        this.A = parcel.readByte() != 0;
        this.n = parcel.readByte() != 0;
        this.p = parcel.readByte() != 0;
        this.q = parcel.readByte() != 0;
        this.r = parcel.readByte() != 0;
        this.s = parcel.readByte() != 0;
        this.t = parcel.readLong();
        int i2 = parcel.readInt();
        F = i2 == -1 ? c.HTTP : c.values()[i2];
        int i3 = parcel.readInt();
        this.v = i3 != -1 ? e.values()[i3] : eVar;
        this.B = parcel.readFloat();
        int i4 = parcel.readInt();
        this.C = i4 != -1 ? d.values()[i4] : null;
        H = parcel.readByte() != 0;
        this.u = parcel.readLong();
    }
}
