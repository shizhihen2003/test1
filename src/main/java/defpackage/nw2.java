package defpackage;

import android.content.Context;
import android.os.Build;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.websocket.OKWebSocketClient;
import com.alibaba.idst.nui.Constants;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class nw2 {
    public static WeakReference a = null;
    public static boolean b = true;
    public static WeakReference c = null;
    public static WeakReference d = null;
    public static String[] e = new String[10];
    public static int f = 0;
    public static boolean g = false;
    public static int h;
    public static lv2 i;

    public class a extends my2 {
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;
        public final /* synthetic */ gy2 d;

        public a(Context context, String str, gy2 gy2Var) {
            this.b = context;
            this.c = str;
            this.d = gy2Var;
        }

        @Override // defpackage.my2
        public final void a() {
            try {
                synchronized (nw2.class) {
                    try {
                        nx2 nx2VarA = tx2.a(nw2.a);
                        tx2.e(this.b, nx2VarA, this.c, OKWebSocketClient.CODE.NORMAL_CLOSE, 4096000, Constants.ModeFullCloud);
                        nx2VarA.f = this.d;
                        if (nx2VarA.g == null) {
                            nx2VarA.g = new xx2(new wx2(this.b, new by2(), new ww2(new yw2(new zw2())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", yu2.j(this.b), bv2.O(), bv2.X(this.b), yu2.f(this.b), Build.MODEL, yu2.e(this.b), yu2.h(this.b), Build.VERSION.RELEASE));
                        }
                        nx2VarA.h = Conversation.DEFAULT_CONVERSATION_EXPIRE_TIME_IN_MILLS;
                        ox2.a(nx2VarA);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                mw2.o(th2, "lg", "pul");
            }
        }
    }

    public static lv2 a(String str) {
        List<lv2> listB = kw2.b();
        if (listB == null) {
            listB = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (lv2 lv2Var : listB) {
                if (kw2.f(lv2Var.i(), str)) {
                    return lv2Var;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return mv2.a();
                } catch (xu2 e2) {
                    e2.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    lv2 lv2VarP = mv2.p();
                    lv2VarP.c(true);
                    return lv2VarP;
                } catch (xu2 e3) {
                    e3.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00b8 -> B:107:0x00fb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(java.util.List r11) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nw2.b(java.util.List):java.lang.String");
    }

    public static void d(Context context) {
        String strB;
        lv2 lv2Var;
        List listB = kw2.b();
        if (listB == null || listB.size() == 0 || (strB = b(listB)) == null || "".equals(strB) || (lv2Var = i) == null) {
            return;
        }
        e(context, lv2Var, 2, "ANR", strB);
    }

    public static void e(Context context, lv2 lv2Var, int i2, String str, String str2) {
        String str3;
        String strB = tx2.b();
        String strC = tx2.c(context, lv2Var);
        yu2.a(context);
        String strD = tx2.d(strC, strB, i2, str, str2);
        if (strD == null || "".equals(strD)) {
            return;
        }
        String strD2 = fv2.d(str2);
        if (i2 == 1) {
            str3 = kw2.b;
        } else if (i2 == 2) {
            str3 = kw2.d;
        } else if (i2 != 0) {
            return;
        } else {
            str3 = kw2.c;
        }
        String str4 = str3;
        nx2 nx2VarA = tx2.a(a);
        tx2.e(context, nx2VarA, str4, OKWebSocketClient.CODE.NORMAL_CLOSE, 4096000, Constants.ModeFullCloud);
        if (nx2VarA.e == null) {
            nx2VarA.e = new vw2(new ww2(new yw2(new zw2())));
        }
        try {
            ox2.c(strD2, mv2.o(strD.replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "<br/>")), nx2VarA);
        } catch (Throwable unused) {
        }
    }

    public static void f(Context context, gy2 gy2Var, String str) {
        ly2.f().d(new a(context, str, gy2Var));
    }

    public static void g(Context context, Throwable th, int i2, String str, String str2) {
        String strE = mv2.e(th);
        lv2 lv2VarA = a(strE);
        if (i(lv2VarA)) {
            String strReplaceAll = strE.replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "<br/>");
            String string = th.toString();
            if (string == null || "".equals(string)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append("class:");
                sb.append(str);
            }
            if (str2 != null) {
                sb.append(" method:");
                sb.append(str2);
                sb.append("$<br/>");
            }
            sb.append(strReplaceAll);
            e(context, lv2VarA, i2, string, sb.toString());
        }
    }

    public static void h(lv2 lv2Var, Context context, String str, String str2) {
        if (!i(lv2Var) || str == null || "".equals(str)) {
            return;
        }
        e(context, lv2Var, 1, str, str2);
    }

    public static boolean i(lv2 lv2Var) {
        return lv2Var != null && lv2Var.h();
    }

    public static String j() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 = f; i2 < 10 && i2 <= 9; i2++) {
                sb.append(e[i2]);
            }
            for (int i3 = 0; i3 < f; i3++) {
                sb.append(e[i3]);
            }
        } catch (Throwable th) {
            mw2.o(th, "alg", "gLI");
        }
        return sb.toString();
    }

    public static void k(Context context) {
        ey2 ey2Var = new ey2(b);
        b = false;
        f(context, ey2Var, kw2.c);
    }

    public static void l(Context context) {
        WeakReference weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference(new fy2(context, Conversation.DEFAULT_CONVERSATION_EXPIRE_TIME_IN_MILLS, "hKey", new hy2(context)));
        }
        f(context, (gy2) c.get(), kw2.d);
    }

    public static void m(Context context) {
        WeakReference weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference(new fy2(context, Conversation.DEFAULT_CONVERSATION_EXPIRE_TIME_IN_MILLS, "gKey", new hy2(context)));
        }
        f(context, (gy2) d.get(), kw2.b);
    }
}
