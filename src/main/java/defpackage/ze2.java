package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;

/* loaded from: classes2.dex */
public abstract class ze2 {
    public static long a;
    public static String b;

    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextB = dl1.c().b();
            if (contextB == null) {
                contextB = this.a.getApplicationContext();
            }
            Toast.makeText(contextB, this.b, 0).show();
            String unused = ze2.b = this.b;
        }
    }

    public static boolean b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - a < 1000) {
            return true;
        }
        a = jCurrentTimeMillis;
        return false;
    }

    public static void c(Context context, String str) {
        if (b() && TextUtils.equals(str, b)) {
            return;
        }
        Context contextB = dl1.c().b();
        if (contextB == null) {
            contextB = context.getApplicationContext();
        }
        if (!zl1.m()) {
            zl1.n(new a(context, str));
        } else {
            Toast.makeText(contextB, str, 0).show();
            b = str;
        }
    }
}
