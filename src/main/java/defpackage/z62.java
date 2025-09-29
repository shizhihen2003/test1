package defpackage;

import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public class z62 implements qr1 {
    public static boolean a() {
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return "SAMSUNG".equals(str.toUpperCase(locale)) && Build.MODEL.toUpperCase(locale).startsWith("SM-A716");
    }
}
