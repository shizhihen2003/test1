package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.jy2;

/* loaded from: classes.dex */
public final class Tile implements Parcelable {
    public static final jy2 CREATOR = new jy2();
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;

    public Tile(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeByteArray(this.d);
    }
}
