package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.c;
import defpackage.iu2;
import defpackage.ut2;

/* loaded from: classes.dex */
public final class LatLngBounds implements Parcelable {
    public static final iu2 CREATOR = new iu2();
    public final int a;
    public final LatLng b;
    public final LatLng c;

    public static final class a {
        public double a = Double.POSITIVE_INFINITY;
        public double b = Double.NEGATIVE_INFINITY;
        public double c = Double.NaN;
        public double d = Double.NaN;

        public final boolean a(double d) {
            double d2 = this.c;
            double d3 = this.d;
            return d2 <= d3 ? d2 <= d && d <= d3 : d2 <= d || d <= d3;
        }

        public final LatLngBounds b() {
            try {
                if (Double.isNaN(this.c)) {
                    return null;
                }
                double d = this.c;
                double d2 = this.d;
                if (d > d2) {
                    this.c = d2;
                    this.d = d;
                }
                double d3 = this.a;
                double d4 = this.b;
                if (d3 > d4) {
                    this.a = d4;
                    this.b = d3;
                }
                return new LatLngBounds(new LatLng(this.a, this.c), new LatLng(this.b, this.d));
            } catch (Throwable th) {
                ut2.j(th, "LatLngBounds", "build");
                return null;
            }
        }

        public final a c(LatLng latLng) {
            if (latLng == null) {
                return this;
            }
            this.a = Math.min(this.a, latLng.a);
            this.b = Math.max(this.b, latLng.a);
            double d = latLng.b;
            if (!Double.isNaN(this.c)) {
                if (!a(d)) {
                    if (LatLngBounds.f(this.c, d) < LatLngBounds.g(this.d, d)) {
                        this.c = d;
                    }
                }
                return this;
            }
            this.c = d;
            this.d = d;
            return this;
        }
    }

    public LatLngBounds(int i, LatLng latLng, LatLng latLng2) throws c {
        if (latLng == null) {
            throw new c("null southwest");
        }
        if (latLng2 == null) {
            throw new c("null northeast");
        }
        if (latLng2.a >= latLng.a) {
            this.a = i;
            this.b = latLng;
            this.c = latLng2;
        } else {
            throw new c("southern latitude exceeds northern latitude (" + latLng.a + " > " + latLng2.a + ")");
        }
    }

    public static a e() {
        return new a();
    }

    public static double f(double d, double d2) {
        return ((d - d2) + 360.0d) % 360.0d;
    }

    public static double g(double d, double d2) {
        return ((d2 - d) + 360.0d) % 360.0d;
    }

    public final int c() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.b.equals(latLngBounds.b) && this.c.equals(latLngBounds.c);
    }

    public final int hashCode() {
        return ut2.b(new Object[]{this.b, this.c});
    }

    public final String toString() {
        return ut2.i(ut2.h("southwest", this.b), ut2.h("northeast", this.c));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        iu2.b(this, parcel, i);
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        this(1, latLng, latLng2);
    }
}
