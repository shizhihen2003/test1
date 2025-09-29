package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.alibaba.idst.nui.Constants;
import com.facebook.imageutils.JfifUtil;
import defpackage.uy2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;

/* loaded from: classes.dex */
public final class p03 implements i03 {
    public static long k;
    public Context a;
    public Handler c;
    public sz2 f;
    public LocationManager g;
    public b h;
    public nx2 i;
    public ArrayList b = new ArrayList();
    public q13 d = null;
    public m13 e = null;
    public volatile boolean j = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            q13 q13Var;
            try {
                p03 p03Var = p03.this;
                if (p03Var.f == null || (q13Var = p03Var.d) == null) {
                    return;
                }
                sz2.k(q13Var.c());
            } catch (Throwable th) {
                d23.h(th, "cl", "upwr");
            }
        }
    }

    public static class b implements LocationListener {
        public p03 a;

        public b(p03 p03Var) {
            this.a = p03Var;
        }

        public final void a() {
            this.a = null;
        }

        public final void b(p03 p03Var) {
            this.a = p03Var;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                p03 p03Var = this.a;
                if (p03Var != null) {
                    p03Var.f(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    public class c extends my2 {
        public int b;
        public Location c;

        public c(int i) {
            this.b = i;
        }

        @Override // defpackage.my2
        public final void a() {
            int i = this.b;
            if (i == 1) {
                b();
            } else if (i == 2) {
                c();
            } else if (i == 3) {
                p03.this.v();
            }
        }

        public final void b() {
            try {
                f23.a();
                if (this.c != null && p03.this.j) {
                    if (l23.e0(p03.this.a)) {
                        f23.a();
                        return;
                    }
                    Bundle extras = this.c.getExtras();
                    int i = extras != null ? extras.getInt("satellites") : 0;
                    if (l23.o(this.c, i)) {
                        return;
                    }
                    q13 q13Var = p03.this.d;
                    if (q13Var != null && !q13Var.o) {
                        q13Var.q();
                    }
                    ArrayList arrayListC = p03.this.d.c();
                    List listC = p03.this.e.c();
                    uy2.a aVar = new uy2.a();
                    b03 b03Var = new b03();
                    b03Var.i = this.c.getAccuracy();
                    b03Var.f = this.c.getAltitude();
                    b03Var.d = this.c.getLatitude();
                    b03Var.h = this.c.getBearing();
                    b03Var.e = this.c.getLongitude();
                    b03Var.j = this.c.isFromMockProvider();
                    b03Var.a = this.c.getProvider();
                    b03Var.g = this.c.getSpeed();
                    b03Var.l = (byte) i;
                    b03Var.b = System.currentTimeMillis();
                    b03Var.c = this.c.getTime();
                    b03Var.k = this.c.getTime();
                    aVar.a = b03Var;
                    aVar.b = arrayListC;
                    WifiInfo wifiInfoL = p03.this.d.l();
                    if (wifiInfoL != null) {
                        aVar.c = c03.a(wifiInfoL.getBSSID());
                    }
                    aVar.d = q13.E;
                    aVar.f = this.c.getTime();
                    aVar.g = (byte) bv2.J(p03.this.a);
                    aVar.h = bv2.T(p03.this.a);
                    aVar.e = p03.this.d.v();
                    aVar.j = l23.m(p03.this.a);
                    aVar.i = listC;
                    wy2 wy2VarA = sz2.a(aVar);
                    if (wy2VarA == null) {
                        return;
                    }
                    synchronized (p03.this.b) {
                        try {
                            p03.this.b.add(wy2VarA);
                            if (p03.this.b.size() >= 5) {
                                p03.this.t();
                            }
                        } finally {
                        }
                    }
                    p03.this.s();
                }
            } catch (Throwable th) {
                d23.h(th, "cl", "coll");
            }
        }

        public final void c() {
            f23.a();
            if (l23.e0(p03.this.a)) {
                f23.a();
                return;
            }
            bx2 bx2VarB = null;
            try {
                long unused = p03.k = System.currentTimeMillis();
                if (p03.this.i.f.e()) {
                    bx2VarB = bx2.b(new File(p03.this.i.a), p03.this.i.b);
                    ArrayList arrayList = new ArrayList();
                    byte[] bArrU = p03.u();
                    if (bArrU == null) {
                        try {
                            bx2VarB.close();
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    List listL = p03.l(bx2VarB, p03.this.i, arrayList, bArrU);
                    if (listL != null && listL.size() != 0) {
                        p03.this.i.f.b(true);
                        if (sz2.f(mv2.t(sz2.h(r13.d(bArrU), cv2.h(bArrU, sz2.g(), mv2.v()), listL)))) {
                            p03.n(bx2VarB, arrayList);
                        }
                    }
                    try {
                        bx2VarB.close();
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                if (bx2VarB != null) {
                    try {
                        bx2VarB.close();
                    } catch (Throwable unused4) {
                    }
                }
            } catch (Throwable th) {
                try {
                    mw2.o(th, "leg", "uts");
                    if (bx2VarB != null) {
                        try {
                            bx2VarB.close();
                        } catch (Throwable unused5) {
                        }
                    }
                } catch (Throwable th2) {
                    if (bx2VarB != null) {
                        try {
                            bx2VarB.close();
                        } catch (Throwable unused6) {
                        }
                    }
                    throw th2;
                }
            }
        }

        public c(p03 p03Var, Location location) {
            this(1);
            this.c = location;
        }
    }

    public p03(Context context) {
        this.a = null;
        this.a = context;
        nx2 nx2Var = new nx2();
        this.i = nx2Var;
        tx2.e(this.a, nx2Var, kw2.g, 100, 1024000, Constants.ModeFullMix);
        nx2 nx2Var2 = this.i;
        int i = b23.K;
        boolean z = b23.I;
        int i2 = b23.J;
        nx2Var2.f = new fy2(context, i, "kKey", new dy2(context, z, i2, i2 * 10, "carrierLocKey"));
        this.i.e = new uw2();
    }

    public static int b(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    public static byte[] j(int i) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            if (keyGenerator == null) {
                return null;
            }
            keyGenerator.init(i);
            return keyGenerator.generateKey().getEncoded();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:14|(3:89|15|16)|(2:79|17)|(1:(0))(3:103|22|(1:(2:101|25))(3:27|28|(10:33|(7:93|36|37|85|38|39|34)|114|42|99|43|44|91|45|(6:95|50|105|51|113|63)(0))(0)))|107|20) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cb, code lost:
    
        r7.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00d5 A[EXC_TOP_SPLITTER, PHI: r5 r9 r16
      0x00d5: PHI (r5v3 int) = (r5v4 int), (r5v5 int), (r5v5 int) binds: [B:60:0x00f7, B:75:0x00d5, B:50:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r9v1 bx2$e) = (r9v2 bx2$e), (r9v3 bx2$e), (r9v3 bx2$e) binds: [B:60:0x00f7, B:75:0x00d5, B:50:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r16v3 java.lang.String[]) = (r16v4 java.lang.String[]), (r16v6 java.lang.String[]), (r16v6 java.lang.String[]) binds: [B:60:0x00f7, B:75:0x00d5, B:50:0x00d2] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List l(defpackage.bx2 r17, defpackage.nx2 r18, java.util.List r19, byte[] r20) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p03.l(bx2, nx2, java.util.List, byte[]):java.util.List");
    }

    public static void n(bx2 bx2Var, List list) {
        if (bx2Var != null) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    bx2Var.s((String) it.next());
                }
                bx2Var.close();
            } catch (Throwable th) {
                mw2.o(th, "aps", "dlo");
            }
        }
    }

    public static byte[] o(int i) {
        return new byte[]{(byte) ((i >> 24) & JfifUtil.MARKER_FIRST_BYTE), (byte) ((i >> 16) & JfifUtil.MARKER_FIRST_BYTE), (byte) ((i >> 8) & JfifUtil.MARKER_FIRST_BYTE), (byte) (i & JfifUtil.MARKER_FIRST_BYTE)};
    }

    public static byte[] r(int i) {
        return new byte[]{(byte) ((i & 65280) >> 8), (byte) (i & JfifUtil.MARKER_FIRST_BYTE)};
    }

    public static /* synthetic */ byte[] u() {
        return j(128);
    }

    @Override // defpackage.i03
    public final h03 a(g03 g03Var) {
        try {
            w13 w13Var = new w13();
            w13Var.K(g03Var.b);
            w13Var.J(g03Var.a);
            w13Var.L(g03Var.d);
            ex2.b();
            mx2 mx2VarH = ex2.h(w13Var);
            h03 h03Var = new h03();
            h03Var.c = mx2VarH.a;
            h03Var.b = mx2VarH.b;
            h03Var.a = 200;
            return h03Var;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void e() {
        LocationManager locationManager;
        if (l23.e0(this.a)) {
            f23.a();
            return;
        }
        try {
            b bVar = this.h;
            if (bVar != null && (locationManager = this.g) != null) {
                locationManager.removeUpdates(bVar);
            }
            b bVar2 = this.h;
            if (bVar2 != null) {
                bVar2.a();
            }
            if (this.j) {
                v();
                this.d.d(null);
                this.e.l(null);
                this.e = null;
                this.d = null;
                this.c = null;
                this.j = false;
            }
        } catch (Throwable th) {
            d23.h(th, "clm", "stc");
        }
    }

    public final void f(Location location) {
        try {
            Handler handler = this.c;
            if (handler != null) {
                handler.post(new c(this, location));
            }
        } catch (Throwable th) {
            mw2.o(th, "cl", "olcc");
        }
    }

    public final void h(m13 m13Var, q13 q13Var, Handler handler) {
        LocationManager locationManager;
        f23.a();
        if (this.j || m13Var == null || q13Var == null || handler == null) {
            return;
        }
        if (l23.e0(this.a)) {
            f23.a();
            return;
        }
        this.j = true;
        this.e = m13Var;
        this.d = q13Var;
        q13Var.d(this);
        this.e.l(this);
        this.c = handler;
        try {
            if (this.g == null) {
                this.g = (LocationManager) this.a.getSystemService("location");
            }
            if (this.h == null) {
                this.h = new b(this);
            }
            this.h.b(this);
            b bVar = this.h;
            if (bVar != null && (locationManager = this.g) != null) {
                locationManager.requestLocationUpdates("passive", 1000L, -1.0f, bVar);
            }
            if (this.f == null) {
                sz2 sz2Var = new sz2("6.4.0", yu2.j(this.a), "S128DF1572465B890OE3F7A13167KLEI", yu2.f(this.a), this);
                this.f = sz2Var;
                sz2Var.d(bv2.O()).i(bv2.E(this.a)).l(bv2.o(this.a)).m(bv2.C(this.a)).n(bv2.S()).o(bv2.D()).p(Build.MODEL).q(Build.MANUFACTURER).r(Build.BRAND).b(Build.VERSION.SDK_INT).s(Build.VERSION.RELEASE).c(c03.a(bv2.H())).t(bv2.H());
                sz2.j();
            }
        } catch (Throwable th) {
            d23.h(th, "col", "init");
        }
    }

    public final void m() {
        try {
            f23.a();
            Handler handler = this.c;
            if (handler != null) {
                handler.post(new a());
            }
        } catch (Throwable th) {
            d23.h(th, "cl", "upw");
        }
    }

    public final void p() {
        m13 m13Var;
        try {
            f23.a();
            if (this.f == null || (m13Var = this.e) == null) {
                return;
            }
            sz2.e(m13Var.c());
        } catch (Throwable th) {
            d23.h(th, "cl", "upc");
        }
    }

    public final void s() {
        try {
            if (l23.e0(this.a)) {
                f23.a();
            } else {
                if (System.currentTimeMillis() - k < 60000) {
                    return;
                }
                ly2.f().d(new c(2));
            }
        } catch (Throwable unused) {
        }
    }

    public final void t() {
        try {
            ly2.f().d(new c(3));
        } catch (Throwable unused) {
        }
    }

    public final void v() {
        try {
            f23.a();
            if (l23.e0(this.a)) {
                f23.a();
                return;
            }
            ArrayList arrayList = this.b;
            if (arrayList != null && arrayList.size() != 0) {
                ArrayList arrayList2 = new ArrayList();
                synchronized (this.b) {
                    arrayList2.addAll(this.b);
                    this.b.clear();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArrJ = j(256);
                if (bArrJ == null) {
                    return;
                }
                byteArrayOutputStream.write(r(bArrJ.length));
                byteArrayOutputStream.write(bArrJ);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    wy2 wy2Var = (wy2) it.next();
                    byte[] bArrB = wy2Var.b();
                    if (bArrB.length >= 10 && bArrB.length <= 65535) {
                        byte[] bArrH = cv2.h(bArrJ, bArrB, mv2.v());
                        byteArrayOutputStream.write(r(bArrH.length));
                        byteArrayOutputStream.write(bArrH);
                        byteArrayOutputStream.write(o(wy2Var.a()));
                    }
                }
                ox2.c(Long.toString(System.currentTimeMillis()), byteArrayOutputStream.toByteArray(), this.i);
            }
        } catch (Throwable th) {
            d23.h(th, "clm", "wtD");
        }
    }
}
