package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.common.util.UriUtil;

/* loaded from: classes.dex */
public final class dv2 {
    public volatile b a = new b(0);
    public tw2 b = new tw2("HttpsDecisionUtil");

    public static class a {
        public static dv2 a = new dv2();
    }

    public static class b {
        public int a;
        public boolean b;
        public final boolean c;
        public boolean d;

        public b() {
            this.a = 0;
            this.b = true;
            this.c = true;
            this.d = false;
        }

        public final void a(Context context) {
            if (context != null && this.a <= 0) {
                this.a = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        public final void b(boolean z) {
            this.b = z;
        }

        public final boolean c() {
            int i;
            if (!this.d) {
                boolean z = Build.VERSION.SDK_INT >= 28;
                boolean z2 = !this.b || (i = this.a) <= 0 || i >= 28;
                if (!z || !z2) {
                    return false;
                }
            }
            return true;
        }

        public final void d(boolean z) {
            this.d = z;
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public static dv2 a() {
        return a.a;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith(UriUtil.HTTPS_SCHEME)) {
            return str;
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.scheme(UriUtil.HTTPS_SCHEME);
            return builderBuildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static void f(Context context) {
        g(context, true);
    }

    public static void g(Context context, boolean z) {
        SharedPreferences.Editor editorC = tw2.c(context, "open_common");
        tw2.k(editorC, "a3", z);
        tw2.f(editorC);
    }

    public static boolean j() {
        return false;
    }

    public final void c(Context context) {
        if (this.a == null) {
            this.a = new b((byte) 0);
        }
        this.a.b(tw2.l(context, "open_common", "a3", true));
        this.a.a(context);
        wv2.a(context).b();
    }

    public final void d(Context context, boolean z) {
        if (this.a == null) {
            this.a = new b((byte) 0);
        }
        g(context, z);
        this.a.b(z);
    }

    public final void e(boolean z) {
        if (this.a == null) {
            this.a = new b((byte) 0);
        }
        this.a.d(z);
    }

    public final boolean h() {
        if (this.a == null) {
            this.a = new b((byte) 0);
        }
        return this.a.c();
    }

    public final boolean i(boolean z) {
        if (j()) {
            return false;
        }
        return z || h();
    }
}
