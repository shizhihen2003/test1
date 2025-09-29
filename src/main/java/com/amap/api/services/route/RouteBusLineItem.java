package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.busline.BusLineItem;
import com.amap.api.services.busline.BusStationItem;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class RouteBusLineItem extends BusLineItem {
    public static final Parcelable.Creator<RouteBusLineItem> CREATOR = new a();
    public BusStationItem t;
    public BusStationItem u;
    public List v;
    public int w;
    public List x;
    public float y;

    public class a implements Parcelable.Creator {
        public static RouteBusLineItem a(Parcel parcel) {
            return new RouteBusLineItem(parcel);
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

    public RouteBusLineItem(Parcel parcel) {
        super(parcel);
        this.v = new ArrayList();
        this.x = new ArrayList();
        this.t = (BusStationItem) parcel.readParcelable(BusStationItem.class.getClassLoader());
        this.u = (BusStationItem) parcel.readParcelable(BusStationItem.class.getClassLoader());
        this.v = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.w = parcel.readInt();
        this.x = parcel.createTypedArrayList(BusStationItem.CREATOR);
        this.y = parcel.readFloat();
    }

    @Override // com.amap.api.services.busline.BusLineItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.services.busline.BusLineItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        RouteBusLineItem routeBusLineItem = (RouteBusLineItem) obj;
        BusStationItem busStationItem = this.u;
        if (busStationItem == null) {
            if (routeBusLineItem.u != null) {
                return false;
            }
        } else if (!busStationItem.equals(routeBusLineItem.u)) {
            return false;
        }
        BusStationItem busStationItem2 = this.t;
        if (busStationItem2 == null) {
            if (routeBusLineItem.t != null) {
                return false;
            }
        } else if (!busStationItem2.equals(routeBusLineItem.t)) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.busline.BusLineItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        BusStationItem busStationItem = this.u;
        int iHashCode2 = (iHashCode + (busStationItem == null ? 0 : busStationItem.hashCode())) * 31;
        BusStationItem busStationItem2 = this.t;
        return iHashCode2 + (busStationItem2 != null ? busStationItem2.hashCode() : 0);
    }

    @Override // com.amap.api.services.busline.BusLineItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.t, i);
        parcel.writeParcelable(this.u, i);
        parcel.writeTypedList(this.v);
        parcel.writeInt(this.w);
        parcel.writeTypedList(this.x);
        parcel.writeFloat(this.y);
    }
}
