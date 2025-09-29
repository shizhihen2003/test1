package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class se0 implements tj2 {
    public static final List a = Arrays.asList("PIXEL 3A", "PIXEL 3A XL");

    public static boolean a(sl slVar) {
        return a.contains(Build.MODEL.toUpperCase(Locale.US)) && ((Integer) slVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
