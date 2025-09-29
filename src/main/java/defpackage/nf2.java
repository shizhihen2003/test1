package defpackage;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class nf2 implements qr1 {
    public static final List a = Arrays.asList("mi a1", "mi a2", "mi a2 lite", "redmi 4x", "redmi 5a", "redmi 6 pro");

    public static boolean a() {
        return a.contains(Build.MODEL.toLowerCase(Locale.US));
    }
}
