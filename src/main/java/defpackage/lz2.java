package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.TileOverlayOptions;

/* loaded from: classes.dex */
public final class lz2 implements Parcelable.Creator {
    public static TileOverlayOptions a(Parcel parcel) {
        int i = parcel.readInt();
        df2.a(parcel.readValue(ge2.class.getClassLoader()));
        boolean z = parcel.readByte() != 0;
        float f = parcel.readFloat();
        int i2 = parcel.readInt();
        int i3 = parcel.readInt();
        String string = parcel.readString();
        boolean z2 = parcel.readByte() != 0;
        boolean z3 = parcel.readByte() != 0;
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions(i, z, f);
        tileOverlayOptions.e(i2);
        tileOverlayOptions.d(i3);
        tileOverlayOptions.b(string);
        tileOverlayOptions.f(z2);
        tileOverlayOptions.c(z3);
        return tileOverlayOptions;
    }

    public static TileOverlayOptions[] b(int i) {
        return new TileOverlayOptions[i];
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
