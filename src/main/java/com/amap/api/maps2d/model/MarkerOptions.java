package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.iv2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class MarkerOptions implements Parcelable {
    public static final iv2 CREATOR = new iv2();
    public LatLng a;
    public String b;
    public String c;
    public String i;
    public float m;
    public float d = 0.5f;
    public float e = 1.0f;
    public boolean f = false;
    public boolean g = true;
    public boolean j = false;
    public ArrayList n = new ArrayList();
    public int p = 20;

    public final void b() {
        if (this.n == null) {
            this.n = new ArrayList();
        }
    }

    public final MarkerOptions c(float f, float f2) {
        this.d = f;
        this.e = f2;
        return this;
    }

    public final MarkerOptions d(boolean z) {
        this.f = z;
        return this;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float e() {
        return this.d;
    }

    public final float f() {
        return this.e;
    }

    public final BitmapDescriptor g() {
        ArrayList arrayList = this.n;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        return (BitmapDescriptor) this.n.get(0);
    }

    public final ArrayList h() {
        return this.n;
    }

    public final int i() {
        return this.p;
    }

    public final LatLng j() {
        return this.a;
    }

    public final String k() {
        return this.c;
    }

    public final String l() {
        return this.b;
    }

    public final float m() {
        return this.m;
    }

    public final MarkerOptions n(BitmapDescriptor bitmapDescriptor) {
        try {
            b();
            this.n.clear();
            this.n.add(bitmapDescriptor);
        } catch (Throwable unused) {
        }
        return this;
    }

    public final MarkerOptions o(ArrayList arrayList) {
        this.n = arrayList;
        return this;
    }

    public final boolean p() {
        return this.f;
    }

    public final boolean q() {
        return this.j;
    }

    public final boolean r() {
        return this.g;
    }

    public final MarkerOptions s(LatLng latLng) {
        this.a = latLng;
        return this;
    }

    public final MarkerOptions t(boolean z) {
        this.j = z;
        return this;
    }

    public final MarkerOptions u(String str) {
        this.c = str;
        return this;
    }

    public final MarkerOptions v(String str) {
        this.b = str;
        return this;
    }

    public final MarkerOptions w(boolean z) {
        this.g = z;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        ArrayList arrayList = this.n;
        if (arrayList != null && arrayList.size() != 0) {
            parcel.writeParcelable((Parcelable) this.n.get(0), i);
        }
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeFloat(this.d);
        parcel.writeFloat(this.e);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeString(this.i);
        parcel.writeFloat(this.m);
        parcel.writeList(this.n);
    }

    public final MarkerOptions x(float f) {
        this.m = f;
        return this;
    }
}
