package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.au2;

/* loaded from: classes.dex */
public class RouteSearchV2$RideRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<RouteSearchV2$RideRouteQuery> CREATOR = new a();
    public RouteSearchV2$FromAndTo a;
    public int b;
    public int c;

    public class a implements Parcelable.Creator {
        public static RouteSearchV2$RideRouteQuery a(Parcel parcel) {
            return new RouteSearchV2$RideRouteQuery(parcel);
        }

        public static RouteSearchV2$RideRouteQuery[] b(int i) {
            return new RouteSearchV2$RideRouteQuery[i];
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

    public RouteSearchV2$RideRouteQuery(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo) {
        this.b = 1;
        this.c = 1;
        this.a = routeSearchV2$FromAndTo;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RouteSearchV2$RideRouteQuery clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            au2.d(e, "RouteSearchV2", "RideRouteQueryclone");
        }
        RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery = new RouteSearchV2$RideRouteQuery(this.a);
        routeSearchV2$RideRouteQuery.d(this.b);
        routeSearchV2$RideRouteQuery.c(this.c);
        return routeSearchV2$RideRouteQuery;
    }

    public void c(int i) {
        this.c = i;
    }

    public void d(int i) {
        this.b = i;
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
        RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery = (RouteSearchV2$RideRouteQuery) obj;
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = this.a;
        if (routeSearchV2$FromAndTo == null) {
            if (routeSearchV2$RideRouteQuery.a != null) {
                return false;
            }
        } else if (!routeSearchV2$FromAndTo.equals(routeSearchV2$RideRouteQuery.a)) {
            return false;
        }
        return this.b == routeSearchV2$RideRouteQuery.b && this.c == routeSearchV2$RideRouteQuery.c;
    }

    public int hashCode() {
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = this.a;
        return (((((routeSearchV2$FromAndTo == null ? 0 : routeSearchV2$FromAndTo.hashCode()) + 31) * 31) + this.b) * 31) + this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.c);
        parcel.writeInt(this.b);
    }

    public RouteSearchV2$RideRouteQuery(Parcel parcel) {
        this.b = 1;
        this.c = 1;
        this.a = (RouteSearchV2$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.c = parcel.readInt();
        this.b = parcel.readInt();
    }
}
