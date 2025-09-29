package com.amap.api.fence;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class GeoFence implements Parcelable {
    public static final Parcelable.Creator<GeoFence> CREATOR = new a();
    public String a;
    public String b;
    public String c;
    public PendingIntent d;
    public int e;
    public PoiItem f;
    public List g;
    public List i;
    public float j;
    public long m;
    public int n;
    public float p;
    public float q;
    public DPoint r;
    public int s;
    public long t;
    public boolean u;
    public AMapLocation v;

    public class a implements Parcelable.Creator {
        public static GeoFence a(Parcel parcel) {
            return new GeoFence(parcel);
        }

        public static GeoFence[] b(int i) {
            return new GeoFence[i];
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

    public GeoFence(Parcel parcel) {
        this.d = null;
        this.e = 0;
        this.f = null;
        this.g = null;
        this.j = 0.0f;
        this.m = -1L;
        this.n = 1;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = null;
        this.s = 0;
        this.t = -1L;
        this.u = true;
        this.v = null;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = (PendingIntent) parcel.readParcelable(PendingIntent.class.getClassLoader());
        this.e = parcel.readInt();
        this.f = (PoiItem) parcel.readParcelable(PoiItem.class.getClassLoader());
        this.g = parcel.createTypedArrayList(DistrictItem.CREATOR);
        this.j = parcel.readFloat();
        this.m = parcel.readLong();
        this.n = parcel.readInt();
        this.p = parcel.readFloat();
        this.q = parcel.readFloat();
        this.r = (DPoint) parcel.readParcelable(DPoint.class.getClassLoader());
        this.s = parcel.readInt();
        this.t = parcel.readLong();
        int i = parcel.readInt();
        if (i != 0) {
            this.i = new ArrayList();
            for (int i2 = 0; i2 < i; i2++) {
                this.i.add(parcel.createTypedArrayList(DPoint.CREATOR));
            }
        }
        this.u = parcel.readByte() != 0;
        this.v = (AMapLocation) parcel.readParcelable(AMapLocation.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeoFence)) {
            return false;
        }
        GeoFence geoFence = (GeoFence) obj;
        if (TextUtils.isEmpty(this.b)) {
            if (!TextUtils.isEmpty(geoFence.b)) {
                return false;
            }
        } else if (!this.b.equals(geoFence.b)) {
            return false;
        }
        DPoint dPoint = this.r;
        if (dPoint == null) {
            if (geoFence.r != null) {
                return false;
            }
        } else if (!dPoint.equals(geoFence.r)) {
            return false;
        }
        if (this.j != geoFence.j) {
            return false;
        }
        List list = this.i;
        return list == null ? geoFence.i == null : list.equals(geoFence.i);
    }

    public int hashCode() {
        return this.b.hashCode() + this.i.hashCode() + this.r.hashCode() + ((int) (this.j * 100.0f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeParcelable(this.d, i);
        parcel.writeInt(this.e);
        parcel.writeParcelable(this.f, i);
        parcel.writeTypedList(this.g);
        parcel.writeFloat(this.j);
        parcel.writeLong(this.m);
        parcel.writeInt(this.n);
        parcel.writeFloat(this.p);
        parcel.writeFloat(this.q);
        parcel.writeParcelable(this.r, i);
        parcel.writeInt(this.s);
        parcel.writeLong(this.t);
        List list = this.i;
        if (list != null && !list.isEmpty()) {
            parcel.writeInt(this.i.size());
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                parcel.writeTypedList((List) it.next());
            }
        }
        parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.v, i);
    }
}
