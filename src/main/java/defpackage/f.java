package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.AMapOptions;
import com.amap.api.maps2d.model.CameraPosition;

/* loaded from: classes.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AMapOptions createFromParcel(Parcel parcel) {
        AMapOptions aMapOptions = new AMapOptions();
        CameraPosition cameraPosition = (CameraPosition) parcel.readParcelable(CameraPosition.class.getClassLoader());
        aMapOptions.m(parcel.readInt());
        aMapOptions.b(cameraPosition);
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        if (zArrCreateBooleanArray != null && zArrCreateBooleanArray.length >= 6) {
            aMapOptions.o(zArrCreateBooleanArray[0]);
            aMapOptions.r(zArrCreateBooleanArray[1]);
            aMapOptions.q(zArrCreateBooleanArray[2]);
            aMapOptions.p(zArrCreateBooleanArray[3]);
            aMapOptions.c(zArrCreateBooleanArray[4]);
            aMapOptions.n(zArrCreateBooleanArray[5]);
        }
        return aMapOptions;
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AMapOptions[] newArray(int i) {
        return new AMapOptions[i];
    }
}
