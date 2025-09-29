package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.poisearch.Business;
import com.amap.api.services.poisearch.IndoorDataV2;
import com.amap.api.services.poisearch.PoiNavi;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class PoiItemV2 implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new a();
    public String a;
    public String b;
    public String c;
    public final LatLonPoint e;
    public final String f;
    public final String g;
    public String i;
    public String j;
    public String m;
    public String n;
    public String p;
    public Business r;
    public IndoorDataV2 s;
    public PoiNavi t;
    public String d = "";
    public List q = new ArrayList();
    public List u = new ArrayList();

    public class a implements Parcelable.Creator {
        public static PoiItem a(Parcel parcel) {
            return new PoiItem(parcel);
        }

        public static PoiItem[] b(int i) {
            return new PoiItem[i];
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

    public PoiItemV2(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.a = str;
        this.e = latLonPoint;
        this.f = str2;
        this.g = str3;
    }

    public LatLonPoint b() {
        return this.e;
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoiItemV2 poiItemV2 = (PoiItemV2) obj;
        String str = this.a;
        if (str == null) {
            if (poiItemV2.a != null) {
                return false;
            }
        } else if (!str.equals(poiItemV2.a)) {
            return false;
        }
        return true;
    }

    public void f(String str) {
        this.n = str;
    }

    public void g(Business business) {
        this.r = business;
    }

    public void h(String str) {
        this.c = str;
    }

    public int hashCode() {
        String str = this.a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public void i(String str) {
        this.m = str;
    }

    public void j(IndoorDataV2 indoorDataV2) {
        this.s = indoorDataV2;
    }

    public void k(List list) {
        this.u = list;
    }

    public void l(PoiNavi poiNavi) {
        this.t = poiNavi;
    }

    public void m(String str) {
        this.p = str;
    }

    public void n(String str) {
        this.j = str;
    }

    public void o(List list) {
        this.q = list;
    }

    public void p(String str) {
        this.i = str;
    }

    public void q(String str) {
        this.d = str;
    }

    public String toString() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.d);
        parcel.writeValue(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.c);
        parcel.writeString(this.j);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.p);
        parcel.writeString(this.i);
        parcel.writeList(this.q);
        parcel.writeValue(this.r);
        parcel.writeValue(this.s);
        parcel.writeValue(this.t);
        parcel.writeTypedList(this.u);
    }
}
