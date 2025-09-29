package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* loaded from: classes.dex */
public abstract class zn {

    public static class a extends Exception {
        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    public static void a(Context context, in inVar, ln lnVar) throws a {
        Integer numD;
        if (lnVar != null) {
            try {
                numD = lnVar.d();
                if (numD == null) {
                    b41.k("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e) {
                b41.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e);
                return;
            }
        } else {
            numD = null;
        }
        b41.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numD);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (lnVar == null || numD.intValue() == 1)) {
                ln.c.e(inVar.a());
            }
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (lnVar == null || numD.intValue() == 0) {
                    ln.b.e(inVar.a());
                }
            }
        } catch (IllegalArgumentException e2) {
            b41.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + inVar.a());
            throw new a("Expected camera missing from device.", e2);
        }
    }
}
