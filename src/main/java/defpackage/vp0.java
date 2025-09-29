package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class vp0 implements tj2 {
    public static final List a = Arrays.asList("sm-a260f", "sm-j530f", "sm-j600g", "sm-j701f", "sm-g610f", "sm-j710mn");

    public static boolean a(sl slVar) {
        return a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) slVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
