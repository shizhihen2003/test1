package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;

/* loaded from: classes.dex */
public final class iv2 implements Parcelable.Creator {
    public static MarkerOptions a(Parcel parcel) {
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.s((LatLng) parcel.readParcelable(LatLng.class.getClassLoader()));
        markerOptions.n((BitmapDescriptor) parcel.readParcelable(BitmapDescriptor.class.getClassLoader()));
        markerOptions.v(parcel.readString());
        markerOptions.u(parcel.readString());
        markerOptions.c(parcel.readFloat(), parcel.readFloat());
        markerOptions.w(parcel.readByte() == 1);
        markerOptions.d(parcel.readByte() == 1);
        markerOptions.t(parcel.readByte() == 1);
        markerOptions.i = parcel.readString();
        markerOptions.x(parcel.readFloat());
        markerOptions.o(parcel.createTypedArrayList(BitmapDescriptor.d));
        return markerOptions;
    }

    public static MarkerOptions[] b(int i) {
        return new MarkerOptions[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return b(i);
    }
}
