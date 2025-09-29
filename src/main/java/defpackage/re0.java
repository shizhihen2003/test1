package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import java.nio.BufferUnderflowException;

/* loaded from: classes.dex */
public abstract class re0 {
    public static boolean a(sl slVar) {
        Boolean bool = (Boolean) slVar.a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            b41.k("FlashAvailability", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean b(sl slVar) {
        try {
            return a(slVar);
        } catch (BufferUnderflowException unused) {
            return false;
        }
    }

    public static boolean c(sl slVar) {
        if (q30.a(qe0.class) == null) {
            return a(slVar);
        }
        b41.a("FlashAvailability", "Device has quirk " + qe0.class.getSimpleName() + ". Checking for flash availability safely...");
        return b(slVar);
    }
}
