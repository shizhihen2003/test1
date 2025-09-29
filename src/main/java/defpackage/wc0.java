package defpackage;

import android.content.Context;
import android.os.Environment;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class wc0 {
    public static final HashMap a = new HashMap();

    public static void a() {
        a.clear();
    }

    public static String b(Context context, int i) {
        HashMap map = a;
        String str = (String) map.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        c(context);
        return (String) map.get(Integer.valueOf(i));
    }

    public static void c(Context context) {
        if (m2.a(context)) {
            HashMap map = a;
            if (map.get(1) == null) {
                map.put(1, context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getPath());
            }
            if (map.get(2) == null) {
                map.put(2, context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getPath());
            }
            if (map.get(3) == null) {
                map.put(3, context.getExternalFilesDir(Environment.DIRECTORY_MUSIC).getPath());
            }
        }
    }
}
