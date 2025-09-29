package defpackage;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.TextOptions;
import com.hyphenate.chat.MessageEncoder;

/* loaded from: classes.dex */
public class bd2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TextOptions createFromParcel(Parcel parcel) {
        TextOptions textOptions = new TextOptions();
        Bundle bundle = parcel.readBundle();
        textOptions.f(new LatLng(bundle.getDouble(MessageEncoder.ATTR_LATITUDE), bundle.getDouble(MessageEncoder.ATTR_LONGITUDE)));
        textOptions.i(parcel.readString());
        textOptions.j(Typeface.defaultFromStyle(parcel.readInt()));
        textOptions.g(parcel.readFloat());
        textOptions.b(parcel.readInt(), parcel.readInt());
        textOptions.c(parcel.readInt());
        textOptions.d(parcel.readInt());
        textOptions.e(parcel.readInt());
        textOptions.l(parcel.readInt());
        textOptions.k(parcel.readByte() == 1);
        try {
            Parcelable parcelable = parcel.readBundle().getParcelable("obj");
            if (parcelable != null) {
                textOptions.h(parcelable);
            }
        } catch (Throwable th) {
            ut2.j(th, "TextOptionsCreator", "createFromParcel");
        }
        return textOptions;
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextOptions[] newArray(int i) {
        return new TextOptions[i];
    }
}
