package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes3.dex */
public interface di1 extends IInterface {

    public static abstract class a extends Binder implements di1 {

        /* renamed from: di1$a$a, reason: collision with other inner class name */
        public static class C0090a implements di1 {
            public static di1 b;
            public IBinder a;

            public C0090a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // defpackage.di1
            public String e(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.opencv.engine.OpenCVEngineInterface");
                    parcelObtain.writeString(str);
                    if (!this.a.transact(2, parcelObtain, parcelObtain2, 0) && a.c() != null) {
                        return a.c().e(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.di1
            public int h() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.opencv.engine.OpenCVEngineInterface");
                    if (!this.a.transact(1, parcelObtain, parcelObtain2, 0) && a.c() != null) {
                        return a.c().h();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.di1
            public boolean n(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.opencv.engine.OpenCVEngineInterface");
                    parcelObtain.writeString(str);
                    if (!this.a.transact(3, parcelObtain, parcelObtain2, 0) && a.c() != null) {
                        return a.c().n(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.di1
            public String w(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("org.opencv.engine.OpenCVEngineInterface");
                    parcelObtain.writeString(str);
                    if (!this.a.transact(4, parcelObtain, parcelObtain2, 0) && a.c() != null) {
                        return a.c().w(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static di1 a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("org.opencv.engine.OpenCVEngineInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof di1)) ? new C0090a(iBinder) : (di1) iInterfaceQueryLocalInterface;
        }

        public static di1 c() {
            return C0090a.b;
        }
    }

    String e(String str);

    int h();

    boolean n(String str);

    String w(String str);
}
