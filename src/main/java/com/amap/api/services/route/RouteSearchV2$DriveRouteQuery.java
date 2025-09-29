package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import defpackage.au2;
import defpackage.cz1;
import defpackage.dz1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class RouteSearchV2$DriveRouteQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<RouteSearchV2$DriveRouteQuery> CREATOR = new a();
    public RouteSearchV2$FromAndTo a;
    public int b;
    public List c;
    public List d;
    public String e;
    public boolean f;
    public int g;
    public String i;
    public int j;

    public class a implements Parcelable.Creator {
        public static RouteSearchV2$DriveRouteQuery a(Parcel parcel) {
            return new RouteSearchV2$DriveRouteQuery(parcel);
        }

        public static RouteSearchV2$DriveRouteQuery[] b(int i) {
            return new RouteSearchV2$DriveRouteQuery[i];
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

    public RouteSearchV2$DriveRouteQuery(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo, cz1 cz1Var, List list, List list2, String str) {
        this.b = cz1.DEFAULT.b();
        this.f = true;
        this.g = 0;
        this.i = null;
        this.j = 1;
        this.a = routeSearchV2$FromAndTo;
        this.b = cz1Var.b();
        this.c = list;
        this.d = list2;
        this.e = str;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RouteSearchV2$DriveRouteQuery clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            au2.d(e, "RouteSearchV2", "DriveRouteQueryclone");
        }
        RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery = new RouteSearchV2$DriveRouteQuery(this.a, cz1.a(this.b), this.c, this.d, this.e);
        routeSearchV2$DriveRouteQuery.h(this.f);
        routeSearchV2$DriveRouteQuery.d(this.g);
        routeSearchV2$DriveRouteQuery.e(this.i);
        routeSearchV2$DriveRouteQuery.g(this.j);
        routeSearchV2$DriveRouteQuery.f(null);
        return routeSearchV2$DriveRouteQuery;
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
        RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery = (RouteSearchV2$DriveRouteQuery) obj;
        String str = this.e;
        if (str == null) {
            if (routeSearchV2$DriveRouteQuery.e != null) {
                return false;
            }
        } else if (!str.equals(routeSearchV2$DriveRouteQuery.e)) {
            return false;
        }
        List list = this.d;
        if (list == null) {
            if (routeSearchV2$DriveRouteQuery.d != null) {
                return false;
            }
        } else if (!list.equals(routeSearchV2$DriveRouteQuery.d)) {
            return false;
        }
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = this.a;
        if (routeSearchV2$FromAndTo == null) {
            if (routeSearchV2$DriveRouteQuery.a != null) {
                return false;
            }
        } else if (!routeSearchV2$FromAndTo.equals(routeSearchV2$DriveRouteQuery.a)) {
            return false;
        }
        if (this.b != routeSearchV2$DriveRouteQuery.b) {
            return false;
        }
        List list2 = this.c;
        if (list2 == null) {
            if (routeSearchV2$DriveRouteQuery.c != null) {
                return false;
            }
        } else if (!list2.equals(routeSearchV2$DriveRouteQuery.c) || this.f != routeSearchV2$DriveRouteQuery.c() || this.g != routeSearchV2$DriveRouteQuery.g || this.j != routeSearchV2$DriveRouteQuery.j) {
            return false;
        }
        return true;
    }

    public void f(dz1 dz1Var) {
    }

    public void g(int i) {
        this.j = i;
    }

    public void h(boolean z) {
        this.f = z;
    }

    public int hashCode() {
        String str = this.e;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        List list = this.d;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = this.a;
        int iHashCode3 = (((iHashCode2 + (routeSearchV2$FromAndTo == null ? 0 : routeSearchV2$FromAndTo.hashCode())) * 31) + this.b) * 31;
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
        parcel.writeInt(this.j);
    }

    public RouteSearchV2$DriveRouteQuery(Parcel parcel) {
        this.b = cz1.DEFAULT.b();
        this.f = true;
        this.g = 0;
        this.i = null;
        this.j = 1;
        this.a = (RouteSearchV2$FromAndTo) parcel.readParcelable(RouteSearchV2$FromAndTo.class.getClassLoader());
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
        this.j = parcel.readInt();
    }
}
