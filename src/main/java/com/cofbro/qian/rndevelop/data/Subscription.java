package com.cofbro.qian.rndevelop.data;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.n72;
import defpackage.rt0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class Subscription implements Parcelable {
    public static final a CREATOR = new a(null);
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;

    public static final class a implements Parcelable.Creator {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Subscription createFromParcel(Parcel parcel) {
            rt0.f(parcel, n72.a("iVEAXFKA\n", "+TByPzfsXPU=\n"));
            return new Subscription(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Subscription[] newArray(int i) {
            return new Subscription[i];
        }
    }

    public Subscription(int i, String str, int i2, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) obj;
        return this.a == subscription.a && rt0.a(this.b, subscription.b) && this.c == subscription.c && rt0.a(this.d, subscription.d) && rt0.a(this.e, subscription.e);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.c)) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return n72.a("uUJuJzVNc9meXmM6flZ+lA==\n", "6jcMVFY/Gqk=\n") + this.a + n72.a("P3DTjuOpK7dGIs3W\n", "E1Ch647GX9I=\n") + this.b + n72.a("aWzY8LEI5UUxNYw=\n", "RUyxlNRmkSw=\n") + this.c + n72.a("a/Z3DOZoAw==\n", "R9YZbYsNPtE=\n") + this.d + n72.a("0WeJEiLRMZc=\n", "/Ufgf0O2VKo=\n") + this.e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        rt0.f(parcel, n72.a("K9uJyw+y\n", "W7r7qGreLh8=\n"));
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Subscription(Parcel parcel) {
        this(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        rt0.f(parcel, n72.a("hECgTxt2\n", "9CHSLH4a/tc=\n"));
    }
}
