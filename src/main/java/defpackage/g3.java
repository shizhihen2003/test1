package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;

/* loaded from: classes.dex */
public class g3 implements qr1 {
    public static boolean a(sl slVar) {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) slVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
