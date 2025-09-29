package com.hyphenate.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.adapter.message.EMALocationMessageBody;

/* loaded from: classes2.dex */
public class EMLocationMessageBody extends EMMessageBody {
    public static final Parcelable.Creator<EMLocationMessageBody> CREATOR = new Parcelable.Creator<EMLocationMessageBody>() { // from class: com.hyphenate.chat.EMLocationMessageBody.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMLocationMessageBody createFromParcel(Parcel parcel) {
            return new EMLocationMessageBody(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMLocationMessageBody[] newArray(int i) {
            return new EMLocationMessageBody[i];
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, com.hyphenate.chat.adapter.message.EMALocationMessageBody] */
    private EMLocationMessageBody(Parcel parcel) {
        this.emaObject = new EMALocationMessageBody(0.0d, 0.0d, "");
        String string = parcel.readString();
        double d = parcel.readDouble();
        double d2 = parcel.readDouble();
        ((EMALocationMessageBody) this.emaObject).setAddress(string);
        ((EMALocationMessageBody) this.emaObject).setLatitude(d);
        ((EMALocationMessageBody) this.emaObject).setLongitude(d2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getAddress() {
        return ((EMALocationMessageBody) this.emaObject).address();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public double getLatitude() {
        return ((EMALocationMessageBody) this.emaObject).latitude();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public double getLongitude() {
        return ((EMALocationMessageBody) this.emaObject).longitude();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        return "location:" + ((EMALocationMessageBody) this.emaObject).address() + ",lat:" + ((EMALocationMessageBody) this.emaObject).latitude() + ",lng:" + ((EMALocationMessageBody) this.emaObject).longitude();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(((EMALocationMessageBody) this.emaObject).address());
        parcel.writeDouble(((EMALocationMessageBody) this.emaObject).latitude());
        parcel.writeDouble(((EMALocationMessageBody) this.emaObject).longitude());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMLocationMessageBody(EMALocationMessageBody eMALocationMessageBody) {
        this.emaObject = eMALocationMessageBody;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, com.hyphenate.chat.adapter.message.EMALocationMessageBody] */
    public EMLocationMessageBody(String str, double d, double d2) {
        this.emaObject = new EMALocationMessageBody(d, d2, str);
    }
}
