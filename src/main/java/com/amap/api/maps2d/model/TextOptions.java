package com.amap.api.maps2d.model;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.MessageEncoder;
import defpackage.bd2;

/* loaded from: classes.dex */
public class TextOptions implements Parcelable {
    public static final bd2 CREATOR = new bd2();
    public String a;
    public float d;
    public LatLng e;
    public Object i;
    public Typeface b = Typeface.DEFAULT;
    public boolean c = true;
    public float f = 0.0f;
    public int g = 0;
    public int j = -16777216;
    public int m = 20;
    public int n = 3;
    public int p = 6;

    public TextOptions b(int i, int i2) {
        this.n = i;
        this.p = i2;
        return this;
    }

    public TextOptions c(int i) {
        this.g = i;
        return this;
    }

    public TextOptions d(int i) {
        this.j = i;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TextOptions e(int i) {
        this.m = i;
        return this;
    }

    public TextOptions f(LatLng latLng) {
        this.e = latLng;
        return this;
    }

    public TextOptions g(float f) {
        this.f = f;
        return this;
    }

    public TextOptions h(Object obj) {
        this.i = obj;
        return this;
    }

    public TextOptions i(String str) {
        this.a = str;
        return this;
    }

    public TextOptions j(Typeface typeface) {
        this.b = typeface;
        return this;
    }

    public TextOptions k(boolean z) {
        this.c = z;
        return this;
    }

    public TextOptions l(float f) {
        this.d = f;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        LatLng latLng = this.e;
        if (latLng != null) {
            bundle.putDouble(MessageEncoder.ATTR_LATITUDE, latLng.a);
            bundle.putDouble(MessageEncoder.ATTR_LONGITUDE, this.e.b);
        }
        parcel.writeBundle(bundle);
        parcel.writeString(this.a);
        parcel.writeInt(this.b.getStyle());
        parcel.writeFloat(this.f);
        parcel.writeInt(this.n);
        parcel.writeInt(this.p);
        parcel.writeInt(this.g);
        parcel.writeInt(this.j);
        parcel.writeInt(this.m);
        parcel.writeFloat(this.d);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        if (this.i instanceof Parcelable) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("obj", (Parcelable) this.i);
            parcel.writeBundle(bundle2);
        }
    }
}
