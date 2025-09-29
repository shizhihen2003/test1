package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class np0 implements qr1 {
    public static final List a = Arrays.asList("sm-j700f", "sm-j710f");

    public static boolean a(sl slVar) {
        return a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) slVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
