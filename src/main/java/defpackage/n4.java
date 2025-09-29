package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import defpackage.am;
import defpackage.dr2;
import defpackage.hk;
import defpackage.nh;

/* loaded from: classes.dex */
public final class n4 implements dr2.b {
    public final sl a;
    public final Range b;
    public nh.a d;
    public float c = 1.0f;
    public float e = 1.0f;

    public n4(sl slVar) {
        this.a = slVar;
        this.b = (Range) slVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
    }

    @Override // dr2.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f == null) {
                return;
            }
            if (this.e == f.floatValue()) {
                this.d.c(null);
                this.d = null;
            }
        }
    }

    @Override // dr2.b
    public float b() {
        return ((Float) this.b.getUpper()).floatValue();
    }

    @Override // dr2.b
    public float c() {
        return ((Float) this.b.getLower()).floatValue();
    }

    @Override // dr2.b
    public Rect d() {
        return (Rect) rn1.g((Rect) this.a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // dr2.b
    public void e(hk.a aVar) {
        aVar.d(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.c));
    }

    @Override // dr2.b
    public void f(float f, nh.a aVar) {
        this.c = f;
        nh.a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.f(new am.a("There is a new zoomRatio being set"));
        }
        this.e = this.c;
        this.d = aVar;
    }

    @Override // dr2.b
    public void g() {
        this.c = 1.0f;
        nh.a aVar = this.d;
        if (aVar != null) {
            aVar.f(new am.a("Camera is not active."));
            this.d = null;
        }
    }
}
