package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.au2;

/* loaded from: classes.dex */
public class RouteSearchV2$WalkRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<RouteSearchV2$WalkRouteQuery> CREATOR = new a();
    public RouteSearchV2$FromAndTo a;
    public int b;
    public boolean c;
    public int d;

    public class a implements Parcelable.Creator {
        public static RouteSearchV2$WalkRouteQuery a(Parcel parcel) {
            return new RouteSearchV2$WalkRouteQuery(parcel);
        }

        public static RouteSearchV2$WalkRouteQuery[] b(int i) {
            return new RouteSearchV2$WalkRouteQuery[i];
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

    public RouteSearchV2$WalkRouteQuery(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo) {
        this.b = 1;
        this.c = false;
        this.d = 1;
        this.a = routeSearchV2$FromAndTo;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RouteSearchV2$WalkRouteQuery clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            au2.d(e, "RouteSearchV2", "WalkRouteQueryclone");
        }
        RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery = new RouteSearchV2$WalkRouteQuery(this.a);
        routeSearchV2$WalkRouteQuery.e(this.b);
        routeSearchV2$WalkRouteQuery.d(this.c);
        routeSearchV2$WalkRouteQuery.c(this.d);
        return routeSearchV2$WalkRouteQuery;
    }

    public void c(int i) {
        this.d = i;
    }

    public void d(boolean z) {
        this.c = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(int i) {
        this.b = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery = (RouteSearchV2$WalkRouteQuery) obj;
        if (this.b == routeSearchV2$WalkRouteQuery.b && this.c == routeSearchV2$WalkRouteQuery.c && this.d == routeSearchV2$WalkRouteQuery.d) {
            return this.a.equals(routeSearchV2$WalkRouteQuery.a);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + (this.c ? 1 : 0)) * 31) + this.d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeBooleanArray(new boolean[]{this.c});
        parcel.writeInt(this.d);
        parcel.writeInt(this.b);
    }

    public RouteSearchV2$WalkRouteQuery(Parcel parcel) {
        this.b = 1;
        this.c = false;
        this.d = 1;
        this.a = (RouteSearchV2$FromAndTo) parcel.readParcelable(RouteSearchV2$FromAndTo.class.getClassLoader());
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.c = zArr[0];
        this.d = parcel.readInt();
        this.b = parcel.readInt();
    }
}
