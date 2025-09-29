package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.am;
import defpackage.nh;
import defpackage.ti;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class mf2 {
    public final ti a;
    public final MutableLiveData b = new MutableLiveData(0);
    public final boolean c;
    public final Executor d;
    public boolean e;
    public nh.a f;
    public boolean g;

    public mf2(ti tiVar, sl slVar, Executor executor) {
        this.a = tiVar;
        this.d = executor;
        this.c = re0.c(slVar);
        tiVar.w(new ti.c() { // from class: kf2
            @Override // ti.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return this.a.i(totalCaptureResult);
            }
        });
    }

    public ListenableFuture d(final boolean z) {
        if (this.c) {
            k(this.b, Integer.valueOf(z ? 1 : 0));
            return nh.a(new nh.c() { // from class: jf2
                @Override // nh.c
                public final Object a(nh.a aVar) {
                    return this.a.h(z, aVar);
                }
            });
        }
        b41.a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
        return ri0.f(new IllegalStateException("No flash unit"));
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void g(nh.a aVar, boolean z) {
        if (!this.c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.e) {
                k(this.b, 0);
                if (aVar != null) {
                    aVar.f(new am.a("Camera is not active."));
                    return;
                }
                return;
            }
            this.g = z;
            this.a.z(z);
            k(this.b, Integer.valueOf(z ? 1 : 0));
            nh.a aVar2 = this.f;
            if (aVar2 != null) {
                aVar2.f(new am.a("There is a new enableTorch being set"));
            }
            this.f = aVar;
        }
    }

    public LiveData f() {
        return this.b;
    }

    public final /* synthetic */ Object h(final boolean z, final nh.a aVar) {
        this.d.execute(new Runnable() { // from class: lf2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g(aVar, z);
            }
        });
        return "enableTorch: " + z;
    }

    public final /* synthetic */ boolean i(TotalCaptureResult totalCaptureResult) {
        if (this.f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == this.g) {
                this.f.c(null);
                this.f = null;
            }
        }
        return false;
    }

    public void j(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        if (z) {
            return;
        }
        if (this.g) {
            this.g = false;
            this.a.z(false);
            k(this.b, 0);
        }
        nh.a aVar = this.f;
        if (aVar != null) {
            aVar.f(new am.a("Camera is not active."));
            this.f = null;
        }
    }

    public final void k(MutableLiveData mutableLiveData, Object obj) {
        if (zd2.b()) {
            mutableLiveData.setValue(obj);
        } else {
            mutableLiveData.postValue(obj);
        }
    }
}
