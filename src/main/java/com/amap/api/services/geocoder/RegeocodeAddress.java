package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.road.Crossroad;
import com.amap.api.services.road.Road;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class RegeocodeAddress implements Parcelable {
    public static final Parcelable.Creator<RegeocodeAddress> CREATOR = new a();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public StreetNumber i;
    public String j;
    public String m;
    public String n;
    public List p;
    public List q;
    public List r;
    public List s;
    public List t;
    public String u;
    public String v;

    public class a implements Parcelable.Creator {
        public static RegeocodeAddress a(Parcel parcel) {
            return new RegeocodeAddress(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return null;
        }
    }

    public /* synthetic */ RegeocodeAddress(Parcel parcel, byte b) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeValue(this.i);
        parcel.writeList(this.p);
        parcel.writeList(this.q);
        parcel.writeList(this.r);
        parcel.writeString(this.j);
        parcel.writeString(this.m);
        parcel.writeList(this.s);
        parcel.writeList(this.t);
        parcel.writeString(this.n);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
    }

    public RegeocodeAddress(Parcel parcel) {
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.i = (StreetNumber) parcel.readValue(StreetNumber.class.getClassLoader());
        this.p = parcel.readArrayList(Road.class.getClassLoader());
        this.q = parcel.readArrayList(Crossroad.class.getClassLoader());
        this.r = parcel.readArrayList(PoiItem.class.getClassLoader());
        this.j = parcel.readString();
        this.m = parcel.readString();
        this.s = parcel.readArrayList(BusinessArea.class.getClassLoader());
        this.t = parcel.readArrayList(AoiItem.class.getClassLoader());
        this.n = parcel.readString();
        this.u = parcel.readString();
        this.v = parcel.readString();
    }
}
