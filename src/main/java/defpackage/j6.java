package defpackage;

import android.hardware.camera2.CameraManager;

/* loaded from: classes.dex */
public abstract class j6 {
    public static void a(CameraManager.AvailabilityCallback availabilityCallback) {
        availabilityCallback.onCameraAccessPrioritiesChanged();
    }
}
