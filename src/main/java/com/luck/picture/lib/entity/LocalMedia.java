package com.luck.picture.lib.entity;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.aa1;
import defpackage.il1;
import defpackage.ol1;
import defpackage.t91;
import defpackage.yf1;
import java.io.File;

/* loaded from: classes2.dex */
public class LocalMedia implements Parcelable {
    public static final Parcelable.Creator<LocalMedia> CREATOR = new a();
    public static yf1 O;
    public int A;
    public int B;
    public float C;
    public long D;
    public boolean E;
    public String F;
    public String G;
    public long H;
    public long I;
    public String J;
    public boolean K;
    public boolean L;
    public boolean M;
    public LocalMedia N;
    public long a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String i;
    public String j;
    public long m;
    public boolean n;
    public boolean p;
    public int q;
    public int r;
    public String s;
    public int t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public int z;

    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocalMedia createFromParcel(Parcel parcel) {
            return new LocalMedia(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalMedia[] newArray(int i) {
            return new LocalMedia[i];
        }
    }

    public LocalMedia() {
        this.H = -1L;
    }

    public static LocalMedia L() {
        if (O == null) {
            O = new yf1();
        }
        LocalMedia localMedia = (LocalMedia) O.a();
        return localMedia == null ? b() : localMedia;
    }

    public static LocalMedia b() {
        return new LocalMedia();
    }

    public static void c() {
        yf1 yf1Var = O;
        if (yf1Var != null) {
            yf1Var.b();
            O = null;
        }
    }

    public static LocalMedia d(Context context, String str) {
        LocalMedia localMediaB = b();
        File file = ol1.d(str) ? new File(il1.i(context, Uri.parse(str))) : new File(str);
        localMediaB.o0(str);
        localMediaB.q0(file.getAbsolutePath());
        localMediaB.e0(file.getName());
        localMediaB.n0(aa1.c(file.getAbsolutePath()));
        localMediaB.j0(aa1.i(file.getAbsolutePath()));
        localMediaB.s0(file.length());
        localMediaB.b0(file.lastModified() / 1000);
        String absolutePath = file.getAbsolutePath();
        if (absolutePath.contains("Android/data/") || absolutePath.contains("data/user/")) {
            localMediaB.h0(System.currentTimeMillis());
            localMediaB.N(file.getParentFile() != null ? r1.getName().hashCode() : 0L);
        } else {
            Long[] lArrJ = aa1.j(context, localMediaB.x());
            localMediaB.h0(lArrJ[0].longValue() == 0 ? System.currentTimeMillis() : lArrJ[0].longValue());
            localMediaB.N(lArrJ[1].longValue());
        }
        if (ol1.j(localMediaB.r())) {
            t91 t91VarL = aa1.l(context, str);
            localMediaB.v0(t91VarL.c());
            localMediaB.g0(t91VarL.b());
            localMediaB.c0(t91VarL.a());
        } else if (ol1.e(localMediaB.r())) {
            localMediaB.c0(aa1.d(context, str).a());
        } else {
            t91 t91VarF = aa1.f(context, str);
            localMediaB.v0(t91VarF.c());
            localMediaB.g0(t91VarF.b());
        }
        return localMediaB;
    }

    public String A() {
        return this.g;
    }

    public int B() {
        return this.w;
    }

    public boolean C() {
        return this.n;
    }

    public boolean D() {
        return this.v && !TextUtils.isEmpty(h());
    }

    public boolean E() {
        return this.p && !TextUtils.isEmpty(l());
    }

    public boolean F() {
        return this.M && !TextUtils.isEmpty(l());
    }

    public boolean G() {
        return this.L;
    }

    public boolean H() {
        return this.K;
    }

    public boolean I() {
        return this.E && !TextUtils.isEmpty(t());
    }

    public boolean J() {
        return !TextUtils.isEmpty(y());
    }

    public boolean K() {
        return !TextUtils.isEmpty(A());
    }

    public void M() {
        yf1 yf1Var = O;
        if (yf1Var != null) {
            yf1Var.d(this);
        }
    }

    public void N(long j) {
        this.H = j;
    }

    public void O(boolean z) {
        this.u = z;
    }

    public void P(boolean z) {
        this.n = z;
    }

    public void Q(int i) {
        this.t = i;
    }

    public void R(String str) {
        this.e = str;
    }

    public void S(boolean z) {
        this.v = z;
    }

    public void T(int i) {
        this.z = i;
    }

    public void U(int i) {
        this.y = i;
    }

    public void V(int i) {
        this.A = i;
    }

    public void W(int i) {
        this.B = i;
    }

    public void X(float f) {
        this.C = f;
    }

    public void Y(String str) {
        this.J = str;
    }

    public void Z(boolean z) {
        this.p = z;
    }

    public void a0(String str) {
        this.f = str;
    }

    public void b0(long j) {
        this.I = j;
    }

    public void c0(long j) {
        this.m = j;
    }

    public void d0(boolean z) {
        this.M = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        String strV = v();
        if (E()) {
            strV = l();
        }
        if (D()) {
            strV = h();
        }
        if (J()) {
            strV = y();
        }
        if (I()) {
            strV = t();
        }
        return K() ? A() : strV;
    }

    public void e0(String str) {
        this.F = str;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalMedia)) {
            return false;
        }
        LocalMedia localMedia = (LocalMedia) obj;
        if (!TextUtils.equals(v(), localMedia.v()) && !TextUtils.equals(x(), localMedia.x()) && q() != localMedia.q()) {
            z = false;
        }
        if (!z) {
            localMedia = null;
        }
        this.N = localMedia;
        return z;
    }

    public long f() {
        return this.H;
    }

    public void f0(boolean z) {
        this.L = z;
    }

    public LocalMedia g() {
        return this.N;
    }

    public void g0(int i) {
        this.x = i;
    }

    public String h() {
        return this.e;
    }

    public void h0(long j) {
        this.a = j;
    }

    public int i() {
        return this.z;
    }

    public void i0(boolean z) {
        this.K = z;
    }

    public int j() {
        return this.y;
    }

    public void j0(String str) {
        this.s = str;
    }

    public String k() {
        return this.J;
    }

    public void k0(int i) {
        this.r = i;
    }

    public String l() {
        return this.f;
    }

    public void l0(boolean z) {
        this.E = z;
    }

    public long m() {
        return this.I;
    }

    public void m0(String str) {
        this.d = str;
    }

    public long n() {
        return this.m;
    }

    public void n0(String str) {
        this.G = str;
    }

    public String o() {
        return this.F;
    }

    public void o0(String str) {
        this.b = str;
    }

    public int p() {
        return this.x;
    }

    public void p0(int i) {
        this.q = i;
    }

    public long q() {
        return this.a;
    }

    public void q0(String str) {
        this.c = str;
    }

    public String r() {
        return this.s;
    }

    public void r0(String str) {
        this.j = str;
    }

    public int s() {
        return this.r;
    }

    public void s0(long j) {
        this.D = j;
    }

    public String t() {
        return this.d;
    }

    public void t0(String str) {
        this.i = str;
    }

    public String u() {
        return this.G;
    }

    public void u0(String str) {
        this.g = str;
    }

    public String v() {
        return this.b;
    }

    public void v0(int i) {
        this.w = i;
    }

    public int w() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeLong(this.m);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
        parcel.writeString(this.s);
        parcel.writeInt(this.t);
        parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.v ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeFloat(this.C);
        parcel.writeLong(this.D);
        parcel.writeByte(this.E ? (byte) 1 : (byte) 0);
        parcel.writeString(this.F);
        parcel.writeString(this.G);
        parcel.writeLong(this.H);
        parcel.writeLong(this.I);
        parcel.writeString(this.J);
        parcel.writeByte(this.K ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.L ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.M ? (byte) 1 : (byte) 0);
    }

    public String x() {
        return this.c;
    }

    public String y() {
        return this.j;
    }

    public long z() {
        return this.D;
    }

    public LocalMedia(Parcel parcel) {
        this.H = -1L;
        this.a = parcel.readLong();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.m = parcel.readLong();
        this.n = parcel.readByte() != 0;
        this.p = parcel.readByte() != 0;
        this.q = parcel.readInt();
        this.r = parcel.readInt();
        this.s = parcel.readString();
        this.t = parcel.readInt();
        this.u = parcel.readByte() != 0;
        this.v = parcel.readByte() != 0;
        this.w = parcel.readInt();
        this.x = parcel.readInt();
        this.y = parcel.readInt();
        this.z = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readFloat();
        this.D = parcel.readLong();
        this.E = parcel.readByte() != 0;
        this.F = parcel.readString();
        this.G = parcel.readString();
        this.H = parcel.readLong();
        this.I = parcel.readLong();
        this.J = parcel.readString();
        this.K = parcel.readByte() != 0;
        this.L = parcel.readByte() != 0;
        this.M = parcel.readByte() != 0;
    }
}
