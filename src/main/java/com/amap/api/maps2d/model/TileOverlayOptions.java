package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.lz2;

/* loaded from: classes.dex */
public final class TileOverlayOptions implements Parcelable {
    public static final lz2 CREATOR = new lz2();
    public final int a;
    public boolean b;
    public float c;
    public int d = 5120;
    public int e = 20480;
    public String f = null;
    public boolean g = true;
    public boolean i = true;

    public TileOverlayOptions(int i, boolean z, float f) {
        this.a = i;
        this.b = z;
        this.c = f;
    }

    public final TileOverlayOptions b(String str) {
        this.f = str;
        return this;
    }

    public final TileOverlayOptions c(boolean z) {
        this.i = z;
        return this;
    }

    public final TileOverlayOptions d(int i) {
        this.e = i * 1024;
        return this;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final TileOverlayOptions e(int i) {
        this.d = i;
        return this;
    }

    public final TileOverlayOptions f(boolean z) {
        this.g = z;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeValue(null);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
    }
}
