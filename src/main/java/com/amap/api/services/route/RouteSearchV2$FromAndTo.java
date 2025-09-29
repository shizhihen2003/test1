package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import defpackage.au2;

/* loaded from: classes.dex */
public class RouteSearchV2$FromAndTo implements Parcelable, Cloneable {
    public static final Parcelable.Creator<RouteSearchV2$FromAndTo> CREATOR = new a();
    public LatLonPoint a;
    public LatLonPoint b;
    public String c;
    public String d;
    public String e;
    public String f;

    public class a implements Parcelable.Creator {
        public static RouteSearchV2$FromAndTo a(Parcel parcel) {
            return new RouteSearchV2$FromAndTo(parcel);
        }

        public static RouteSearchV2$FromAndTo[] b(int i) {
            return new RouteSearchV2$FromAndTo[i];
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

    public RouteSearchV2$FromAndTo(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        this.a = latLonPoint;
        this.b = latLonPoint2;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RouteSearchV2$FromAndTo clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            au2.d(e, "RouteSearchV2", "FromAndToclone");
        }
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = new RouteSearchV2$FromAndTo(this.a, this.b);
        routeSearchV2$FromAndTo.f(this.c);
        routeSearchV2$FromAndTo.c(this.d);
        routeSearchV2$FromAndTo.e(this.e);
        routeSearchV2$FromAndTo.d(this.f);
        return routeSearchV2$FromAndTo;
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

    public void e(String str) {
        this.e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = (RouteSearchV2$FromAndTo) obj;
        String str = this.d;
        if (str == null) {
            if (routeSearchV2$FromAndTo.d != null) {
                return false;
            }
        } else if (!str.equals(routeSearchV2$FromAndTo.d)) {
            return false;
        }
        LatLonPoint latLonPoint = this.a;
        if (latLonPoint == null) {
            if (routeSearchV2$FromAndTo.a != null) {
                return false;
            }
        } else if (!latLonPoint.equals(routeSearchV2$FromAndTo.a)) {
            return false;
        }
        String str2 = this.c;
        if (str2 == null) {
            if (routeSearchV2$FromAndTo.c != null) {
                return false;
            }
        } else if (!str2.equals(routeSearchV2$FromAndTo.c)) {
            return false;
        }
        LatLonPoint latLonPoint2 = this.b;
        if (latLonPoint2 == null) {
            if (routeSearchV2$FromAndTo.b != null) {
                return false;
            }
        } else if (!latLonPoint2.equals(routeSearchV2$FromAndTo.b)) {
            return false;
        }
        String str3 = this.e;
        if (str3 == null) {
            if (routeSearchV2$FromAndTo.e != null) {
                return false;
            }
        } else if (!str3.equals(routeSearchV2$FromAndTo.e)) {
            return false;
        }
        String str4 = this.f;
        if (str4 == null) {
            if (routeSearchV2$FromAndTo.f != null) {
                return false;
            }
        } else if (!str4.equals(routeSearchV2$FromAndTo.f)) {
            return false;
        }
        return true;
    }

    public void f(String str) {
        this.c = str;
    }

    public int hashCode() {
        String str = this.d;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        LatLonPoint latLonPoint = this.a;
        int iHashCode2 = (iHashCode + (latLonPoint == null ? 0 : latLonPoint.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LatLonPoint latLonPoint2 = this.b;
        int iHashCode4 = (iHashCode3 + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }

    public RouteSearchV2$FromAndTo(Parcel parcel) {
        this.a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
    }
}
