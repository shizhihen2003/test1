package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.hermes.intl.Constants;
import defpackage.au2;

/* loaded from: classes.dex */
public class RouteSearch$BusRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<RouteSearch$BusRouteQuery> CREATOR = new a();
    public RouteSearch$FromAndTo a;
    public int b;
    public String c;
    public String d;
    public int e;
    public String f;

    public class a implements Parcelable.Creator {
        public static RouteSearch$BusRouteQuery a(Parcel parcel) {
            return new RouteSearch$BusRouteQuery(parcel);
        }

        public static RouteSearch$BusRouteQuery[] b(int i) {
            return new RouteSearch$BusRouteQuery[i];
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

    public RouteSearch$BusRouteQuery(RouteSearch$FromAndTo routeSearch$FromAndTo, int i, String str, int i2) {
        this.f = Constants.SENSITIVITY_BASE;
        this.a = routeSearch$FromAndTo;
        this.b = i;
        this.c = str;
        this.e = i2;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RouteSearch$BusRouteQuery clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            au2.d(e, "RouteSearch", "BusRouteQueryclone");
        }
        RouteSearch$BusRouteQuery routeSearch$BusRouteQuery = new RouteSearch$BusRouteQuery(this.a, this.b, this.c, this.e);
        routeSearch$BusRouteQuery.c(this.d);
        routeSearch$BusRouteQuery.d(this.f);
        return routeSearch$BusRouteQuery;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.f = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteSearch$BusRouteQuery routeSearch$BusRouteQuery = (RouteSearch$BusRouteQuery) obj;
        String str = this.c;
        if (str == null) {
            if (routeSearch$BusRouteQuery.c != null) {
                return false;
            }
        } else if (!str.equals(routeSearch$BusRouteQuery.c)) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null) {
            if (routeSearch$BusRouteQuery.d != null) {
                return false;
            }
        } else if (!str2.equals(routeSearch$BusRouteQuery.d)) {
            return false;
        }
        String str3 = this.f;
        if (str3 == null) {
            if (routeSearch$BusRouteQuery.f != null) {
                return false;
            }
        } else if (!str3.equals(routeSearch$BusRouteQuery.f)) {
            return false;
        }
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        if (routeSearch$FromAndTo == null) {
            if (routeSearch$BusRouteQuery.a != null) {
                return false;
            }
        } else if (!routeSearch$FromAndTo.equals(routeSearch$BusRouteQuery.a)) {
            return false;
        }
        return this.b == routeSearch$BusRouteQuery.b && this.e == routeSearch$BusRouteQuery.e;
    }

    public int hashCode() {
        String str = this.c;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        int iHashCode2 = (((((iHashCode + (routeSearch$FromAndTo == null ? 0 : routeSearch$FromAndTo.hashCode())) * 31) + this.b) * 31) + this.e) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.e);
        parcel.writeString(this.d);
        parcel.writeString(this.f);
    }

    public RouteSearch$BusRouteQuery(Parcel parcel) {
        this.f = Constants.SENSITIVITY_BASE;
        this.a = (RouteSearch$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.e = parcel.readInt();
        this.d = parcel.readString();
        this.f = parcel.readString();
    }
}
