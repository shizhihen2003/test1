package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.websocket.OKWebSocketClient;
import defpackage.lx2;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v13 {
    public static v13 j = null;
    public static int k = 1;
    public static int l = 2;
    public Context g;
    public String h;
    public long a = 0;
    public boolean b = false;
    public ArrayList c = new ArrayList();
    public q03 d = new q03();
    public q03 e = new q03();
    public long f = 120000;
    public boolean i = false;

    public class a extends my2 {
        public final /* synthetic */ int b;

        public a(int i) {
            this.b = i;
        }

        @Override // defpackage.my2
        public final void a() {
            int i;
            StringBuilder sb = new StringBuilder("http://");
            sb.append(b23.I());
            sb.append("?host=dualstack-a.apilocate.amap.com&query=");
            sb.append(this.b == v13.l ? 6 : 4);
            String string = sb.toString();
            w13 w13Var = new w13();
            w13Var.J(string);
            w13Var.M(string);
            w13Var.f(lx2.a.SINGLE);
            w13Var.h(lx2.c.HTTP);
            try {
                ex2.b();
                JSONObject jSONObject = new JSONObject(new String(ex2.h(w13Var).a));
                String[] strArrN = v13.n(jSONObject.optJSONArray("ips"), v13.k);
                if (strArrN != null && strArrN.length > 0 && !v13.m(strArrN, v13.this.j(v13.k).d())) {
                    v13.this.j(v13.k).c(strArrN);
                    v13.this.r(v13.k);
                }
                String[] strArrN2 = v13.n(jSONObject.optJSONArray("ipsv6"), v13.l);
                if (strArrN2 != null && strArrN2.length > 0 && !v13.m(strArrN2, v13.this.j(v13.l).d())) {
                    v13.this.j(v13.l).c(strArrN2);
                    v13.this.r(v13.l);
                }
                if ((jSONObject.has("ips") || jSONObject.has("ipsv6")) && jSONObject.has(Conversation.TEMPORARYTTL) && (i = jSONObject.getInt(Conversation.TEMPORARYTTL)) > 30) {
                    v13.this.f = i * OKWebSocketClient.CODE.NORMAL_CLOSE;
                }
            } catch (Throwable th) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("key", "dnsError");
                    jSONObject2.put("reason", th.getMessage());
                } catch (Throwable unused) {
                }
                j23.n(v13.this.g, "O018", jSONObject2);
            }
        }
    }

    public v13(Context context) {
        this.g = context;
    }

    public static synchronized v13 e(Context context) {
        try {
            if (j == null) {
                j = new v13(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    public static boolean m(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0 || strArr.length != strArr2.length) {
            return false;
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (!strArr[i].equals(strArr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static String[] n(JSONArray jSONArray, int i) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new String[0];
        }
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String string = jSONArray.getString(i2);
            if (!TextUtils.isEmpty(string)) {
                if (i == l) {
                    string = "[" + string + "]";
                }
                strArr[i2] = string;
            }
        }
        return strArr;
    }

    public static String o(int i) {
        return i == l ? "last_ip_6" : "last_ip_4";
    }

    public final String c(y13 y13Var, int i) {
        try {
            if (b23.H() && y13Var != null) {
                String strT = y13Var.t();
                String host = new URL(strT).getHost();
                if (!"http://abroad.apilocate.amap.com/mobile/binary".equals(strT) && !"abroad.apilocate.amap.com".equals(host)) {
                    String str = "apilocate.amap.com".equalsIgnoreCase(host) ? "httpdns.apilocate.amap.com" : host;
                    if (!zu2.U(str)) {
                        return null;
                    }
                    String strQ = q(i);
                    if (!TextUtils.isEmpty(strQ)) {
                        y13Var.a0(strT.replace(host, strQ));
                        y13Var.q().put("host", str);
                        y13Var.d0(str);
                        y13Var.j(i == l);
                        return strQ;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final void f(int i) {
        if (j(i).j()) {
            p(i);
            return;
        }
        this.c.add(j(i).e());
        p(i);
        l(true, i);
    }

    public final void g(boolean z, int i) {
        j(i).g(z);
        if (z) {
            String strH = j(i).h();
            String strE = j(i).e();
            if (TextUtils.isEmpty(strE) || strE.equals(strH)) {
                return;
            }
            SharedPreferences.Editor editorC = k23.c(this.g, "cbG9jaXA");
            k23.j(editorC, o(i), strE);
            k23.f(editorC);
        }
    }

    public final q03 j(int i) {
        return i == l ? this.e : this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a A[Catch: all -> 0x000f, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0012, B:14:0x001a, B:23:0x0034, B:25:0x004e, B:26:0x0083), top: B:31:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[Catch: all -> 0x000f, LOOP:0: B:24:0x004c->B:25:0x004e, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0012, B:14:0x001a, B:23:0x0034, B:25:0x004e, B:26:0x0083), top: B:31:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void l(boolean r9, int r10) {
        /*
            r8 = this;
            monitor-enter(r8)
            if (r9 != 0) goto L12
            boolean r9 = defpackage.b23.G()     // Catch: java.lang.Throwable -> Lf
            if (r9 != 0) goto L12
            boolean r9 = r8.i     // Catch: java.lang.Throwable -> Lf
            if (r9 == 0) goto L12
            monitor-exit(r8)
            return
        Lf:
            r9 = move-exception
            goto L91
        L12:
            long r0 = r8.a     // Catch: java.lang.Throwable -> Lf
            r2 = 0
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 == 0) goto L34
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lf
            long r2 = r8.a     // Catch: java.lang.Throwable -> Lf
            long r4 = r0 - r2
            long r6 = r8.f     // Catch: java.lang.Throwable -> Lf
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L2a
            monitor-exit(r8)
            return
        L2a:
            long r0 = r0 - r2
            r2 = 60000(0xea60, double:2.9644E-319)
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 >= 0) goto L34
            monitor-exit(r8)
            return
        L34:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lf
            r8.a = r0     // Catch: java.lang.Throwable -> Lf
            r9 = 1
            r8.i = r9     // Catch: java.lang.Throwable -> Lf
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Lf
            java.lang.StackTraceElement[] r9 = r9.getStackTrace()     // Catch: java.lang.Throwable -> Lf
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> Lf
            r0.<init>()     // Catch: java.lang.Throwable -> Lf
            int r1 = r9.length     // Catch: java.lang.Throwable -> Lf
            r2 = 0
        L4c:
            if (r2 >= r1) goto L83
            r3 = r9[r2]     // Catch: java.lang.Throwable -> Lf
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf
            r4.<init>()     // Catch: java.lang.Throwable -> Lf
            java.lang.String r5 = r3.getClassName()     // Catch: java.lang.Throwable -> Lf
            r4.append(r5)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r5 = "("
            r4.append(r5)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r5 = r3.getMethodName()     // Catch: java.lang.Throwable -> Lf
            r4.append(r5)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r5 = ":"
            r4.append(r5)     // Catch: java.lang.Throwable -> Lf
            int r3 = r3.getLineNumber()     // Catch: java.lang.Throwable -> Lf
            r4.append(r3)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r3 = "),"
            r4.append(r3)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> Lf
            r0.append(r3)     // Catch: java.lang.Throwable -> Lf
            int r2 = r2 + 1
            goto L4c
        L83:
            ly2 r9 = defpackage.ly2.f()     // Catch: java.lang.Throwable -> Lf
            v13$a r0 = new v13$a     // Catch: java.lang.Throwable -> Lf
            r0.<init>(r10)     // Catch: java.lang.Throwable -> Lf
            r9.d(r0)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r8)
            return
        L91:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v13.l(boolean, int):void");
    }

    public final void p(int i) {
        if (j(i).i()) {
            SharedPreferences.Editor editorC = k23.c(this.g, "cbG9jaXA");
            k23.g(editorC, o(i));
            k23.f(editorC);
            j(i).b(false);
        }
    }

    public final String q(int i) {
        String str;
        int i2 = 0;
        l(false, i);
        String[] strArrD = j(i).d();
        if (strArrD == null || strArrD.length <= 0) {
            s(i);
            return j(i).e();
        }
        int length = strArrD.length;
        while (true) {
            if (i2 >= length) {
                str = null;
                break;
            }
            str = strArrD[i2];
            if (!this.c.contains(str)) {
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        j(i).a(str);
        return str;
    }

    public final void r(int i) {
        if (j(i).d() == null || j(i).d().length <= 0) {
            return;
        }
        String str = j(i).d()[0];
        if (str.equals(this.h) || this.c.contains(str)) {
            return;
        }
        this.h = str;
        SharedPreferences.Editor editorC = k23.c(this.g, "cbG9jaXA");
        k23.j(editorC, o(i), str);
        k23.f(editorC);
    }

    public final void s(int i) {
        String strE = k23.e(this.g, "cbG9jaXA", o(i), null);
        if (TextUtils.isEmpty(strE) || this.c.contains(strE)) {
            return;
        }
        j(i).a(strE);
        j(i).f(strE);
        j(i).b(true);
    }
}
