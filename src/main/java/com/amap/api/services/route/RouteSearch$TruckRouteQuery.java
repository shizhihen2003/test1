package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import com.facebook.hermes.intl.Constants;
import defpackage.au2;
import java.util.List;

/* loaded from: classes.dex */
public class RouteSearch$TruckRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<RouteSearch$TruckRouteQuery> CREATOR = new a();
    public RouteSearch$FromAndTo a;
    public int b;
    public int c;
    public List d;
    public float e;
    public float f;
    public float g;
    public float i;
    public float j;
    public String m;

    public class a implements Parcelable.Creator {
        public static RouteSearch$TruckRouteQuery a(Parcel parcel) {
            return new RouteSearch$TruckRouteQuery(parcel);
        }

        public static RouteSearch$TruckRouteQuery[] b(int i) {
            return new RouteSearch$TruckRouteQuery[i];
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

    public RouteSearch$TruckRouteQuery(RouteSearch$FromAndTo routeSearch$FromAndTo, int i, List list, int i2) {
        this.m = Constants.SENSITIVITY_BASE;
        this.a = routeSearch$FromAndTo;
        this.c = i;
        this.d = list;
        this.b = i2;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RouteSearch$TruckRouteQuery clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            au2.d(e, "RouteSearch", "TruckRouteQueryclone");
        }
        RouteSearch$TruckRouteQuery routeSearch$TruckRouteQuery = new RouteSearch$TruckRouteQuery(this.a, this.c, this.d, this.b);
        routeSearch$TruckRouteQuery.c(this.m);
        return routeSearch$TruckRouteQuery;
    }

    public void c(String str) {
        this.m = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeTypedList(this.d);
        parcel.writeFloat(this.e);
        parcel.writeFloat(this.f);
        parcel.writeFloat(this.g);
        parcel.writeFloat(this.i);
        parcel.writeFloat(this.j);
        parcel.writeString(this.m);
    }

    public RouteSearch$TruckRouteQuery(Parcel parcel) {
        this.b = 2;
        this.m = Constants.SENSITIVITY_BASE;
        this.a = (RouteSearch$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.e = parcel.readFloat();
        this.f = parcel.readFloat();
        this.g = parcel.readFloat();
        this.i = parcel.readFloat();
        this.j = parcel.readFloat();
        this.m = parcel.readString();
    }
}
