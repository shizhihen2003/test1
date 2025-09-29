package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.leancloud.im.SignatureFactory;
import com.alibaba.idst.nui.Constants;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import defpackage.lx2;
import defpackage.zu2;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes.dex */
public final class hx2 {
    public static SoftReference s;
    public static SoftReference t;
    public boolean a;
    public SSLContext b;
    public Proxy c;
    public String g;
    public d h;
    public boolean j;
    public String k;
    public String l;
    public volatile boolean d = false;
    public long e = -1;
    public long f = 0;
    public String i = "";
    public boolean m = false;
    public boolean n = false;
    public String o = "";
    public String p = "";
    public String q = "";
    public f r = new f();

    public static class a implements Cloneable, Comparable {
        public int a;
        public String b;
        public String c;
        public String d;
        public String e;
        public int f;
        public int g;
        public int i;
        public long j;
        public volatile AtomicInteger m = new AtomicInteger(1);

        public a(c cVar) {
            this.b = cVar.c;
            this.c = cVar.e;
            this.e = cVar.d;
            this.f = cVar.q;
            this.g = cVar.r;
            this.i = cVar.b.a();
            this.d = cVar.a;
            this.j = cVar.f;
            if (this.f == 10) {
                this.a = 0;
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            String str;
            String str2;
            String str3;
            String str4;
            try {
                String str5 = this.f + "#";
                if (TextUtils.isEmpty(this.e)) {
                    str = str5 + "-#";
                } else {
                    str = str5 + this.e + "#";
                }
                String str6 = (str + this.i + "#") + this.m + "#";
                if (TextUtils.isEmpty(this.b)) {
                    str2 = str6 + "-#";
                } else {
                    str2 = str6 + this.b + "#";
                }
                if (this.f == 1) {
                    str3 = str2 + this.d + "#";
                } else {
                    str3 = str2 + "-#";
                }
                if (this.f == 1) {
                    str4 = str3 + this.j + "#";
                } else {
                    str4 = str3 + "-#";
                }
                String strF = cv2.f(ax2.a(((str4 + this.c + "#") + this.g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                hx2.i();
                return strF;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.a - ((a) obj).a;
        }
    }

    public static class b {
        public HttpURLConnection a;
        public int b = this.b;
        public int b = this.b;

        public b(HttpURLConnection httpURLConnection) {
            this.a = httpURLConnection;
        }
    }

    public static class c implements Cloneable {
        public String a = "";
        public lx2.b b = lx2.b.FIRST_NONDEGRADE;
        public String c = "";
        public String d = "";
        public String e = "";
        public long f = 0;
        public long g = 0;
        public long i = 0;
        public long j = 0;
        public long m = 0;
        public String n = "-";
        public String p = "-";
        public int q = 0;
        public int r = 0;

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            String str;
            String str2;
            if (TextUtils.isEmpty(this.c)) {
                str = "-#";
            } else {
                str = this.c + "#";
            }
            if (TextUtils.isEmpty(this.d)) {
                str2 = str + "-#";
            } else {
                str2 = str + this.d + "#";
            }
            String strF = cv2.f(ax2.a(((((str2 + this.b.a() + "#") + this.i + "#") + this.m + "#") + this.f).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            hx2.i();
            return strF;
        }

        public final String toString() {
            return "RequestInfo{csid='" + this.a + "', degradeType=" + this.b + ", serverIp='" + this.c + "', path='" + this.d + "', hostname='" + this.e + "', totalTime=" + this.f + ", DNSTime=" + this.g + ", connectionTime=" + this.i + ", writeTime=" + this.j + ", readTime=" + this.m + ", serverTime='" + this.n + "', datasize='" + this.p + "', errorcode=" + this.q + ", errorcodeSub=" + this.r + '}';
        }
    }

    public static class e implements HostnameVerifier {
        public String a;
        public String b;

        public e() {
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        public final String a() {
            return this.b;
        }

        public final void b(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(this.a) || !str.contains(":") || (strArrSplit = str.split(":")) == null || strArrSplit.length <= 0) {
                this.a = str;
            } else {
                this.a = strArrSplit[0];
            }
        }

        public final void c(String str) {
            this.b = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            return !TextUtils.isEmpty(this.a) ? this.a.equals(str) : !TextUtils.isEmpty(this.b) ? defaultHostnameVerifier.verify(this.b, sSLSession) : defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    public class f {
        public long a = 0;
        public long b = 0;
        public c c = new c();
        public a d;
        public c e;
        public String f;
        public URL g;

        public f() {
        }

        public final void a() {
            this.c.i = SystemClock.elapsedRealtime() - this.b;
        }

        public final void b(int i) {
            "----errorcode-----".concat(String.valueOf(i));
            hx2.i();
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                c cVar = this.c;
                cVar.q = i;
                if (cVar.b.e()) {
                    zu2.s(false, this.c.e);
                }
                boolean zL = hx2.this.l(this.c.e);
                if (zL) {
                    if (hx2.this.n && !TextUtils.isEmpty(hx2.this.l) && this.c.b.b()) {
                        zu2.L();
                    }
                    if (this.c.b.c()) {
                        zu2.s(this.c.b.c(), this.c.e);
                    }
                    zu2.J(this.e);
                    zu2.r(false, this.d);
                    zu2.D(this.c);
                }
                zu2.q(this.g.toString(), this.c.b.c(), true, zL);
                this.c.toString();
                hx2.i();
            } catch (Throwable unused) {
            }
        }

        public final void c(long j) {
            this.c.p = new DecimalFormat("0.00").format(j / 1024.0f);
        }

        public final void d(lx2 lx2Var, URL url) {
            this.g = url;
            this.c.d = url.getPath();
            this.c.e = url.getHost();
            if (!TextUtils.isEmpty(hx2.this.l) && lx2Var.F().b()) {
                c cVar = this.c;
                cVar.c = cVar.e.replace("[", "").replace("]", "");
                this.c.e = hx2.this.l;
            }
            if (lx2Var.F().b()) {
                lx2Var.r(this.c.e);
            }
            if (lx2Var.F().d()) {
                this.f = lx2Var.I();
            }
        }

        public final void e(mx2 mx2Var) {
            c cVarClone;
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                if (mx2Var != null) {
                    mx2Var.f = this.c.b.c();
                }
                if (this.c.b.b()) {
                    c cVar = this.c;
                    if (cVar.f > RetrofitCreator.Config.DEFAULT_TIMEOUT) {
                        zu2.s(false, cVar.e);
                    }
                }
                if (this.c.b.d()) {
                    zu2.s(false, this.f);
                }
                boolean zL = hx2.this.l(this.c.e);
                if (zL) {
                    zu2.J(this.c);
                    zu2.r(true, this.d);
                    c cVar2 = this.c;
                    if (cVar2.f > zu2.s && (cVarClone = cVar2.clone()) != null) {
                        cVarClone.q = 1;
                        zu2.D(cVarClone);
                        cVarClone.toString();
                        hx2.i();
                    }
                }
                zu2.q(this.g.toString(), this.c.b.c(), false, zL);
                this.c.toString();
                hx2.i();
            } catch (Throwable unused) {
            }
        }

        public final void f() {
            this.c.j = SystemClock.elapsedRealtime() - this.b;
        }

        public final void g(int i) {
            this.c.r = i;
        }

        public final void h() {
            this.c.m = SystemClock.elapsedRealtime() - this.b;
        }

        public final void i() {
            c cVarClone = this.c.clone();
            if (this.c.f > zu2.s) {
                cVarClone.q = 1;
            }
            zu2.m(cVarClone);
        }
    }

    public hx2() {
        zu2.O();
        try {
            this.g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            hw2.e(th, "ht", "ic");
        }
    }

    public static int a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return 4101;
        }
        if (exc instanceof SSLKeyException) {
            return SignatureFactory.SIGNATURE_FAILED_LOGIN;
        }
        if (exc instanceof SSLProtocolException) {
            return 4103;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return 4104;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        if (exc instanceof ConnectTimeoutException) {
            return 2101;
        }
        return exc instanceof SocketTimeoutException ? 2102 : 0;
    }

    public static String f(String str, String str2) {
        String str3 = Build.MANUFACTURER;
        Context context = zu2.g;
        return String.format("platform=Android&sdkversion=%s&product=%s&manufacture=%s&abitype=%s", str, str2, str3, context != null ? mv2.d(context) : "");
    }

    public static String g(String str, Map map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap map2 = ex2.e;
        if (map2 != null) {
            if (map != null) {
                map.putAll(map2);
            } else {
                map = map2;
            }
        }
        if (map == null || map.size() <= 0) {
            return str;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf >= 0) {
            HashMap map3 = new HashMap();
            String strSubstring = str.substring(iIndexOf);
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (str3 == null) {
                    str3 = "";
                }
                if (!strSubstring.matches(".*[\\?\\&]" + URLEncoder.encode(str2) + "=.*")) {
                    map3.put(str2, str3);
                }
            }
            map = map3;
        }
        if (map.size() == 0) {
            return str;
        }
        String strH = h(map);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (iIndexOf < 0) {
            stringBuffer.append("?");
        } else if (!str.endsWith("?") && !str.endsWith("&")) {
            stringBuffer.append("&");
        }
        if (strH != null) {
            stringBuffer.append(strH);
        }
        return stringBuffer.toString();
    }

    public static String h(Map map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                str2 = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(str));
            sb.append("=");
            sb.append(URLEncoder.encode(str2));
        }
        return sb.toString();
    }

    public static void i() {
    }

    public static String p(Map map) {
        try {
            List list = (List) map.get("sc");
            if (list == null || list.size() <= 0) {
                return "";
            }
            String str = (String) list.get(0);
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (!str.contains("#")) {
                return str;
            }
            String[] strArrSplit = str.split("#");
            return strArrSplit.length > 1 ? strArrSplit[0] : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean r(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b A[Catch: all -> 0x01a8, TryCatch #1 {all -> 0x01a8, blocks: (B:41:0x00c6, B:44:0x00de, B:46:0x00e1, B:48:0x00e5, B:50:0x00eb, B:54:0x00f4, B:57:0x0100, B:59:0x0103, B:61:0x0109, B:71:0x0135, B:73:0x013b, B:75:0x0145, B:77:0x0156, B:79:0x017e, B:81:0x019f, B:82:0x01a2, B:62:0x011f, B:64:0x0123, B:66:0x0126, B:68:0x012c, B:69:0x0131), top: B:132:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017e A[Catch: all -> 0x01a8, TryCatch #1 {all -> 0x01a8, blocks: (B:41:0x00c6, B:44:0x00de, B:46:0x00e1, B:48:0x00e5, B:50:0x00eb, B:54:0x00f4, B:57:0x0100, B:59:0x0103, B:61:0x0109, B:71:0x0135, B:73:0x013b, B:75:0x0145, B:77:0x0156, B:79:0x017e, B:81:0x019f, B:82:0x01a2, B:62:0x011f, B:64:0x0123, B:66:0x0126, B:68:0x012c, B:69:0x0131), top: B:132:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final hx2.b b(defpackage.lx2 r15, boolean r16) throws java.net.ProtocolException {
        /*
            Method dump skipped, instructions count: 634
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx2.b(lx2, boolean):hx2$b");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0188 A[Catch: all -> 0x0031, IOException -> 0x0037, SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, TRY_ENTER, TryCatch #18 {SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, IOException -> 0x0037, all -> 0x0031, blocks: (B:3:0x0007, B:5:0x0019, B:7:0x0023, B:9:0x0029, B:18:0x0049, B:51:0x00bb, B:111:0x0188, B:112:0x01d4), top: B:156:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6 A[PHI: r2
      0x00b6: PHI (r2v11 java.lang.String) = (r2v0 java.lang.String), (r2v19 java.lang.String), (r2v19 java.lang.String) binds: [B:4:0x0017, B:150:0x00b6, B:20:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bb A[Catch: all -> 0x0031, IOException -> 0x0037, SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #18 {SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, IOException -> 0x0037, all -> 0x0031, blocks: (B:3:0x0007, B:5:0x0019, B:7:0x0023, B:9:0x0029, B:18:0x0049, B:51:0x00bb, B:111:0x0188, B:112:0x01d4), top: B:156:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.mx2 c(hx2.b r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx2.c(hx2$b):mx2");
    }

    public final mx2 d(lx2 lx2Var) {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        s(lx2Var);
                                        String strG = g(this.k, lx2Var.s());
                                        this.k = strG;
                                        mx2 mx2VarO = gx2.o(strG, this.i);
                                        if (mx2VarO != null) {
                                            this.r.i();
                                            return mx2VarO;
                                        }
                                        b bVarB = b(lx2Var, false);
                                        httpURLConnection = bVarB.a;
                                        this.r.b = SystemClock.elapsedRealtime();
                                        httpURLConnection.connect();
                                        this.r.a();
                                        mx2 mx2VarC = c(bVarB);
                                        this.r.e(mx2VarC);
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Throwable th) {
                                            hw2.e(th, "ht", "mgr");
                                        }
                                        this.r.i();
                                        return mx2VarC;
                                    } catch (InterruptedIOException unused) {
                                        this.r.g(7101);
                                        this.r.b(7);
                                        throw new xu2("未知的错误");
                                    } catch (UnknownHostException unused2) {
                                        this.r.b(9);
                                        throw new xu2("未知主机 - UnKnowHostException");
                                    }
                                } catch (SocketException e2) {
                                    this.r.g(a(e2));
                                    this.r.b(6);
                                    throw new xu2("socket 连接异常 - SocketException");
                                } catch (xu2 e3) {
                                    if (!e3.k() && e3.i() != 10) {
                                        this.r.b(e3.h());
                                    }
                                    throw e3;
                                }
                            } catch (SSLException e4) {
                                e4.printStackTrace();
                                this.r.g(a(e4));
                                this.r.b(4);
                                throw new xu2("IO 操作异常 - IOException");
                            } catch (IOException unused3) {
                                this.r.b(7);
                                throw new xu2("IO 操作异常 - IOException");
                            }
                        } catch (MalformedURLException unused4) {
                            this.r.b(8);
                            throw new xu2("url异常 - MalformedURLException");
                        } catch (SocketTimeoutException e5) {
                            this.r.g(a(e5));
                            this.r.b(2);
                            throw new xu2("socket 连接超时 - SocketTimeoutException");
                        }
                    } catch (ConnectTimeoutException e6) {
                        e6.printStackTrace();
                        this.r.g(a(e6));
                        this.r.b(2);
                        throw new xu2("IO 操作异常 - IOException");
                    }
                } catch (ConnectException e7) {
                    this.r.g(a(e7));
                    this.r.b(6);
                    throw new xu2("http连接失败 - ConnectionException");
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                this.r.b(9);
                throw new xu2("未知的错误");
            }
        } catch (Throwable th3) {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    hw2.e(th4, "ht", "mgr");
                }
            }
            this.r.i();
            throw th3;
        }
    }

    public final void j(Map map, HttpURLConnection httpURLConnection) {
        c cVarT;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    httpURLConnection.addRequestProperty(str, (String) map.get(str));
                }
            } catch (Throwable th) {
                hw2.e(th, "ht", "adh");
                return;
            }
        }
        HashMap map2 = ex2.d;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                httpURLConnection.addRequestProperty(str2, (String) ex2.d.get(str2));
            }
        }
        String strF = "";
        if (!this.k.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.i) && zu2.N(this.i)) {
            this.m = true;
            zu2.h hVarR = zu2.R(this.i);
            httpURLConnection.addRequestProperty("lct", String.valueOf(hVarR.a));
            httpURLConnection.addRequestProperty("lct-info", hVarR.b);
            httpURLConnection.addRequestProperty("aks", zu2.G(zu2.e(this.i)));
            httpURLConnection.addRequestProperty("lct-args", f(zu2.z(this.i) != null ? zu2.z(this.i).e() : "", this.i));
        }
        httpURLConnection.addRequestProperty("csid", this.g);
        if (l(this.r.c.e)) {
            f fVar = this.r;
            if (!TextUtils.isEmpty(fVar.c.c)) {
                strF = cv2.f(ax2.a(fVar.c.c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str3 = fVar.c.c;
            }
            if (!TextUtils.isEmpty(strF)) {
                httpURLConnection.addRequestProperty("sip", strF);
            }
            if (zu2.z && (cVarT = zu2.T()) != null) {
                httpURLConnection.addRequestProperty("nls", cVarT.b());
                this.r.e = cVarT;
            }
            a aVarS = zu2.S();
            if (aVarS != null) {
                httpURLConnection.addRequestProperty("nlf", aVarS.b());
                this.r.d = aVarS;
            }
        }
    }

    public final boolean l(String str) {
        if (this.j) {
            return true;
        }
        return (!TextUtils.isEmpty(this.l) && (this.l.contains("rest") || this.l.contains("apilocate"))) || r(str);
    }

    public final boolean m(Map map, boolean z) {
        List list;
        try {
            List list2 = (List) map.get("sc");
            if (list2 == null || list2.size() <= 0) {
                return false;
            }
            String str = (String) list2.get(0);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (str.contains("#")) {
                String[] strArrSplit = str.split("#");
                if (strArrSplit.length <= 1 || !Constants.ModeFullCloud.equals(strArrSplit[1])) {
                    return false;
                }
            }
            if (!z) {
                return true;
            }
            if (!map.containsKey("lct") || (list = (List) map.get("lct")) == null || list.size() <= 0) {
                return false;
            }
            return zu2.u(this.i, zu2.a(list));
        } catch (Throwable unused) {
            return false;
        }
    }

    public final jx2 n() {
        try {
            SoftReference softReference = t;
            if (softReference == null || softReference.get() == null) {
                t = new SoftReference(new jx2(zu2.g, this.b));
            }
            jx2 jx2Var = s != null ? (jx2) t.get() : null;
            return jx2Var == null ? new jx2(zu2.g, this.b) : jx2Var;
        } catch (Throwable th) {
            mw2.o(th, "ht", "gsf");
            return null;
        }
    }

    public final mx2 o(lx2 lx2Var) {
        DataOutputStream dataOutputStream;
        Throwable th;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                s(lx2Var);
                mx2 mx2VarO = gx2.o(this.k, this.i);
                if (mx2VarO != null) {
                    this.r.i();
                    return mx2VarO;
                }
                b bVarB = b(lx2Var, true);
                HttpURLConnection httpURLConnection2 = bVarB.a;
                try {
                    this.r.b = SystemClock.elapsedRealtime();
                    httpURLConnection2.connect();
                    this.r.a();
                    byte[] bArrU = lx2Var.u();
                    if (bArrU == null || bArrU.length == 0) {
                        Map mapS = lx2Var.s();
                        HashMap map = ex2.e;
                        if (map != null) {
                            if (mapS != null) {
                                mapS.putAll(map);
                            } else {
                                mapS = map;
                            }
                        }
                        String strH = h(mapS);
                        if (!TextUtils.isEmpty(strH)) {
                            bArrU = mv2.o(strH);
                        }
                    }
                    if (bArrU != null && bArrU.length > 0) {
                        try {
                            this.r.b = SystemClock.elapsedRealtime();
                            outputStream = httpURLConnection2.getOutputStream();
                            try {
                                dataOutputStream = new DataOutputStream(outputStream);
                            } catch (Throwable th2) {
                                dataOutputStream = null;
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            dataOutputStream = null;
                            th = th3;
                            outputStream = null;
                        }
                        try {
                            dataOutputStream.write(bArrU);
                            dataOutputStream.close();
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            this.r.f();
                        } catch (Throwable th4) {
                            th = th4;
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            this.r.f();
                            throw th;
                        }
                    }
                    mx2 mx2VarC = c(bVarB);
                    this.r.e(mx2VarC);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable th5) {
                        hw2.e(th5, "ht", "mPt");
                    }
                    this.r.i();
                    return mx2VarC;
                } catch (InterruptedIOException unused) {
                    this.r.g(7101);
                    this.r.b(7);
                    throw new xu2("未知的错误");
                } catch (ConnectException e2) {
                    e = e2;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(6);
                    throw new xu2("http连接失败 - ConnectionException");
                } catch (MalformedURLException e3) {
                    e = e3;
                    e.printStackTrace();
                    this.r.b(8);
                    throw new xu2("url异常 - MalformedURLException");
                } catch (SocketException e4) {
                    e = e4;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(6);
                    throw new xu2("socket 连接异常 - SocketException");
                } catch (SocketTimeoutException e5) {
                    e = e5;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(2);
                    throw new xu2("socket 连接超时 - SocketTimeoutException");
                } catch (UnknownHostException e6) {
                    e = e6;
                    e.printStackTrace();
                    this.r.b(5);
                    throw new xu2("未知主机 - UnKnowHostException");
                } catch (SSLException e7) {
                    e = e7;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(4);
                    throw new xu2("IO 操作异常 - IOException");
                } catch (ConnectTimeoutException e8) {
                    e = e8;
                    e.printStackTrace();
                    this.r.g(a(e));
                    this.r.b(2);
                    throw new xu2("IO 操作异常 - IOException");
                } catch (IOException e9) {
                    e = e9;
                    e.printStackTrace();
                    this.r.b(7);
                    throw new xu2("IO 操作异常 - IOException");
                } catch (xu2 e10) {
                    e = e10;
                    if (!e.k() && e.i() != 10) {
                        this.r.b(e.i());
                    }
                    hw2.e(e, "ht", "mPt");
                    throw e;
                } catch (Throwable th6) {
                    th = th6;
                    hw2.e(th, "ht", "mPt");
                    this.r.b(9);
                    throw new xu2("未知的错误");
                }
            } catch (ConnectException e11) {
                e = e11;
            } catch (MalformedURLException e12) {
                e = e12;
            } catch (SocketException e13) {
                e = e13;
            } catch (SocketTimeoutException e14) {
                e = e14;
            } catch (SSLException e15) {
                e = e15;
            } catch (ConnectTimeoutException e16) {
                e = e16;
            } catch (InterruptedIOException unused2) {
            } catch (UnknownHostException e17) {
                e = e17;
            } catch (IOException e18) {
                e = e18;
            } catch (xu2 e19) {
                e = e19;
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            if (0 != 0) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th9) {
                    hw2.e(th9, "ht", "mPt");
                }
            }
            this.r.i();
            throw th8;
        }
    }

    public final void s(lx2 lx2Var) {
        this.h = new d((byte) 0);
        this.n = lx2Var.a();
        this.c = lx2Var.z();
        lx2Var.E();
        this.j = lx2Var.B();
        this.i = lx2Var.b();
        this.a = dv2.a().i(lx2Var.D());
        String strX = lx2Var.F().b() ? lx2Var.x() : lx2Var.w();
        this.k = strX;
        this.k = gx2.a(strX, this.i);
        this.l = lx2Var.v();
        if ("loc".equals(this.i)) {
            String strW = lx2Var.w();
            String strX2 = lx2Var.x();
            if (!TextUtils.isEmpty(strW)) {
                try {
                    this.p = new URL(strW).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(strX2)) {
                return;
            }
            try {
                if (TextUtils.isEmpty(this.l)) {
                    this.o = new URL(strX2).getHost();
                } else {
                    this.o = this.l;
                }
            } catch (Exception unused2) {
            }
        }
    }

    public static class d {
        public Vector a;
        public volatile e b;

        public d() {
            this.a = new Vector();
            this.b = new e((byte) 0);
        }

        public final e a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.b;
            }
            byte b = 0;
            for (int i = 0; i < this.a.size(); i++) {
                e eVar = (e) this.a.get(i);
                if (eVar != null && eVar.a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e(b);
            eVar2.c(str);
            this.a.add(eVar2);
            return eVar2;
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }
}
