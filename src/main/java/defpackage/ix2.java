package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.PolylineOptions;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ix2 implements Parcelable.Creator {
    public static PolylineOptions a(Parcel parcel) {
        PolylineOptions polylineOptions = new PolylineOptions();
        ArrayList arrayList = new ArrayList();
        parcel.readTypedList(arrayList, LatLng.CREATOR);
        float f = parcel.readFloat();
        int i = parcel.readInt();
        float f2 = parcel.readFloat();
        boolean z = parcel.readByte() == 1;
        polylineOptions.b(arrayList);
        polylineOptions.n(f);
        polylineOptions.c(i);
        polylineOptions.o(f2);
        polylineOptions.m(z);
        polylineOptions.g = parcel.readString();
        boolean z2 = parcel.readByte() == 1;
        boolean z3 = parcel.readByte() == 1;
        polylineOptions.d(z2);
        polylineOptions.l(z3);
        return polylineOptions;
    }

    public static PolylineOptions[] b(int i) {
        return new PolylineOptions[i];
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
