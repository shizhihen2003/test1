package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.au2;

/* loaded from: classes.dex */
public class RouteSearchV2$BusRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<RouteSearchV2$BusRouteQuery> CREATOR = new a();
    public RouteSearchV2$FromAndTo a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String i;
    public String j;
    public String m;
    public String n;
    public int p;
    public int q;
    public int r;
    public int s;

    public class a implements Parcelable.Creator {
        public static RouteSearchV2$BusRouteQuery a(Parcel parcel) {
            return new RouteSearchV2$BusRouteQuery(parcel);
        }

        public static RouteSearchV2$BusRouteQuery[] b(int i) {
            return new RouteSearchV2$BusRouteQuery[i];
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

    public RouteSearchV2$BusRouteQuery(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo, int i, String str, int i2) {
        this.p = 5;
        this.q = 0;
        this.r = 4;
        this.s = 1;
        this.a = routeSearchV2$FromAndTo;
        this.b = i;
        this.c = str;
        this.g = i2;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RouteSearchV2$BusRouteQuery clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            au2.d(e, "RouteSearchV2", "BusRouteQueryclone");
        }
        RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery = new RouteSearchV2$BusRouteQuery(this.a, this.b, this.c, this.g);
        routeSearchV2$BusRouteQuery.f(this.d);
        routeSearchV2$BusRouteQuery.l(this.s);
        routeSearchV2$BusRouteQuery.g(this.e);
        routeSearchV2$BusRouteQuery.m(this.f);
        routeSearchV2$BusRouteQuery.c(this.m);
        routeSearchV2$BusRouteQuery.d(this.n);
        routeSearchV2$BusRouteQuery.k(this.i);
        routeSearchV2$BusRouteQuery.h(this.j);
        routeSearchV2$BusRouteQuery.i(this.r);
        routeSearchV2$BusRouteQuery.j(this.q);
        routeSearchV2$BusRouteQuery.e(this.p);
        return routeSearchV2$BusRouteQuery;
    }

    public void c(String str) {
        this.m = str;
    }

    public void d(String str) {
        this.n = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(int i) {
        this.p = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery = (RouteSearchV2$BusRouteQuery) obj;
        if (this.b == routeSearchV2$BusRouteQuery.b && this.g == routeSearchV2$BusRouteQuery.g && this.i.equals(routeSearchV2$BusRouteQuery.i) && this.j.equals(routeSearchV2$BusRouteQuery.j) && this.p == routeSearchV2$BusRouteQuery.p && this.q == routeSearchV2$BusRouteQuery.q && this.r == routeSearchV2$BusRouteQuery.r && this.s == routeSearchV2$BusRouteQuery.s && this.a.equals(routeSearchV2$BusRouteQuery.a) && this.c.equals(routeSearchV2$BusRouteQuery.c) && this.d.equals(routeSearchV2$BusRouteQuery.d) && this.e.equals(routeSearchV2$BusRouteQuery.e) && this.f.equals(routeSearchV2$BusRouteQuery.f) && this.m.equals(routeSearchV2$BusRouteQuery.m)) {
            return this.n.equals(routeSearchV2$BusRouteQuery.n);
        }
        return false;
    }

    public void f(String str) {
        this.d = str;
    }

    public void g(String str) {
        this.e = str;
    }

    public void h(String str) {
        this.j = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.p) * 31) + this.q) * 31) + this.r) * 31) + this.s;
    }

    public void i(int i) {
        this.r = i;
    }

    public void j(int i) {
        this.q = i;
    }

    public void k(String str) {
        this.i = str;
    }

    public void l(int i) {
        this.s = i;
    }

    public void m(String str) {
        this.f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.g);
        parcel.writeString(this.d);
        parcel.writeInt(this.s);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeInt(this.p);
        parcel.writeInt(this.r);
        parcel.writeInt(this.q);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }

    public RouteSearchV2$BusRouteQuery(Parcel parcel) {
        this.b = 0;
        this.g = 0;
        this.p = 5;
        this.q = 0;
        this.r = 4;
        this.s = 1;
        this.a = (RouteSearchV2$FromAndTo) parcel.readParcelable(RouteSearchV2$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.g = parcel.readInt();
        this.d = parcel.readString();
        this.s = parcel.readInt();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.r = parcel.readInt();
        this.q = parcel.readInt();
        this.p = parcel.readInt();
        this.m = parcel.readString();
        this.n = parcel.readString();
    }
}
