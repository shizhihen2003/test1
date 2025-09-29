package com.amap.api.services.auto;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* loaded from: classes.dex */
public class AutoTSearch$Query implements Parcelable, Cloneable {
    public static final Parcelable.Creator<AutoTSearch$Query> CREATOR = new a();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public int f;
    public int g;
    public boolean i;
    public String j;
    public int m;
    public LatLonPoint n;
    public String p;
    public String q;
    public AutoTSearch$FilterBox r;
    public String s;
    public String t;

    public class a implements Parcelable.Creator {
        public static AutoTSearch$Query a(Parcel parcel) {
            return new AutoTSearch$Query(parcel);
        }

        public static AutoTSearch$Query[] b(int i) {
            return new AutoTSearch$Query[i];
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

    public AutoTSearch$Query() {
        this.i = false;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AutoTSearch$Query clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        AutoTSearch$Query autoTSearch$Query = new AutoTSearch$Query();
        autoTSearch$Query.d(this.a);
        autoTSearch$Query.e(this.b);
        autoTSearch$Query.f(this.c);
        autoTSearch$Query.h(this.d);
        autoTSearch$Query.i(this.e);
        autoTSearch$Query.k(this.f);
        autoTSearch$Query.l(this.g);
        autoTSearch$Query.m(this.i);
        autoTSearch$Query.n(this.j);
        autoTSearch$Query.o(this.m);
        autoTSearch$Query.j(this.n);
        autoTSearch$Query.r(this.p);
        autoTSearch$Query.q(this.q);
        autoTSearch$Query.c(this.s);
        autoTSearch$Query.p(this.t);
        autoTSearch$Query.g(this.r);
        return autoTSearch$Query;
    }

    public void c(String str) {
        this.s = str;
    }

    public void d(String str) {
        this.a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.b = str;
    }

    public void f(String str) {
        this.c = str;
    }

    public void g(AutoTSearch$FilterBox autoTSearch$FilterBox) {
        this.r = autoTSearch$FilterBox;
    }

    public void h(String str) {
        this.d = str;
    }

    public void i(String str) {
        this.e = str;
    }

    public void j(LatLonPoint latLonPoint) {
        this.n = latLonPoint;
    }

    public void k(int i) {
        this.f = i;
    }

    public void l(int i) {
        this.g = i;
    }

    public void m(boolean z) {
        this.i = z;
    }

    public void n(String str) {
        this.j = str;
    }

    public void o(int i) {
        this.m = i;
    }

    public void p(String str) {
        this.t = str;
    }

    public void q(String str) {
        this.q = str;
    }

    public void r(String str) {
        this.p = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeString(this.j);
        parcel.writeInt(this.m);
        parcel.writeParcelable(this.n, i);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeParcelable(this.r, i);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
    }

    public AutoTSearch$Query(Parcel parcel) {
        this.i = false;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.i = parcel.readByte() != 0;
        this.j = parcel.readString();
        this.m = parcel.readInt();
        this.n = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.p = parcel.readString();
        this.q = parcel.readString();
        this.r = (AutoTSearch$FilterBox) parcel.readParcelable(AutoTSearch$FilterBox.class.getClassLoader());
        this.s = parcel.readString();
        this.t = parcel.readString();
    }
}
