package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import cn.leancloud.ops.BaseOperation;
import com.hyphenate.chat.MessageEncoder;
import defpackage.td0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public class FileDownloadModel implements Parcelable {
    public static final Parcelable.Creator<FileDownloadModel> CREATOR = new a();
    public int a;
    public String b;
    public String c;
    public boolean d;
    public String e;
    public final AtomicInteger f;
    public final AtomicLong g;
    public long i;
    public String j;
    public String m;
    public int n;
    public boolean p;

    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileDownloadModel createFromParcel(Parcel parcel) {
            return new FileDownloadModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FileDownloadModel[] newArray(int i) {
            return new FileDownloadModel[i];
        }
    }

    public FileDownloadModel() {
        this.g = new AtomicLong();
        this.f = new AtomicInteger();
    }

    public void A(long j) {
        this.p = j > 2147483647L;
        this.i = j;
    }

    public void B(String str) {
        this.b = str;
    }

    public ContentValues C() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(f()));
        contentValues.put(MessageEncoder.ATTR_URL, m());
        contentValues.put(BaseOperation.KEY_PATH, g());
        contentValues.put("status", Byte.valueOf(i()));
        contentValues.put("sofar", Long.valueOf(h()));
        contentValues.put("total", Long.valueOf(l()));
        contentValues.put("errMsg", d());
        contentValues.put("etag", c());
        contentValues.put("connectionCount", Integer.valueOf(b()));
        contentValues.put("pathAsDirectory", Boolean.valueOf(q()));
        if (q() && e() != null) {
            contentValues.put(MessageEncoder.ATTR_FILENAME, e());
        }
        return contentValues;
    }

    public int b() {
        return this.n;
    }

    public String c() {
        return this.m;
    }

    public String d() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.e;
    }

    public int f() {
        return this.a;
    }

    public String g() {
        return this.c;
    }

    public long h() {
        return this.g.get();
    }

    public byte i() {
        return (byte) this.f.get();
    }

    public String j() {
        return td0.y(g(), q(), e());
    }

    public String k() {
        if (j() == null) {
            return null;
        }
        return td0.z(j());
    }

    public long l() {
        return this.i;
    }

    public String m() {
        return this.b;
    }

    public void n(long j) {
        this.g.addAndGet(j);
    }

    public boolean o() {
        return this.i == -1;
    }

    public boolean p() {
        return this.p;
    }

    public boolean q() {
        return this.d;
    }

    public void r() {
        this.n = 1;
    }

    public void s(int i) {
        this.n = i;
    }

    public void t(String str) {
        this.m = str;
    }

    public String toString() {
        return td0.n("id[%d], url[%s], path[%s], status[%d], sofar[%s], total[%d], etag[%s], %s", Integer.valueOf(this.a), this.b, this.c, Integer.valueOf(this.f.get()), this.g, Long.valueOf(this.i), this.m, super.toString());
    }

    public void u(String str) {
        this.j = str;
    }

    public void v(String str) {
        this.e = str;
    }

    public void w(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.e);
        parcel.writeByte((byte) this.f.get());
        parcel.writeLong(this.g.get());
        parcel.writeLong(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.m);
        parcel.writeInt(this.n);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
    }

    public void x(String str, boolean z) {
        this.c = str;
        this.d = z;
    }

    public void y(long j) {
        this.g.set(j);
    }

    public void z(byte b) {
        this.f.set(b);
    }

    public FileDownloadModel(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readByte() != 0;
        this.e = parcel.readString();
        this.f = new AtomicInteger(parcel.readByte());
        this.g = new AtomicLong(parcel.readLong());
        this.i = parcel.readLong();
        this.j = parcel.readString();
        this.m = parcel.readString();
        this.n = parcel.readInt();
        this.p = parcel.readByte() != 0;
    }
}
