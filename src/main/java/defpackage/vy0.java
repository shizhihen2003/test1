package defpackage;

import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public final class vy0 implements k52 {
    public static final Set a = new HashSet(Arrays.asList("heroqltevzw", "heroqltetmo", "k61v1_basic_ref"));

    public static boolean a(sl slVar) {
        return a.contains(Build.DEVICE.toLowerCase(Locale.US));
    }
}
