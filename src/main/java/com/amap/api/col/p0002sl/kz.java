package com.amap.api.col.p0002sl;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class kz implements Parcelable {
    public static final Parcelable.Creator<kz> CREATOR = new a();
    public String e;
    public String f;
    public long a = 0;
    public long b = 0;
    public long c = 0;
    public long d = 0;
    public String g = "first";
    public String i = "";
    public String j = "";
    public String m = null;

    public class a implements Parcelable.Creator {
        public static kz a(Parcel parcel) {
            kz kzVar = new kz();
            kzVar.j(parcel.readString());
            kzVar.m(parcel.readString());
            kzVar.o(parcel.readString());
            kzVar.q(parcel.readString());
            kzVar.g(parcel.readString());
            kzVar.i(parcel.readLong());
            kzVar.l(parcel.readLong());
            kzVar.c(parcel.readLong());
            kzVar.f(parcel.readLong());
            kzVar.d(parcel.readString());
            return kzVar;
        }

        public static kz[] b(int i) {
            return new kz[i];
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

    public final long b() {
        long j = this.d;
        long j2 = this.c;
        if (j - j2 <= 0) {
            return 0L;
        }
        return j - j2;
    }

    public final void c(long j) {
        this.c = j;
    }

    public final void d(String str) {
        this.j = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.j;
    }

    public final void f(long j) {
        this.d = j;
    }

    public final void g(String str) {
        this.m = str;
    }

    public final String h() {
        return this.m;
    }

    public final void i(long j) {
        this.a = j;
    }

    public final void j(String str) {
        this.e = str;
    }

    public final String k() {
        return this.e;
    }

    public final void l(long j) {
        this.b = j;
    }

    public final void m(String str) {
        this.f = str;
    }

    public final String n() {
        return this.f;
    }

    public final void o(String str) {
        this.g = str;
    }

    public final String p() {
        return this.g;
    }

    public final void q(String str) {
        this.i = str;
    }

    public final String r() {
        return this.i;
    }

    public final long s() {
        long j = this.b;
        long j2 = this.a;
        if (j <= j2) {
            return 0L;
        }
        return j - j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeString(this.e);
            parcel.writeString(this.f);
            parcel.writeString(this.g);
            parcel.writeString(this.i);
            parcel.writeString(this.m);
            parcel.writeLong(this.a);
            parcel.writeLong(this.b);
            parcel.writeLong(this.c);
            parcel.writeLong(this.d);
            parcel.writeString(this.j);
        } catch (Throwable unused) {
        }
    }
}
