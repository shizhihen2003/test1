package com.amap.api.maps2d.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.MessageEncoder;
import defpackage.ht2;

/* loaded from: classes.dex */
public final class CircleOptions implements Parcelable {
    public static final ht2 CREATOR = new ht2();
    public String a;
    public LatLng b = null;
    public double c = 0.0d;
    public float d = 10.0f;
    public int e = -16777216;
    public int f = 0;
    public float g = 0.0f;
    public boolean i = true;

    public final CircleOptions b(LatLng latLng) {
        this.b = latLng;
        return this;
    }

    public final CircleOptions c(int i) {
        this.f = i;
        return this;
    }

    public final LatLng d() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int e() {
        return this.f;
    }

    public final double f() {
        return this.c;
    }

    public final int g() {
        return this.e;
    }

    public final float h() {
        return this.d;
    }

    public final float i() {
        return this.g;
    }

    public final boolean j() {
        return this.i;
    }

    public final CircleOptions k(double d) {
        this.c = d;
        return this;
    }

    public final CircleOptions l(int i) {
        this.e = i;
        return this;
    }

    public final CircleOptions m(float f) {
        this.d = f;
        return this;
    }

    public final CircleOptions n(boolean z) {
        this.i = z;
        return this;
    }

    public final CircleOptions o(float f) {
        this.g = f;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        LatLng latLng = this.b;
        if (latLng != null) {
            bundle.putDouble(MessageEncoder.ATTR_LATITUDE, latLng.a);
            bundle.putDouble(MessageEncoder.ATTR_LONGITUDE, this.b.b);
        }
        parcel.writeBundle(bundle);
        parcel.writeDouble(this.c);
        parcel.writeFloat(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeFloat(this.g);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeString(this.a);
    }
}
