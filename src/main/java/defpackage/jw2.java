package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.PolygonOptions;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class jw2 implements Parcelable.Creator {
    public static PolygonOptions a(Parcel parcel) {
        PolygonOptions polygonOptions = new PolygonOptions();
        ArrayList arrayList = new ArrayList();
        parcel.readTypedList(arrayList, LatLng.CREATOR);
        float f = parcel.readFloat();
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        float f2 = parcel.readFloat();
        boolean z = parcel.readByte() == 0;
        polygonOptions.b((LatLng[]) arrayList.toArray(new LatLng[arrayList.size()]));
        polygonOptions.e(f);
        polygonOptions.d(i);
        polygonOptions.c(i2);
        polygonOptions.g(f2);
        polygonOptions.f(z);
        polygonOptions.g = parcel.readString();
        return polygonOptions;
    }

    public static PolygonOptions[] b(int i) {
        return new PolygonOptions[i];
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
