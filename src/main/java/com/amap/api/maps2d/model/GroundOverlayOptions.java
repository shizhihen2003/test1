package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.sd;
import defpackage.yt2;

/* loaded from: classes.dex */
public final class GroundOverlayOptions implements Parcelable {
    public static final yt2 CREATOR = new yt2();
    public final int a;
    public BitmapDescriptor b = sd.d(null);
    public LatLng c;
    public float d;
    public float e;
    public LatLngBounds f;
    public float g;
    public float i;
    public boolean j;
    public float m;
    public float n;
    public float p;

    public GroundOverlayOptions(int i, LatLng latLng, float f, float f2, LatLngBounds latLngBounds, float f3, float f4, boolean z, float f5, float f6, float f7) {
        this.j = true;
        this.m = 0.0f;
        this.n = 0.5f;
        this.p = 0.5f;
        this.a = i;
        this.c = latLng;
        this.d = f;
        this.e = f2;
        this.f = latLngBounds;
        this.g = f3;
        this.i = f4;
        this.j = z;
        this.m = f5;
        this.n = f6;
        this.p = f7;
    }

    public final GroundOverlayOptions b(BitmapDescriptor bitmapDescriptor) {
        this.b = bitmapDescriptor;
        return this;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
        parcel.writeFloat(this.d);
        parcel.writeFloat(this.e);
        parcel.writeParcelable(this.f, i);
        parcel.writeFloat(this.g);
        parcel.writeFloat(this.i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.m);
        parcel.writeFloat(this.n);
        parcel.writeFloat(this.p);
    }
}
