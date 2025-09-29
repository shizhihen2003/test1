package defpackage;

import android.os.Build;
import defpackage.ov;

/* loaded from: classes.dex */
public final class tp0 implements qr1 {
    public static boolean a() {
        return "HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean b() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean d() {
        return b() || a();
    }

    public boolean c(ov.a aVar) {
        return aVar != ep.h;
    }
}
