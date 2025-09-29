package defpackage;

import android.hardware.camera2.CameraCharacteristics;

/* loaded from: classes.dex */
public class m9 implements qr1 {
    public static boolean b(sl slVar) {
        Integer num = (Integer) slVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num == null) {
            return false;
        }
        num.intValue();
        return false;
    }

    public int a() {
        return 2;
    }
}
