package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import defpackage.pk;

/* loaded from: classes.dex */
public final class bp extends CameraCaptureSession.CaptureCallback {
    public final ok a;

    public bp(ok okVar) {
        if (okVar == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.a = okVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        hb2 hb2VarA;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            rn1.b(tag instanceof hb2, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            hb2VarA = (hb2) tag;
        } else {
            hb2VarA = hb2.a();
        }
        this.a.b(new xh(hb2VarA, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.a.c(new pk(pk.a.ERROR));
    }
}
