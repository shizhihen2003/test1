package defpackage;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public abstract class uk1 {
    public static boolean a(Context context, String str) {
        return yw.a(context, str) == 0;
    }

    public static void b(Activity activity, String str, int i) {
        c(activity, new String[]{str}, i);
    }

    public static void c(Activity activity, String[] strArr, int i) {
        w31.a("requestPermissions: " + strArr);
        l2.q(activity, strArr, i);
    }

    public static boolean d(String str, String[] strArr, int[] iArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(strArr[i]) && iArr[i] == 0) {
                return true;
            }
        }
        return false;
    }
}
