package com.amap.api.maps2d;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.CameraPosition;
import defpackage.f;

/* loaded from: classes.dex */
public class AMapOptions implements Parcelable {
    public static final f CREATOR = new f();
    public CameraPosition f;
    public int a = 1;
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public int j = 0;

    public AMapOptions b(CameraPosition cameraPosition) {
        this.f = cameraPosition;
        return this;
    }

    public AMapOptions c(boolean z) {
        this.g = z;
        return this;
    }

    public CameraPosition d() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Boolean e() {
        return Boolean.valueOf(this.g);
    }

    public int f() {
        return this.j;
    }

    public int g() {
        return this.a;
    }

    public Boolean h() {
        return Boolean.valueOf(this.i);
    }

    public Boolean i() {
        return Boolean.valueOf(this.b);
    }

    public Boolean j() {
        return Boolean.valueOf(this.e);
    }

    public Boolean k() {
        return Boolean.valueOf(this.d);
    }

    public Boolean l() {
        return Boolean.valueOf(this.c);
    }

    public AMapOptions m(int i) {
        this.a = i;
        return this;
    }

    public AMapOptions n(boolean z) {
        this.i = z;
        return this;
    }

    public AMapOptions o(boolean z) {
        this.b = z;
        return this;
    }

    public AMapOptions p(boolean z) {
        this.e = z;
        return this;
    }

    public AMapOptions q(boolean z) {
        this.d = z;
        return this;
    }

    public AMapOptions r(boolean z) {
        this.c = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f, i);
        parcel.writeInt(this.a);
        parcel.writeBooleanArray(new boolean[]{this.b, this.c, this.d, this.e, this.g, this.i});
    }
}
