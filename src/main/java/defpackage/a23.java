package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.FileUtil;
import com.facebook.common.time.Clock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class a23 {
    public static String S;
    public static String T;
    public String a = Constants.ModeFullCloud;
    public short b = 0;
    public String c = null;
    public String d = null;
    public String e = null;
    public String f = null;
    public String g = null;
    public String h = null;
    public String i = null;
    public String j = null;
    public String k = null;
    public String l = null;
    public String m = null;
    public String n = null;
    public String o = null;
    public String p = null;
    public String q = null;
    public String r = null;
    public String s = null;
    public String t = null;
    public String u = null;
    public String v = null;
    public String w = null;
    public String x = null;
    public String y = null;
    public int z = 0;
    public ArrayList A = new ArrayList();
    public ArrayList B = new ArrayList();
    public String C = null;
    public String D = null;
    public ArrayList E = new ArrayList();
    public String F = null;
    public String G = null;
    public byte[] H = null;
    public byte[] I = null;
    public int J = 0;
    public String K = null;
    public String L = null;
    public String M = null;
    public String N = null;
    public int O = 0;
    public List P = null;
    public List Q = Collections.synchronizedList(new ArrayList());
    public final int R = 3;

    public static int a(String str, byte[] bArr, int i) {
        try {
        } catch (Throwable th) {
            d23.h(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
        }
        if (TextUtils.isEmpty(str)) {
            bArr[i] = 0;
            return i + 1;
        }
        byte[] bytes = str.getBytes("GBK");
        int length = bytes.length;
        if (length > 127) {
            length = 127;
        }
        bArr[i] = (byte) length;
        int i2 = i + 1;
        System.arraycopy(bytes, 0, bArr, i2, length);
        return i2 + length;
    }

    public static void d(w03 w03Var, List list) {
        if (w03Var == null || list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(w03Var);
            return;
        }
        int i = -1;
        long jMin = Clock.MAX_TIME;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 >= size) {
                i = i3;
                break;
            }
            w03 w03Var2 = (w03) list.get(i2);
            if (w03Var.c() == null || !w03Var.c().equals(w03Var2.c())) {
                jMin = Math.min(jMin, w03Var2.t);
                if (jMin == w03Var2.t) {
                    i3 = i2;
                }
                i2++;
            } else {
                int i4 = w03Var.s;
                if (i4 != w03Var2.s) {
                    w03Var2.t = w03Var.t;
                    w03Var2.s = i4;
                }
            }
        }
        if (i >= 0) {
            if (size < 3) {
                list.add(w03Var);
            } else {
                if (w03Var.t <= jMin || i >= size) {
                    return;
                }
                list.remove(i);
                list.add(w03Var);
            }
        }
    }

    public final void b(Context context, boolean z, boolean z2, m13 m13Var, q13 q13Var, ConnectivityManager connectivityManager, String str, o13 o13Var) {
        String str2;
        String str3;
        String str4;
        NetworkInfo activeNetworkInfo;
        String strJ;
        String str5;
        ArrayList arrayList;
        String strJ2 = yu2.j(context);
        int iO = l23.O();
        this.K = str;
        this.P = null;
        if (z2) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        String str6 = str3;
        String str7 = str2;
        StringBuilder sb = new StringBuilder();
        int iB = m13Var.B();
        int iC = m13Var.C();
        TelephonyManager telephonyManagerD = m13Var.D();
        ArrayList arrayListV = m13Var.v();
        ArrayList arrayListW = m13Var.w();
        ArrayList arrayListP = q13Var.p();
        String str8 = iC == 2 ? Constants.ModeFullCloud : Constants.ModeFullMix;
        if (telephonyManagerD != null) {
            if (TextUtils.isEmpty(d23.h)) {
                try {
                    d23.h = bv2.O();
                } catch (Throwable th) {
                    d23.h(th, "Aps", "getApsReq part4");
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(d23.h);
            str4 = Constants.ModeFullCloud;
            if (zIsEmpty && Build.VERSION.SDK_INT < 29) {
                d23.h = "888888888888888";
            }
            if (TextUtils.isEmpty(d23.i)) {
                try {
                    d23.i = bv2.S();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    d23.h(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(d23.i) && Build.VERSION.SDK_INT < 29) {
                d23.i = "888888888888888";
            }
        } else {
            str4 = Constants.ModeFullCloud;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            d23.h(th3, "Aps", "getApsReq part");
            activeNetworkInfo = null;
        }
        boolean zH = q13Var.h(connectivityManager);
        if (l23.e(activeNetworkInfo) != -1) {
            strJ = l23.j(connectivityManager);
            str5 = zH ? Constants.ModeFullLocal : str4;
        } else {
            strJ = "";
            str5 = strJ;
        }
        if ((iB & 4) != 4 || arrayListW.isEmpty()) {
            this.B.clear();
        } else {
            this.B.clear();
            this.B.addAll(arrayListW);
        }
        this.A.clear();
        this.A.addAll(arrayListV);
        StringBuilder sb2 = new StringBuilder();
        if (q13Var.v()) {
            if (zH) {
                WifiInfo wifiInfoX = q13Var.x();
                if (q13.i(wifiInfoX)) {
                    sb2.append(wifiInfoX.getBSSID());
                    sb2.append(",");
                    int rssi = wifiInfoX.getRssi();
                    if (rssi < -128 || rssi > 127) {
                        rssi = 0;
                    }
                    sb2.append(rssi);
                    sb2.append(",");
                    String ssid = wifiInfoX.getSSID();
                    if (wifiInfoX.getSSID().getBytes("UTF-8").length >= 32) {
                        ssid = "unkwn";
                    }
                    sb2.append(ssid.replace("*", FileUtil.FILE_EXTENSION_SEPARATOR));
                }
            }
            if (arrayListP != null && (arrayList = this.E) != null) {
                arrayList.clear();
                this.E.addAll(arrayListP);
            }
        } else {
            q13Var.r();
            ArrayList arrayList2 = this.E;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.b = (short) 0;
        if (!z) {
            this.b = (short) 2;
        }
        this.c = str7;
        this.d = str6;
        this.f = Build.MODEL;
        this.g = "android" + Build.VERSION.RELEASE;
        this.h = l23.C(context);
        this.i = str8;
        this.j = Constants.ModeFullMix;
        this.k = Constants.ModeFullMix;
        this.l = Constants.ModeFullMix;
        this.m = Constants.ModeFullMix;
        this.n = Constants.ModeFullMix;
        this.o = strJ2;
        this.p = d23.h;
        this.q = d23.i;
        this.s = String.valueOf(iO);
        this.t = l23.a0(context);
        this.v = "6.4.0";
        this.w = null;
        this.u = "";
        this.x = strJ;
        this.y = str5;
        this.z = iB;
        this.C = m13Var.G();
        this.F = q13.A();
        this.D = sb2.toString();
        this.O = (int) ((l23.A() - q13Var.B()) / 1000);
        try {
            if (TextUtils.isEmpty(S)) {
                S = bv2.E(context);
            }
        } catch (Throwable unused2) {
        }
        try {
            if (TextUtils.isEmpty(T)) {
                T = bv2.o(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(this.M)) {
                this.M = bv2.D();
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = bv2.C(context);
            }
        } catch (Throwable unused5) {
        }
        try {
            this.P = o13Var.a(this.B, this.E);
            c(this.A, this.B);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        sb.delete(0, sb.length());
        sb2.delete(0, sb2.length());
    }

    public final void c(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                w03 w03Var = (w03) it.next();
                if (w03Var.r && w03Var.n) {
                    d(w03Var, this.Q);
                    return;
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        d((w03) arrayList.get(0), this.Q);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(44:14|15|21|(8:24|(1:26)(1:27)|28|(7:30|(1:32)(1:33)|34|(1:36)(1:37)|38|(1:40)(1:41)|42)(12:(11:45|(1:47)(1:48)|49|(1:51)(1:52)|53|(1:55)(1:56)|57|(1:59)(1:60)|61|(1:63)(1:64)|65)|66|(1:68)(1:69)|(1:71)|74|(1:76)(1:77)|78|(1:80)|81|(1:83)(1:84)|85|(2:87|(2:89|90)(3:91|(13:93|(1:95)(1:97)|96|98|(1:100)(1:102)|101|103|(1:105)(1:107)|106|(1:109)|112|(2:126|405)(9:114|(1:116)(1:118)|117|119|(1:121)|122|(1:124)|125|406)|127)|404))(1:(2:129|90)(1:130)))|43|66|(0)(0)|(9:71|74|(0)(0)|78|(0)|81|(0)(0)|85|(0)(0))(0))|131|(1:137)(3:388|135|136)|138|(1:204)(4:141|(8:143|(3:161|(1:163)|164)(1:(3:150|(1:152)|153)(7:155|(3:157|(1:159)|160)|165|(1:167)|171|(3:177|191|(1:395)(5:193|(1:195)|(1:198)|199|(3:201|189|393)(1:396)))(2:178|(2:190|394)(6:182|(1:184)|(1:187)|188|189|393))|202))|154|165|(2:168|167)(0)|171|(4:173|177|191|(0)(0))(0)|202)|392|203)|205|(1:235)(15:210|384|211|212|371|213|(1:215)|216|217|218|221|(1:223)|227|(2:229|230)|233)|236|(1:238)(7:239|(1:241)(1:242)|(1:244)|245|(10:247|375|248|249|251|(1:256)|257|(1:261)|(2:263|402)(1:403)|264)|401|265)|266|(2:370|267)|(1:269)(3:271|(1:273)|(1:275)(31:276|277|278|280|390|281|(1:283)|284|378|286|287|(3:373|289|290)|291|386|294|295|380|296|297|(1:299)(1:301)|300|302|(1:304)|305|(5:307|(1:309)(1:310)|311|(5:382|313|(5:316|(4:321|334|(1:336)|337)(2:322|(3:324|(1:326)|327)(2:328|(3:330|(1:332)|333)))|338|339|314)|397|340)|342)|343|(4:345|(1:347)(1:348)|349|(3:351|(6:354|(1:356)|357|(2:359|399)(1:400)|360|352)|398))|361|(1:363)|364|365))|270|280|390|281|(0)|284|378|286|287|(0)|291|386|294|295|380|296|297|(0)(0)|300|302|(0)|305|(0)|343|(0)|361|(0)|364|365) */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06df, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x06f5, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x06f6, code lost:
    
        r6 = r6 + r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0352 A[PHI: r0
      0x0352: PHI (r0v46 int) = (r0v45 int), (r0v45 int), (r0v152 int) binds: [B:132:0x0336, B:134:0x033b, B:369:0x0352] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x069b A[Catch: all -> 0x06c0, TryCatch #0 {all -> 0x06c0, blocks: (B:267:0x0697, B:269:0x069b, B:270:0x069e, B:271:0x06a0, B:275:0x06ac, B:276:0x06b0), top: B:370:0x0697 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06a0 A[Catch: all -> 0x06c0, TryCatch #0 {all -> 0x06c0, blocks: (B:267:0x0697, B:269:0x069b, B:270:0x069e, B:271:0x06a0, B:275:0x06ac, B:276:0x06b0), top: B:370:0x0697 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06d3 A[Catch: all -> 0x06df, TRY_LEAVE, TryCatch #11 {all -> 0x06df, blocks: (B:281:0x06cb, B:283:0x06d3), top: B:390:0x06cb }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x051f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] e() throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 2299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a23.e():byte[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017 A[Catch: all -> 0x0010, LOOP:0: B:10:0x0015->B:11:0x0017, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000c, B:13:0x001f, B:15:0x0022, B:17:0x002b, B:18:0x0033, B:9:0x0012, B:11:0x0017), top: B:22:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] f(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ":"
            java.lang.String[] r0 = r7.split(r0)
            r1 = 6
            byte[] r2 = new byte[r1]
            r3 = 0
            if (r0 == 0) goto L12
            int r4 = r0.length     // Catch: java.lang.Throwable -> L10
            if (r4 == r1) goto L1e
            goto L12
        L10:
            r0 = move-exception
            goto L41
        L12:
            java.lang.String[] r0 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L10
            r4 = r3
        L15:
            if (r4 >= r1) goto L1e
            java.lang.String r5 = "0"
            r0[r4] = r5     // Catch: java.lang.Throwable -> L10
            int r4 = r4 + 1
            goto L15
        L1e:
            r1 = r3
        L1f:
            int r4 = r0.length     // Catch: java.lang.Throwable -> L10
            if (r1 >= r4) goto L52
            r4 = r0[r1]     // Catch: java.lang.Throwable -> L10
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L10
            r5 = 2
            if (r4 <= r5) goto L33
            r4 = r0[r1]     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = r4.substring(r3, r5)     // Catch: java.lang.Throwable -> L10
            r0[r1] = r4     // Catch: java.lang.Throwable -> L10
        L33:
            r4 = r0[r1]     // Catch: java.lang.Throwable -> L10
            r5 = 16
            int r4 = java.lang.Integer.parseInt(r4, r5)     // Catch: java.lang.Throwable -> L10
            byte r4 = (byte) r4     // Catch: java.lang.Throwable -> L10
            r2[r1] = r4     // Catch: java.lang.Throwable -> L10
            int r1 = r1 + 1
            goto L1f
        L41:
            java.lang.String r1 = "getMacBa "
            java.lang.String r7 = r1.concat(r7)
            java.lang.String r1 = "Req"
            defpackage.d23.h(r0, r1, r7)
            java.lang.String r7 = "00:00:00:00:00:00"
            byte[] r2 = r6.f(r7)
        L52:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a23.f(java.lang.String):byte[]");
    }

    public final void g() {
        String[] strArr = {this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.D, this.F, this.G, S, this.M, this.N};
        for (int i = 0; i < 27; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                strArr[i] = "";
            }
        }
        if (TextUtils.isEmpty(this.j)) {
            this.j = Constants.ModeFullMix;
        } else if (!Constants.ModeFullMix.equals(this.j) && !Constants.ModeFullLocal.equals(this.j)) {
            this.j = Constants.ModeFullMix;
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = Constants.ModeFullMix;
        } else if (!Constants.ModeFullMix.equals(this.k) && !Constants.ModeFullCloud.equals(this.k)) {
            this.k = Constants.ModeFullMix;
        }
        if (TextUtils.isEmpty(this.y)) {
            this.y = Constants.ModeFullMix;
        } else if (!Constants.ModeFullCloud.equals(this.y) && !Constants.ModeFullLocal.equals(this.y)) {
            this.y = Constants.ModeFullMix;
        }
        if (!m13.p(this.z)) {
            this.z = 0;
        }
        if (this.H == null) {
            this.H = new byte[0];
        }
    }
}
