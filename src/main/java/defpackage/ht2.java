package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.hyphenate.chat.MessageEncoder;

/* loaded from: classes.dex */
public final class ht2 implements Parcelable.Creator {
    public static CircleOptions a(Parcel parcel) {
        CircleOptions circleOptions = new CircleOptions();
        Bundle bundle = parcel.readBundle();
        circleOptions.b(new LatLng(bundle.getDouble(MessageEncoder.ATTR_LATITUDE), bundle.getDouble(MessageEncoder.ATTR_LONGITUDE)));
        circleOptions.k(parcel.readDouble());
        circleOptions.m(parcel.readFloat());
        circleOptions.l(parcel.readInt());
        circleOptions.c(parcel.readInt());
        circleOptions.o(parcel.readInt());
        circleOptions.n(parcel.readByte() == 1);
        circleOptions.a = parcel.readString();
        return circleOptions;
    }

    public static CircleOptions[] b(int i) {
        return new CircleOptions[i];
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
