package defpackage;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.VisibleRegion;

/* loaded from: classes.dex */
public final class n03 implements Parcelable.Creator {
    public static VisibleRegion a(Parcel parcel) {
        LatLng latLng;
        LatLng latLng2;
        LatLng latLng3;
        LatLng latLng4;
        LatLng latLng5;
        LatLngBounds latLngBounds;
        int i = parcel.readInt();
        try {
            latLng2 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        } catch (BadParcelableException e) {
            e = e;
            latLng = null;
            latLng2 = null;
            latLng3 = null;
        }
        try {
            latLng3 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
            try {
                latLng4 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                try {
                    latLng = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                    try {
                        latLngBounds = (LatLngBounds) parcel.readParcelable(LatLngBounds.class.getClassLoader());
                        latLng5 = latLng;
                    } catch (BadParcelableException e2) {
                        e = e2;
                        ut2.j(e, "VisibleRegionCreator", "createFromParcel");
                        latLng5 = latLng;
                        latLngBounds = null;
                        return new VisibleRegion(i, latLng2, latLng3, latLng4, latLng5, latLngBounds);
                    }
                } catch (BadParcelableException e3) {
                    e = e3;
                    latLng = null;
                }
            } catch (BadParcelableException e4) {
                e = e4;
                latLng = null;
                latLng4 = null;
            }
        } catch (BadParcelableException e5) {
            e = e5;
            latLng = null;
            latLng3 = null;
            latLng4 = latLng3;
            ut2.j(e, "VisibleRegionCreator", "createFromParcel");
            latLng5 = latLng;
            latLngBounds = null;
            return new VisibleRegion(i, latLng2, latLng3, latLng4, latLng5, latLngBounds);
        }
        return new VisibleRegion(i, latLng2, latLng3, latLng4, latLng5, latLngBounds);
    }

    public static void b(VisibleRegion visibleRegion, Parcel parcel, int i) {
        parcel.writeInt(visibleRegion.b());
        parcel.writeParcelable(visibleRegion.b, i);
        parcel.writeParcelable(visibleRegion.c, i);
        parcel.writeParcelable(visibleRegion.d, i);
        parcel.writeParcelable(visibleRegion.e, i);
        parcel.writeParcelable(visibleRegion.f, i);
    }

    public static VisibleRegion[] c(int i) {
        return new VisibleRegion[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return c(i);
    }
}
