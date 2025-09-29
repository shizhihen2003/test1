package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes2.dex */
public abstract class yr1 {

    public interface a {
        void a(Context context, String[] strArr, String str, File file, zr1 zr1Var);
    }

    public interface b {
        String a(String str);

        String b(String str);

        String[] c();

        void d(String str);

        void loadLibrary(String str);
    }

    public interface c {
    }

    public static void a(Context context, String str) {
        b(context, str, null, null);
    }

    public static void b(Context context, String str, String str2, c cVar) {
        new zr1().f(context, str, str2, cVar);
    }
}
