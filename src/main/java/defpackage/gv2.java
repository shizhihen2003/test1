package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class gv2 {
    public static volatile d a = d.Unknow;
    public static volatile f b = f.Unknow;
    public static volatile String c = "";
    public static volatile String d = "";
    public static volatile long e = -1;
    public static volatile c f = c.Unknow;
    public static volatile long g = -1;
    public static volatile String h = "";
    public static volatile String i = "";
    public static volatile long j = 0;
    public static volatile long k = 0;
    public static volatile boolean l = false;
    public static volatile boolean m = true;

    public class a extends my2 {
        public final /* synthetic */ Context b;

        public a(Context context) {
            this.b = context;
        }

        @Override // defpackage.my2
        public final void a() {
            Iterator it = gv2.m(gv2.t(this.b)).iterator();
            while (it.hasNext()) {
                gv2.g(this.b, ((File) it.next()).getName());
            }
            gv2.n(this.b);
        }
    }

    public class b extends my2 {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ long d;
        public final /* synthetic */ JSONObject e;

        public b(boolean z, Context context, long j, JSONObject jSONObject) {
            this.b = z;
            this.c = context;
            this.d = j;
            this.e = jSONObject;
        }

        @Override // defpackage.my2
        public final void a() {
            if (this.b) {
                Iterator it = gv2.m(gv2.t(this.c)).iterator();
                while (it.hasNext()) {
                    gv2.g(this.c, ((File) it.next()).getName());
                }
            }
            gv2.r(this.c);
            gv2.h(this.c, this.e, this.d);
            boolean zP = gv2.p(this.c, this.e);
            if (zP) {
                gv2.o(this.c, gv2.l(this.d));
            }
            if (this.b) {
                gv2.n(this.c);
            }
            if (zP) {
                return;
            }
            gv2.g(this.c, gv2.l(this.d));
        }
    }

    public enum c {
        Unknow(-1),
        NotAgree(0),
        DidAgree(1);

        public int a;

        c(int i) {
            this.a = i;
        }

        public static c b(int i) {
            c cVar = NotAgree;
            if (i == cVar.a()) {
                return cVar;
            }
            c cVar2 = DidAgree;
            return i == cVar2.a() ? cVar2 : Unknow;
        }

        public final int a() {
            return this.a;
        }
    }

    public enum d {
        Unknow(-1),
        NotContain(0),
        DidContain(1);

        public int a;

        d(int i) {
            this.a = i;
        }

        public static d b(int i) {
            d dVar = NotContain;
            if (i == dVar.a()) {
                return dVar;
            }
            d dVar2 = DidContain;
            return i == dVar2.a() ? dVar2 : Unknow;
        }

        public final int a() {
            return this.a;
        }
    }

    public enum e {
        SuccessCode(0),
        ShowUnknowCode(555570),
        ShowNoShowCode(555571),
        InfoUnknowCode(555572),
        InfoNotContainCode(555573),
        AgreeUnknowCode(555574),
        AgreeNotAgreeCode(555575),
        InvaildUserKeyCode(10001),
        IllegalArgument(20001);

        public final int a;

        e(int i) {
            this.a = i;
        }

        public final int a() {
            return this.a;
        }
    }

    public enum f {
        Unknow(-1),
        NotShow(0),
        DidShow(1);

        public int a;

        f(int i) {
            this.a = i;
        }

        public static f b(int i) {
            f fVar = NotShow;
            if (i == fVar.a()) {
                return fVar;
            }
            f fVar2 = DidShow;
            return i == fVar2.a() ? fVar2 : Unknow;
        }

        public final int a() {
            return this.a;
        }
    }

    public static synchronized jv2 a(Context context, lv2 lv2Var) {
        boolean z;
        try {
            if (context == null || lv2Var == null) {
                return new jv2(e.IllegalArgument, lv2Var);
            }
            if (!l) {
                s(context);
                l = true;
            }
            jv2 jv2Var = null;
            if (b != f.DidShow) {
                if (b == f.Unknow) {
                    jv2Var = new jv2(e.ShowUnknowCode, lv2Var);
                } else if (b == f.NotShow) {
                    jv2Var = new jv2(e.ShowNoShowCode, lv2Var);
                }
                z = false;
            } else {
                z = true;
            }
            if (z && a != d.DidContain) {
                if (a == d.Unknow) {
                    jv2Var = new jv2(e.InfoUnknowCode, lv2Var);
                } else if (a == d.NotContain) {
                    jv2Var = new jv2(e.InfoNotContainCode, lv2Var);
                }
                z = false;
            }
            if (z && f != c.DidAgree) {
                if (f == c.Unknow) {
                    jv2Var = new jv2(e.AgreeUnknowCode, lv2Var);
                } else if (f == c.NotAgree) {
                    jv2Var = new jv2(e.AgreeNotAgreeCode, lv2Var);
                }
                z = false;
            }
            if (k != j) {
                long j2 = j;
                k = j;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("privacyInfo", a.a());
                    jSONObject.put("privacyShow", b.a());
                    jSONObject.put("showTime", e);
                    jSONObject.put("show2SDK", c);
                    jSONObject.put("show2SDKVer", d);
                    jSONObject.put("privacyAgree", f.a());
                    jSONObject.put("agreeTime", g);
                    jSONObject.put("agree2SDK", h);
                    jSONObject.put("agree2SDKVer", i);
                    ly2.f().d(new b(m, context, j2, jSONObject));
                } catch (Throwable unused) {
                }
            } else if (m) {
                ly2.f().d(new a(context));
            }
            m = false;
            String strJ = yu2.j(context);
            if (strJ == null || strJ.length() <= 0) {
                jv2Var = new jv2(e.InvaildUserKeyCode, lv2Var);
                lv2Var.a();
                String.format("获取apikey失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(jv2Var.a.a()), jv2Var.b);
            }
            if (z) {
                jv2Var = new jv2(e.SuccessCode, lv2Var);
            } else {
                lv2Var.a();
                String.format("隐私合规校验失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(jv2Var.a.a()), jv2Var.b);
            }
            return jv2Var;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void e(Context context, c cVar, lv2 lv2Var) {
        if (context == null || lv2Var == null) {
            return;
        }
        try {
            if (!l) {
                s(context);
                l = true;
            }
            if (cVar != f) {
                f = cVar;
                h = lv2Var.a();
                i = lv2Var.e();
                long jCurrentTimeMillis = System.currentTimeMillis();
                g = jCurrentTimeMillis;
                j = jCurrentTimeMillis;
                r(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void f(Context context, f fVar, d dVar, lv2 lv2Var) {
        if (context == null || lv2Var == null) {
            return;
        }
        try {
            if (!l) {
                s(context);
                l = true;
            }
            Boolean bool = Boolean.FALSE;
            if (fVar != b) {
                bool = Boolean.TRUE;
                b = fVar;
            }
            if (dVar != a) {
                bool = Boolean.TRUE;
                a = dVar;
            }
            if (bool.booleanValue()) {
                c = lv2Var.a();
                d = lv2Var.e();
                long jCurrentTimeMillis = System.currentTimeMillis();
                e = jCurrentTimeMillis;
                j = jCurrentTimeMillis;
                r(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ void g(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(t(context) + "/" + str);
            if (file.exists()) {
                File file2 = new File(u(context) + "/" + str);
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                file.renameTo(file2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ void h(Context context, JSONObject jSONObject, long j2) {
        FileOutputStream fileOutputStream = null;
        try {
            byte[] bArrN = tw2.n(context, jSONObject.toString().getBytes());
            String strL = l(j2);
            File file = new File(t(context) + "/" + strL);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArrN);
                try {
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                fileOutputStream = fileOutputStream2;
                th = th2;
                try {
                    th.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                } catch (Throwable th4) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public static void i(Context context, boolean z, lv2 lv2Var) {
        e(context, z ? c.DidAgree : c.NotAgree, lv2Var);
    }

    public static void j(Context context, boolean z, boolean z2, lv2 lv2Var) {
        f(context, z2 ? f.DidShow : f.NotShow, z ? d.DidContain : d.NotContain, lv2Var);
    }

    public static String l(long j2) {
        return String.format("%d-%s", Long.valueOf(j2), "privacy.data");
    }

    public static ArrayList m(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                return arrayList;
            }
            File[] fileArrListFiles = file.listFiles();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void n(Context context) {
        try {
            Iterator it = m(u(context)).iterator();
            while (it.hasNext()) {
                File file = (File) it.next();
                try {
                    String name = file.getName();
                    if (name.endsWith("-privacy.data")) {
                        String[] strArrSplit = name.split("-");
                        if (strArrSplit == null && strArrSplit.length != 2) {
                            file.delete();
                        } else if (Long.parseLong(strArrSplit[0]) <= 0) {
                            file.delete();
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            byte[] bArr = new byte[fileInputStream.available()];
                            fileInputStream.read(bArr);
                            if (p(context, new JSONObject(new String(tw2.q(context, bArr))))) {
                                file.delete();
                            }
                        }
                    } else {
                        file.delete();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static /* synthetic */ void o(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(t(context) + "/" + str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean p(Context context, JSONObject jSONObject) {
        try {
            ow2 ow2Var = new ow2();
            ow2Var.m = context;
            ow2Var.l = jSONObject;
            new ex2();
            mx2 mx2VarH = ex2.h(ow2Var);
            if (mx2VarH == null) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject(mv2.g(mx2VarH.a));
            if (jSONObject2.has("status")) {
                return jSONObject2.getInt("status") == 1;
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static synchronized void r(Context context) {
        if (context == null) {
            return;
        }
        if (!l) {
            s(context);
            l = true;
        }
        try {
            tw2.e(context, "AMap.privacy.data", "AMap.privacy.data", String.format("%d&%d&%d&%s&%s&%d&%d&%s&%s&%d&%d", Integer.valueOf(a.a()), Integer.valueOf(b.a()), Long.valueOf(e), c, d, Integer.valueOf(f.a()), Long.valueOf(g), h, i, Long.valueOf(j), Long.valueOf(k)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void s(Context context) {
        String strD;
        if (context == null) {
            return;
        }
        try {
            strD = tw2.d(context, "AMap.privacy.data", "AMap.privacy.data");
        } catch (Throwable th) {
            th.printStackTrace();
            strD = null;
        }
        if (strD == null) {
            return;
        }
        String[] strArrSplit = strD.split("&");
        if (strArrSplit.length != 11) {
            return;
        }
        try {
            a = d.b(Integer.parseInt(strArrSplit[0]));
            b = f.b(Integer.parseInt(strArrSplit[1]));
            e = Long.parseLong(strArrSplit[2]);
            d = strArrSplit[3];
            d = strArrSplit[4];
            f = c.b(Integer.parseInt(strArrSplit[5]));
            g = Long.parseLong(strArrSplit[6]);
            h = strArrSplit[7];
            i = strArrSplit[8];
            j = Long.parseLong(strArrSplit[9]);
            k = Long.parseLong(strArrSplit[10]);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static String t(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Upload";
    }

    public static String u(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Reload";
    }
}
