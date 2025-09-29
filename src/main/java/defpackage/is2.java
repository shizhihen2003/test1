package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cn.leancloud.utils.NotificationCompat;
import com.amap.api.maps2d.AMapOptions;
import com.amap.api.maps2d.model.CameraPosition;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;

/* loaded from: classes.dex */
public class is2 implements ln0 {
    public static volatile Context c;
    public qm0 a;
    public AMapOptions b;

    public static void g() {
        int i = c.getResources().getDisplayMetrics().densityDpi;
        z33.l = i;
        if (i <= 320) {
            z33.j = 256;
        } else if (i <= 480) {
            z33.j = BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT;
        } else {
            z33.j = NotificationCompat.FLAG_GROUP_SUMMARY;
        }
        if (i <= 120) {
            z33.a = 0.5f;
        } else if (i <= 160) {
            z33.a = 0.6f;
        } else if (i <= 240) {
            z33.a = 0.87f;
        } else if (i <= 320) {
            z33.a = 1.0f;
        } else if (i <= 480) {
            z33.a = 1.5f;
        } else {
            z33.a = 1.8f;
        }
        if (z33.a <= 0.6f) {
            z33.c = 18;
        }
    }

    public static void h(Context context) {
        if (context != null) {
            c = context.getApplicationContext();
        }
    }

    @Override // defpackage.ln0
    public void a() {
        if (f() != null) {
            f().clear();
            f().destroy();
        }
        e(null);
    }

    @Override // defpackage.ln0
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        byte[] byteArray;
        if (this.a == null) {
            if (c == null && layoutInflater != null) {
                e(layoutInflater.getContext().getApplicationContext());
            }
            if (c == null) {
                throw new NullPointerException("Context 为 null 请在地图调用之前 使用 MapsInitializer.initialize(Context paramContext) 来设置Context");
            }
            g();
            this.a = new m03(c);
        }
        try {
            if (this.b == null && bundle != null && (byteArray = bundle.getByteArray("MapOptions")) != null) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                parcelObtain.setDataPosition(0);
                this.b = AMapOptions.CREATOR.createFromParcel(parcelObtain);
            }
            i(this.b);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.a.getView();
    }

    @Override // defpackage.ln0
    public void c(Bundle bundle) {
        if (this.a != null) {
            if (this.b == null) {
                this.b = new AMapOptions();
            }
            this.b = this.b.b(f().p());
            if (bundle != null) {
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    this.b.writeToParcel(parcelObtain, 0);
                    bundle.putByteArray("MapOptions", parcelObtain.marshall());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    @Override // defpackage.ln0
    public void d() {
        qm0 qm0Var = this.a;
        if (qm0Var != null) {
            qm0Var.d();
        }
    }

    @Override // defpackage.ln0
    public void e(Context context) {
        h(context);
    }

    @Override // defpackage.ln0
    public qm0 f() {
        if (this.a == null) {
            if (c == null) {
                throw new NullPointerException("Context 为 null 请在地图调用之前 使用 MapsInitializer.initialize(Context paramContext) 来设置Context");
            }
            g();
            this.a = new m03(c);
        }
        return this.a;
    }

    public final void i(AMapOptions aMapOptions) {
        if (aMapOptions == null || this.a == null) {
            return;
        }
        CameraPosition cameraPositionD = aMapOptions.d();
        if (cameraPositionD != null) {
            this.a.i(new tn(v33.f(cameraPositionD.a, cameraPositionD.b, cameraPositionD.d, cameraPositionD.c)));
        }
        gi2 gi2VarY = this.a.y();
        gi2VarY.d(aMapOptions.i().booleanValue());
        gi2VarY.e(aMapOptions.k().booleanValue());
        gi2VarY.f(aMapOptions.l().booleanValue());
        gi2VarY.a(aMapOptions.e().booleanValue());
        gi2VarY.c(aMapOptions.h().booleanValue());
        gi2VarY.b(aMapOptions.f());
        this.a.t(aMapOptions.g());
        this.a.h(aMapOptions.j().booleanValue());
    }

    @Override // defpackage.ln0
    public void onResume() {
        qm0 qm0Var = this.a;
        if (qm0Var != null) {
            qm0Var.onResume();
        }
    }
}
