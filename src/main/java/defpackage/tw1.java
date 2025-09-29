package defpackage;

import android.os.Build;

/* loaded from: classes.dex */
public class tw1 implements qr1 {
    public static boolean a() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean b() {
        return a();
    }
}
