package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* loaded from: classes2.dex */
public abstract class sz1 {
    public static String a(Context context, String str, String str2) {
        return b(context, str, str2, "");
    }

    public static String b(Context context, String str, String str2, String str3) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (ol1.h(str)) {
            return null;
        }
        String strC = il1.c(context, str2, str3);
        if (il1.r(ol1.d(str) ? gl1.a(context, Uri.parse(str)) : new FileInputStream(str), new FileOutputStream(strC))) {
            return strC;
        }
        return null;
    }
}
