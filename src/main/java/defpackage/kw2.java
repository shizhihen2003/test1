package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public abstract class kw2 {
    public static final String a = "/a/";
    public static final String b = "b";
    public static final String c = "c";
    public static final String d = "d";
    public static final String e = "e";
    public static final String f = "f";
    public static final String g = "k";
    public static long h;
    public static Vector i = new Vector();

    public class a extends my2 {
        public final /* synthetic */ Context b;

        public a(Context context) {
            this.b = context;
        }

        @Override // defpackage.my2
        public final void a() {
            try {
                nw2.k(this.b);
                nw2.m(this.b);
                nw2.l(this.b);
                sx2.b(this.b);
                qx2.c(this.b);
            } catch (RejectedExecutionException unused) {
            } catch (Throwable th) {
                mw2.o(th, "Lg", "proL");
            }
        }
    }

    public static String a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    public static List b() {
        Vector vector;
        try {
            synchronized (Looper.getMainLooper()) {
                vector = i;
            }
            return vector;
        } catch (Throwable th) {
            th.printStackTrace();
            return i;
        }
    }

    public static void c(Context context) {
        try {
            if (System.currentTimeMillis() - h < 60000) {
                return;
            }
            h = System.currentTimeMillis();
            ly2.f().d(new a(context));
        } catch (Throwable th) {
            mw2.o(th, "Lg", "proL");
        }
    }

    public static void d(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static void e(lv2 lv2Var) {
        try {
            synchronized (Looper.getMainLooper()) {
                try {
                    if (lv2Var == null) {
                        return;
                    }
                    if (i.contains(lv2Var)) {
                        return;
                    }
                    i.add(lv2Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean f(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                String[] strArrSplit = str.split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                for (String str2 : strArrSplit) {
                    String strTrim = str2.trim();
                    if (!TextUtils.isEmpty(strTrim) && strTrim.startsWith("at ") && strTrim.contains("uncaughtException")) {
                        return false;
                    }
                }
                for (String str3 : strArrSplit) {
                    if (h(strArr, str3.trim())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static void g(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static boolean h(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                for (String str2 : strArr) {
                    str = str.trim();
                    if (str.startsWith("at ")) {
                        if (str.contains(str2 + FileUtil.FILE_EXTENSION_SEPARATOR) && str.endsWith(")") && !str.contains("uncaughtException")) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static String i(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + a + str;
    }
}
