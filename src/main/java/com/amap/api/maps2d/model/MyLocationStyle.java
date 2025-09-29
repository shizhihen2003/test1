package com.amap.api.maps2d.model;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.imageutils.JfifUtil;
import defpackage.uc1;

/* loaded from: classes.dex */
public class MyLocationStyle implements Parcelable {
    public static final uc1 CREATOR = new uc1();
    public BitmapDescriptor a;
    public float b = 0.5f;
    public float c = 0.5f;
    public int d = Color.argb(100, 0, 0, 180);
    public int e = Color.argb(JfifUtil.MARKER_FIRST_BYTE, 0, 0, 220);
    public float f = 1.0f;
    public int g = 1;
    public long i = 2000;
    public boolean j = true;

    public MyLocationStyle b(float f, float f2) {
        this.b = f;
        this.c = f2;
        return this;
    }

    public float c() {
        return this.b;
    }

    public float d() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BitmapDescriptor e() {
        return this.a;
    }

    public int f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public float h() {
        return this.f;
    }

    public boolean i() {
        return this.j;
    }

    public MyLocationStyle j(BitmapDescriptor bitmapDescriptor) {
        this.a = bitmapDescriptor;
        return this;
    }

    public MyLocationStyle k(int i) {
        this.d = i;
        return this;
    }

    public MyLocationStyle l(int i) {
        this.e = i;
        return this;
    }

    public MyLocationStyle m(float f) {
        this.f = f;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeFloat(this.f);
        parcel.writeInt(this.g);
        parcel.writeLong(this.i);
        parcel.writeBooleanArray(new boolean[]{this.j});
    }
}
