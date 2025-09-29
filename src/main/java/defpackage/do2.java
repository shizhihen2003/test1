package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.nh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class do2 {
    public final boolean a;
    public final ListenableFuture c;
    public nh.a d;
    public boolean e;
    public final Object b = new Object();
    public final CameraCaptureSession.CaptureCallback f = new a();

    public class a extends CameraCaptureSession.CaptureCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
            nh.a aVar = do2.this.d;
            if (aVar != null) {
                aVar.d();
                do2.this.d = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
            nh.a aVar = do2.this.d;
            if (aVar != null) {
                aVar.c(null);
                do2.this.d = null;
            }
        }
    }

    public interface b {
        ListenableFuture a(CameraDevice cameraDevice, j22 j22Var, List list);
    }

    public interface c {
        int a(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);
    }

    public do2(rr1 rr1Var) {
        this.a = rr1Var.a(aq.class);
        if (i()) {
            this.c = nh.a(new nh.c() { // from class: bo2
                @Override // nh.c
                public final Object a(nh.a aVar) {
                    return this.a.d(aVar);
                }
            });
        } else {
            this.c = ri0.h(null);
        }
    }

    public static /* synthetic */ ListenableFuture e(b bVar, CameraDevice cameraDevice, j22 j22Var, List list, List list2) {
        return bVar.a(cameraDevice, j22Var, list);
    }

    public ListenableFuture c() {
        return ri0.j(this.c);
    }

    public final /* synthetic */ Object d(nh.a aVar) {
        this.d = aVar;
        return "WaitForRepeatingRequestStart[" + this + "]";
    }

    public void f() {
        synchronized (this.b) {
            try {
                if (i() && !this.e) {
                    this.c.cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ListenableFuture g(final CameraDevice cameraDevice, final j22 j22Var, final List list, List list2, final b bVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ja2) it.next()).m());
        }
        return oi0.a(ri0.n(arrayList)).e(new u9() { // from class: co2
            @Override // defpackage.u9
            public final ListenableFuture apply(Object obj) {
                return do2.e(bVar, cameraDevice, j22Var, list, (List) obj);
            }
        }, go.a());
    }

    public int h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback, c cVar) {
        int iA;
        synchronized (this.b) {
            try {
                if (i()) {
                    captureCallback = lj.b(this.f, captureCallback);
                    this.e = true;
                }
                iA = cVar.a(captureRequest, captureCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iA;
    }

    public boolean i() {
        return this.a;
    }
}
