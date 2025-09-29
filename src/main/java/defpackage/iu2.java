package defpackage;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;

/* loaded from: classes.dex */
public final class iu2 implements Parcelable.Creator {
    public static LatLngBounds a(Parcel parcel) {
        LatLng latLng;
        LatLng latLng2;
        int i = parcel.readInt();
        try {
            latLng = (LatLng) parcel.readParcelable(LatLngBounds.class.getClassLoader());
        } catch (BadParcelableException e) {
            e = e;
            latLng = null;
        }
        try {
            try {
                latLng2 = (LatLng) parcel.readParcelable(LatLngBounds.class.getClassLoader());
            } catch (BadParcelableException e2) {
                e = e2;
                ut2.j(e, "LatLngBoundsCreator", "createFromParcel");
                latLng2 = null;
                return new LatLngBounds(i, latLng, latLng2);
            }
            return new LatLngBounds(i, latLng, latLng2);
        } catch (c e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static void b(LatLngBounds latLngBounds, Parcel parcel, int i) {
        parcel.writeInt(latLngBounds.c());
        parcel.writeParcelable(latLngBounds.b, i);
        parcel.writeParcelable(latLngBounds.c, i);
    }

    public static LatLngBounds[] c(int i) {
        return new LatLngBounds[i];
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
