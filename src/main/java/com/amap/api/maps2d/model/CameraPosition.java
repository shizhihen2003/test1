package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.events.TouchesHelper;
import defpackage.js2;
import defpackage.tt2;
import defpackage.ut2;

/* loaded from: classes.dex */
public final class CameraPosition implements Parcelable {
    public static final js2 CREATOR = new js2();
    public final LatLng a;
    public final float b;
    public final float c;
    public final float d;
    public final boolean e;

    public static final class a {
        public LatLng a;
        public float b;
        public float c;
        public float d;

        public final a a(float f) {
            this.d = f;
            return this;
        }

        public final CameraPosition b() {
            try {
                if (this.a == null) {
                    return null;
                }
                return new CameraPosition(this.a, this.b, this.c, this.d);
            } catch (Throwable th) {
                ut2.j(th, "CameraPosition", "build");
                return null;
            }
        }

        public final a c(LatLng latLng) {
            this.a = latLng;
            return this;
        }

        public final a d(float f) {
            this.c = f;
            return this;
        }

        public final a e(float f) {
            this.b = f;
            return this;
        }
    }

    public CameraPosition(LatLng latLng, float f, float f2, float f3) {
        this.a = latLng;
        this.b = ut2.n(f);
        this.c = ut2.a(f2);
        this.d = (((double) f3) <= 0.0d ? (f3 % 360.0f) + 360.0f : f3) % 360.0f;
        if (latLng != null) {
            this.e = !tt2.a(latLng.a, latLng.b);
        } else {
            this.e = false;
        }
    }

    public static a b() {
        return new a();
    }

    public static final CameraPosition c(LatLng latLng, float f) {
        return new CameraPosition(latLng, f, 0.0f, 0.0f);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.a.equals(cameraPosition.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(cameraPosition.b) && Float.floatToIntBits(this.c) == Float.floatToIntBits(cameraPosition.c) && Float.floatToIntBits(this.d) == Float.floatToIntBits(cameraPosition.d);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        return ut2.i(ut2.h(TouchesHelper.TARGET_KEY, this.a), ut2.h("zoom", Float.valueOf(this.b)), ut2.h("tilt", Float.valueOf(this.c)), ut2.h("bearing", Float.valueOf(this.d)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.d);
        LatLng latLng = this.a;
        if (latLng != null) {
            parcel.writeFloat((float) latLng.a);
            parcel.writeFloat((float) this.a.b);
        }
        parcel.writeFloat(this.c);
        parcel.writeFloat(this.b);
    }
}
