package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes.dex */
public final class js2 implements Parcelable.Creator {
    public static CameraPosition a(Parcel parcel) {
        float f = parcel.readFloat();
        float f2 = parcel.readFloat();
        float f3 = parcel.readFloat();
        return new CameraPosition(new LatLng(f2, f3), parcel.readFloat(), parcel.readFloat(), f);
    }

    public static CameraPosition[] b(int i) {
        return new CameraPosition[i];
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
