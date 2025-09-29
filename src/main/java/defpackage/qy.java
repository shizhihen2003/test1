package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import defpackage.am;
import defpackage.dr2;
import defpackage.hk;
import defpackage.nh;

/* loaded from: classes.dex */
public final class qy implements dr2.b {
    public final sl a;
    public nh.a c;
    public Rect b = null;
    public Rect d = null;

    public qy(sl slVar) {
        this.a = slVar;
    }

    public static Rect h(Rect rect, float f) {
        float fWidth = rect.width() / f;
        float fHeight = rect.height() / f;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    @Override // dr2.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.c.c(null);
            this.c = null;
            this.d = null;
        }
    }

    @Override // dr2.b
    public float b() {
        Float f = (Float) this.a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f == null) {
            return 1.0f;
        }
        return f.floatValue() < c() ? c() : f.floatValue();
    }

    @Override // dr2.b
    public float c() {
        return 1.0f;
    }

    @Override // dr2.b
    public Rect d() {
        Rect rect = this.b;
        return rect != null ? rect : i();
    }

    @Override // dr2.b
    public void e(hk.a aVar) {
        Rect rect = this.b;
        if (rect != null) {
            aVar.d(CaptureRequest.SCALER_CROP_REGION, rect);
        }
    }

    @Override // dr2.b
    public void f(float f, nh.a aVar) {
        this.b = h(i(), f);
        nh.a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.f(new am.a("There is a new zoomRatio being set"));
        }
        this.d = this.b;
        this.c = aVar;
    }

    @Override // dr2.b
    public void g() {
        this.d = null;
        this.b = null;
        nh.a aVar = this.c;
        if (aVar != null) {
            aVar.f(new am.a("Camera is not active."));
            this.c = null;
        }
    }

    public final Rect i() {
        return (Rect) rn1.g((Rect) this.a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }
}
