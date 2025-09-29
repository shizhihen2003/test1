package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.FileUtil;
import com.amap.api.col.p0002sl.lf;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s13 {
    public Hashtable a = new Hashtable();
    public long b = 0;
    public boolean c = false;
    public String d = "2.0.201501131131".replace(FileUtil.FILE_EXTENSION_SEPARATOR, "");
    public String e = null;
    public boolean f = true;
    public long g = 0;
    public String h = null;
    public w03 i = null;
    public String j = null;
    public long k = 0;
    public boolean l = true;
    public boolean m = true;
    public String n = String.valueOf(AMapLocationClientOption.e.DEFAULT);

    public static class a {
        public lf a = null;
        public String b = null;

        public final lf a() {
            return this.a;
        }

        public final void b(lf lfVar) {
            this.a = lfVar;
        }

        public final void c(String str) {
            if (TextUtils.isEmpty(str)) {
                this.b = null;
            } else {
                this.b = str.replace("##", "#");
            }
        }

        public final String d() {
            return this.b;
        }
    }

    public static void m(String str, Hashtable hashtable) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashtable.clear();
        for (String str2 : str.split("#")) {
            if (!TextUtils.isEmpty(str2) && !str2.contains("|")) {
                hashtable.put(str2, "");
            }
        }
    }

    public static boolean p(String str, lf lfVar) {
        if (TextUtils.isEmpty(str) || !l23.p(lfVar) || str.startsWith("#")) {
            return false;
        }
        return str.contains("network");
    }

    public static boolean q(String str, StringBuilder sb) {
        String strSubstring;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(sb) || !str.contains(",access") || sb.indexOf(",access") == -1) {
            return false;
        }
        String[] strArrSplit = str.split(",access");
        if (strArrSplit[0].contains("#")) {
            String str2 = strArrSplit[0];
            strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
        } else {
            strSubstring = strArrSplit[0];
        }
        if (TextUtils.isEmpty(strSubstring)) {
            return false;
        }
        return sb.toString().contains(strSubstring + ",access");
    }

    public static double[] s(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[3];
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < dArr.length; i3++) {
            double d4 = dArr[i3];
            d2 += d4 * d4;
            double d5 = dArr2[i3];
            d3 += d5 * d5;
            d += d4 * d5;
            if (d5 == 1.0d) {
                i2++;
                if (d4 == 1.0d) {
                    i++;
                }
            }
        }
        dArr3[0] = d / (Math.sqrt(d2) * Math.sqrt(d3));
        double d6 = i;
        dArr3[1] = (d6 * 1.0d) / i2;
        dArr3[2] = d6;
        for (int i4 = 0; i4 < 2; i4++) {
            if (dArr3[i4] > 1.0d) {
                dArr3[i4] = 1.0d;
            }
        }
        return dArr3;
    }

    public final lf a(Context context, String str, StringBuilder sb, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str) || !b23.r()) {
            return null;
        }
        String str2 = str + "&" + this.l + "&" + this.m + "&" + this.n;
        if (str2.contains("gps") || !b23.r() || sb == null) {
            return null;
        }
        if (u()) {
            v();
            return null;
        }
        if (z && !this.c) {
            try {
                String strD = d(str2, sb, context);
                v();
                h(context, strD, z2);
            } catch (Throwable unused) {
            }
        }
        if (this.a.isEmpty()) {
            return null;
        }
        return b(str2, sb, z2);
    }

    public final lf b(String str, StringBuilder sb, boolean z) {
        try {
            a aVarE = (str.contains("cgiwifi") || str.contains("wifi")) ? e(sb, str) : (str.contains("cgi") && this.a.containsKey(str) && ((ArrayList) this.a.get(str)).size() > 0) ? (a) ((ArrayList) this.a.get(str)).get(0) : null;
            if (aVarE != null && l23.p(aVarE.a())) {
                lf lfVarA = aVarE.a();
                lfVarA.R0("mem");
                lfVarA.X0(aVarE.d());
                if (!z && !b23.f(lfVarA.getTime())) {
                    Hashtable hashtable = this.a;
                    if (hashtable != null && hashtable.containsKey(str)) {
                        ((ArrayList) this.a.get(str)).remove(aVarE);
                    }
                }
                if (l23.p(lfVarA)) {
                    this.g = 0L;
                }
                lfVarA.s0(4);
                return lfVarA;
            }
        } catch (Throwable th) {
            d23.h(th, "Cache", "get1");
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.amap.api.col.p0002sl.lf c(defpackage.m13 r16, boolean r17, com.amap.api.col.p0002sl.lf r18, defpackage.q13 r19, java.lang.StringBuilder r20, java.lang.String r21, android.content.Context r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s13.c(m13, boolean, com.amap.api.col.2sl.lf, q13, java.lang.StringBuilder, java.lang.String, android.content.Context, boolean):com.amap.api.col.2sl.lf");
    }

    public final String d(String str, StringBuilder sb, Context context) {
        String strSubstring;
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            this.e = l23.d0(context);
            if (str.contains("&")) {
                str = str.substring(0, str.indexOf("&"));
            }
            String strSubstring2 = str.substring(str.lastIndexOf("#") + 1);
            if (strSubstring2.equals("cgi")) {
                jSONObject.put("cgi", str.substring(0, str.length() - 12));
            } else if (!TextUtils.isEmpty(sb) && sb.indexOf(",access") != -1) {
                jSONObject.put("cgi", str.substring(0, str.length() - (strSubstring2.length() + 9)));
                String[] strArrSplit = sb.toString().split(",access");
                if (strArrSplit[0].contains("#")) {
                    String str2 = strArrSplit[0];
                    strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
                } else {
                    strSubstring = strArrSplit[0];
                }
                jSONObject.put("mmac", strSubstring);
            }
            return cv2.f(r13.e(jSONObject.toString().getBytes("UTF-8"), this.e));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final a e(StringBuilder sb, String str) {
        a aVar;
        char c;
        a aVar2;
        if (this.a.isEmpty() || TextUtils.isEmpty(sb)) {
            return null;
        }
        if (!this.a.containsKey(str)) {
            return null;
        }
        Hashtable hashtable = new Hashtable();
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        ArrayList arrayList = (ArrayList) this.a.get(str);
        char c2 = 1;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            a aVar3 = (a) arrayList.get(size);
            if (!TextUtils.isEmpty(aVar3.d())) {
                if (!q(aVar3.d(), sb)) {
                    c = 0;
                } else {
                    if (l23.s(aVar3.d(), sb.toString())) {
                        aVar2 = aVar3;
                        aVar = aVar2;
                        break;
                    }
                    c = c2;
                }
                m(aVar3.d(), hashtable);
                m(sb.toString(), hashtable2);
                hashtable3.clear();
                Iterator it = hashtable.keySet().iterator();
                while (it.hasNext()) {
                    hashtable3.put((String) it.next(), "");
                }
                Iterator it2 = hashtable2.keySet().iterator();
                while (it2.hasNext()) {
                    hashtable3.put((String) it2.next(), "");
                }
                Set setKeySet = hashtable3.keySet();
                double[] dArr = new double[setKeySet.size()];
                double[] dArr2 = new double[setKeySet.size()];
                Iterator it3 = setKeySet.iterator();
                int i = 0;
                while (it3 != null && it3.hasNext()) {
                    String str2 = (String) it3.next();
                    double d = 0.0d;
                    dArr[i] = hashtable.containsKey(str2) ? 1.0d : 0.0d;
                    if (hashtable2.containsKey(str2)) {
                        d = 1.0d;
                    }
                    dArr2[i] = d;
                    i++;
                }
                setKeySet.clear();
                double[] dArrS = s(dArr, dArr2);
                if (dArrS[0] < 0.800000011920929d) {
                    aVar2 = aVar3;
                    if (dArrS[c2] >= Math.min(b23.u(), 0.618d) || (c != 0 && dArrS[0] >= Math.min(b23.u(), 0.618d))) {
                        aVar = aVar2;
                        break;
                    }
                } else {
                    aVar2 = aVar3;
                    aVar = aVar2;
                    break;
                }
            }
            size--;
            c2 = 1;
        }
        aVar = null;
        hashtable.clear();
        hashtable2.clear();
        hashtable3.clear();
        return aVar;
    }

    public final void f() {
        this.g = 0L;
        this.h = null;
    }

    public final void g(Context context) {
        if (this.c) {
            return;
        }
        try {
            v();
            h(context, null, false);
        } catch (Throwable th) {
            d23.h(th, "Cache", "loadDB");
        }
        this.c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02b4 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b9 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x027e A[EDGE_INSN: B:134:0x027e->B:91:0x027e BREAK  A[LOOP:0: B:40:0x00d8->B:93:0x028e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028e A[LOOP:0: B:40:0x00d8->B:93:0x028e, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(android.content.Context r20, java.lang.String r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s13.h(android.content.Context, java.lang.String, boolean):void");
    }

    public final void i(AMapLocationClientOption aMapLocationClientOption) {
        this.m = aMapLocationClientOption.v();
        this.l = aMapLocationClientOption.w();
        this.f = aMapLocationClientOption.t();
        this.n = String.valueOf(aMapLocationClientOption.i());
    }

    public final void j(String str) {
        this.h = str;
    }

    /* JADX WARN: Finally extract failed */
    public final void k(String str, AMapLocation aMapLocation, StringBuilder sb, Context context) {
        if (context == null) {
            return;
        }
        if (this.e == null) {
            this.e = l23.d0(context);
        }
        String strD = d(str, sb, context);
        StringBuilder sb2 = new StringBuilder();
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            sb2.append("CREATE TABLE IF NOT EXISTS hist");
            sb2.append(this.d);
            sb2.append(" (feature VARCHAR PRIMARY KEY, nb VARCHAR, loc VARCHAR, time VARCHAR);");
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString());
            sb2.delete(0, sb2.length());
            sb2.append("REPLACE INTO ");
            sb2.append("hist");
            sb2.append(this.d);
            sb2.append(" VALUES (?, ?, ?, ?)");
            Object[] objArr = new Object[4];
            objArr[0] = strD;
            byte[] bArrE = r13.e(sb.toString().getBytes("UTF-8"), this.e);
            objArr[1] = bArrE;
            objArr[2] = r13.e(aMapLocation.C0().getBytes("UTF-8"), this.e);
            objArr[3] = Long.valueOf(aMapLocation.getTime());
            for (int i = 1; i < 3; i++) {
                objArr[i] = cv2.f((byte[]) objArr[i]);
            }
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString(), objArr);
            sb2.delete(0, sb2.length());
            sb2.delete(0, sb2.length());
            if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
        } catch (Throwable th) {
            try {
                d23.h(th, "DB", "updateHist");
                sb2.delete(0, sb2.length());
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Throwable th2) {
                sb2.delete(0, sb2.length());
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                throw th2;
            }
        }
    }

    public final void l(String str, StringBuilder sb, lf lfVar, Context context, boolean z) {
        try {
            if (l23.p(lfVar)) {
                String str2 = str + "&" + lfVar.S() + "&" + lfVar.Z0() + "&" + lfVar.a1();
                if (!p(str2, lfVar) || lfVar.Q0().equals("mem") || lfVar.Q0().equals("file") || lfVar.Q0().equals("wifioff") || "-3".equals(lfVar.O0())) {
                    return;
                }
                if (u()) {
                    v();
                }
                JSONObject jSONObjectS0 = lfVar.S0();
                if (l23.t(jSONObjectS0, "offpct")) {
                    jSONObjectS0.remove("offpct");
                    lfVar.H0(jSONObjectS0);
                }
                if (str2.contains("wifi")) {
                    if (TextUtils.isEmpty(sb)) {
                        return;
                    }
                    if (lfVar.getAccuracy() >= 300.0f) {
                        int i = 0;
                        for (String str3 : sb.toString().split("#")) {
                            if (str3.contains(",")) {
                                i++;
                            }
                        }
                        if (i >= 8) {
                            return;
                        }
                    } else if (lfVar.getAccuracy() <= 3.0f) {
                        return;
                    }
                    if (str2.contains("cgiwifi") && !TextUtils.isEmpty(lfVar.U0())) {
                        String strReplace = str2.replace("cgiwifi", "cgi");
                        lf lfVarW0 = lfVar.W0();
                        if (l23.p(lfVarW0)) {
                            l(strReplace, new StringBuilder(), lfVarW0, context, true);
                        }
                    }
                } else if (str2.contains("cgi") && ((sb != null && sb.indexOf(",") != -1) || Constants.ModeAsrCloud.equals(lfVar.O0()))) {
                    return;
                }
                lf lfVarB = b(str2, sb, false);
                if (l23.p(lfVarB) && lfVarB.C0().equals(lfVar.D0(3))) {
                    return;
                }
                this.b = l23.A();
                a aVar = new a();
                aVar.b(lfVar);
                aVar.c(TextUtils.isEmpty(sb) ? null : sb.toString());
                if (this.a.containsKey(str2)) {
                    ((ArrayList) this.a.get(str2)).add(aVar);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aVar);
                    this.a.put(str2, arrayList);
                }
                if (z) {
                    try {
                        k(str2, lfVar, sb, context);
                    } catch (Throwable th) {
                        d23.h(th, "Cache", "add");
                    }
                }
            }
        } catch (Throwable th2) {
            d23.h(th2, "Cache", "add");
        }
    }

    public final void n(w03 w03Var) {
        this.i = w03Var;
    }

    public final boolean o(lf lfVar, boolean z) {
        if (r(z)) {
            return lfVar == null || b23.f(lfVar.getTime()) || z;
        }
        return false;
    }

    public final boolean r(boolean z) {
        if (b23.r() || z) {
            return this.f || b23.t() || z;
        }
        return false;
    }

    public final void t(Context context) {
        try {
            v();
            w(context);
            this.c = false;
            this.h = null;
            this.k = 0L;
        } catch (Throwable th) {
            d23.h(th, "Cache", "destroy part");
        }
    }

    public final boolean u() {
        long jA = l23.A();
        long j = this.b;
        long j2 = jA - j;
        if (j == 0) {
            return false;
        }
        return this.a.size() > 360 || j2 > 172800000;
    }

    public final void v() {
        this.b = 0L;
        if (!this.a.isEmpty()) {
            this.a.clear();
        }
        this.c = false;
    }

    /* JADX WARN: Finally extract failed */
    public final void w(Context context) {
        if (context == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            if (!l23.n(sQLiteDatabaseOpenOrCreateDatabase, "hist")) {
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
                return;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.delete("hist" + this.d, "time<?", new String[]{String.valueOf(l23.f() - 172800000)});
            } catch (Throwable th) {
                d23.h(th, "DB", "clearHist");
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    message.contains("no such table");
                }
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                return;
            }
            sQLiteDatabaseOpenOrCreateDatabase.close();
        } catch (Throwable th2) {
            try {
                d23.h(th2, "DB", "clearHist p2");
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Throwable th3) {
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                throw th3;
            }
        }
    }
}
