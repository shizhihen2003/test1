package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import com.facebook.hermes.intl.Constants;
import defpackage.au2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class RouteSearch$DriveRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<RouteSearch$DriveRouteQuery> CREATOR = new a();
    public RouteSearch$FromAndTo a;
    public int b;
    public List c;
    public List d;
    public String e;
    public boolean f;
    public int g;
    public String i;
    public String j;

    public class a implements Parcelable.Creator {
        public static RouteSearch$DriveRouteQuery a(Parcel parcel) {
            return new RouteSearch$DriveRouteQuery(parcel);
        }

        public static RouteSearch$DriveRouteQuery[] b(int i) {
            return new RouteSearch$DriveRouteQuery[i];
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

    public RouteSearch$DriveRouteQuery(RouteSearch$FromAndTo routeSearch$FromAndTo, int i, List list, List list2, String str) {
        this.f = true;
        this.g = 0;
        this.i = null;
        this.j = Constants.SENSITIVITY_BASE;
        this.a = routeSearch$FromAndTo;
        this.b = i;
        this.c = list;
        this.d = list2;
        this.e = str;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RouteSearch$DriveRouteQuery clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            au2.d(e, "RouteSearch", "DriveRouteQueryclone");
        }
        RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery = new RouteSearch$DriveRouteQuery(this.a, this.b, this.c, this.d, this.e);
        routeSearch$DriveRouteQuery.g(this.f);
        routeSearch$DriveRouteQuery.d(this.g);
        routeSearch$DriveRouteQuery.e(this.i);
        routeSearch$DriveRouteQuery.f(this.j);
        return routeSearch$DriveRouteQuery;
    }

    public boolean c() {
        return this.f;
    }

    public void d(int i) {
        this.g = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.i = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery = (RouteSearch$DriveRouteQuery) obj;
        String str = this.e;
        if (str == null) {
            if (routeSearch$DriveRouteQuery.e != null) {
                return false;
            }
        } else if (!str.equals(routeSearch$DriveRouteQuery.e)) {
            return false;
        }
        List list = this.d;
        if (list == null) {
            if (routeSearch$DriveRouteQuery.d != null) {
                return false;
            }
        } else if (!list.equals(routeSearch$DriveRouteQuery.d)) {
            return false;
        }
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        if (routeSearch$FromAndTo == null) {
            if (routeSearch$DriveRouteQuery.a != null) {
                return false;
            }
        } else if (!routeSearch$FromAndTo.equals(routeSearch$DriveRouteQuery.a)) {
            return false;
        }
        if (this.b != routeSearch$DriveRouteQuery.b) {
            return false;
        }
        List list2 = this.c;
        if (list2 == null) {
            if (routeSearch$DriveRouteQuery.c != null) {
                return false;
            }
        } else if (!list2.equals(routeSearch$DriveRouteQuery.c) || this.f != routeSearch$DriveRouteQuery.c() || this.g != routeSearch$DriveRouteQuery.g) {
            return false;
        }
        String str2 = this.j;
        if (str2 == null) {
            if (routeSearch$DriveRouteQuery.j != null) {
                return false;
            }
        } else if (!str2.equals(routeSearch$DriveRouteQuery.j)) {
            return false;
        }
        return true;
    }

    public void f(String str) {
        this.j = str;
    }

    public void g(boolean z) {
        this.f = z;
    }

    public int hashCode() {
        String str = this.e;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        List list = this.d;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        RouteSearch$FromAndTo routeSearch$FromAndTo = this.a;
        int iHashCode3 = (((iHashCode2 + (routeSearch$FromAndTo == null ? 0 : routeSearch$FromAndTo.hashCode())) * 31) + this.b) * 31;
        List list2 = this.c;
        return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeTypedList(this.c);
        List list = this.d;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(list.size());
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                parcel.writeTypedList((List) it.next());
            }
        }
        parcel.writeString(this.e);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeInt(this.g);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
    }

    public RouteSearch$DriveRouteQuery(Parcel parcel) {
        this.f = true;
        this.g = 0;
        this.i = null;
        this.j = Constants.SENSITIVITY_BASE;
        this.a = (RouteSearch$FromAndTo) parcel.readParcelable(RouteSearch$FromAndTo.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        int i = parcel.readInt();
        if (i == 0) {
            this.d = null;
        } else {
            this.d = new ArrayList();
        }
        for (int i2 = 0; i2 < i; i2++) {
            this.d.add(parcel.createTypedArrayList(LatLonPoint.CREATOR));
        }
        this.e = parcel.readString();
        this.f = parcel.readInt() == 1;
        this.g = parcel.readInt();
        this.i = parcel.readString();
        this.j = parcel.readString();
    }
}
