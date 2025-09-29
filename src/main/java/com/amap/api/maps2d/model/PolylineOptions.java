package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ix2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class PolylineOptions implements Parcelable {
    public static final ix2 CREATOR = new ix2();
    public String g;
    public float b = 10.0f;
    public int c = -16777216;
    public float d = 0.0f;
    public boolean e = true;
    public boolean f = false;
    public boolean i = false;
    public final List a = new ArrayList();

    public final PolylineOptions b(Iterable iterable) {
        if (iterable != null) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it != null && it.hasNext()) {
                    arrayList.add((LatLng) it.next());
                }
                this.a.addAll(arrayList);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this;
    }

    public final PolylineOptions c(int i) {
        this.c = i;
        return this;
    }

    public final PolylineOptions d(boolean z) {
        this.f = z;
        return this;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int e() {
        return this.c;
    }

    public final List f() {
        return this.a;
    }

    public final float g() {
        return this.b;
    }

    public final float h() {
        return this.d;
    }

    public final boolean i() {
        return this.i;
    }

    public final boolean j() {
        return this.f;
    }

    public final boolean k() {
        return this.e;
    }

    public final PolylineOptions l(boolean z) {
        this.i = z;
        return this;
    }

    public final PolylineOptions m(boolean z) {
        this.e = z;
        return this;
    }

    public final PolylineOptions n(float f) {
        this.b = f;
        return this;
    }

    public final PolylineOptions o(float f) {
        this.d = f;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(f());
        parcel.writeFloat(g());
        parcel.writeInt(e());
        parcel.writeFloat(h());
        parcel.writeByte(k() ? (byte) 1 : (byte) 0);
        parcel.writeString(this.g);
        parcel.writeByte(j() ? (byte) 1 : (byte) 0);
        parcel.writeByte(i() ? (byte) 1 : (byte) 0);
    }
}
