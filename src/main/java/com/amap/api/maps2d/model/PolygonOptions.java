package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.jw2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class PolygonOptions implements Parcelable {
    public static final jw2 CREATOR = new jw2();
    public String g;
    public float b = 10.0f;
    public int c = -16777216;
    public int d = -16777216;
    public float e = 0.0f;
    public boolean f = true;
    public final List a = new ArrayList();

    public final PolygonOptions b(LatLng... latLngArr) {
        this.a.addAll(Arrays.asList(latLngArr));
        return this;
    }

    public final PolygonOptions c(int i) {
        this.d = i;
        return this;
    }

    public final PolygonOptions d(int i) {
        this.c = i;
        return this;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final PolygonOptions e(float f) {
        this.b = f;
        return this;
    }

    public final PolygonOptions f(boolean z) {
        this.f = z;
        return this;
    }

    public final PolygonOptions g(float f) {
        this.e = f;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.a);
        parcel.writeFloat(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeFloat(this.e);
        parcel.writeByte((byte) (!this.f ? 1 : 0));
        parcel.writeString(this.g);
    }
}
