package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import cn.leancloud.command.SessionControlPacket;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class d33 {
    public Context a;
    public TelephonyManager g;
    public a33 h;
    public Object i;
    public CellLocation k;
    public int b = 0;
    public ArrayList c = new ArrayList();
    public String d = null;
    public ArrayList e = new ArrayList();
    public int f = -113;
    public long j = 0;
    public int l = 0;
    public long m = 0;
    public boolean n = false;
    public PhoneStateListener o = null;
    public String p = null;
    public boolean q = false;
    public StringBuilder r = null;
    public HandlerThread s = null;
    public boolean t = false;
    public Object u = new Object();

    public class a extends PhoneStateListener {
        public a() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellLocationChanged(CellLocation cellLocation) {
            try {
                if (d33.this.t(cellLocation)) {
                    d33 d33Var = d33.this;
                    d33Var.k = cellLocation;
                    d33Var.n = true;
                    d33Var.m = o33.o();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            try {
                int state = serviceState.getState();
                if (state == 0) {
                    d33.this.H();
                } else {
                    if (state != 1) {
                        return;
                    }
                    d33.this.J();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthChanged(int i) {
            try {
                int i2 = d33.this.b;
                d33.this.v((i2 == 1 || i2 == 2) ? o33.d(i) : -113);
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (signalStrength == null) {
                return;
            }
            try {
                int i = d33.this.b;
                d33.this.v(i != 1 ? i != 2 ? -113 : signalStrength.getCdmaDbm() : o33.d(signalStrength.getGsmSignalStrength()));
            } catch (Throwable unused) {
            }
        }
    }

    public class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                super.onLooperPrepared();
                synchronized (d33.this.u) {
                    try {
                        if (!d33.this.t) {
                            d33.this.M();
                        }
                    } finally {
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                d33.this.g.listen(d33.this.o, 0);
                d33.this.o = null;
                quit();
            }
        }
    }

    public d33(Context context) {
        this.g = null;
        this.h = null;
        this.a = context;
        this.g = (TelephonyManager) o33.g(context, "phone");
        L();
        this.h = new a33();
    }

    public static boolean D(int i) {
        return (i == -1 || i == 0 || i > 65535) ? false : true;
    }

    public static boolean F(int i) {
        return (i == -1 || i == 0 || i == 65535 || i >= 268435455) ? false : true;
    }

    public static b33 f(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        b33 b33Var = new b33(i, z);
        b33Var.a = i2;
        b33Var.b = i3;
        b33Var.c = i4;
        b33Var.d = i5;
        b33Var.j = i6;
        return b33Var;
    }

    public static b33 h(CellInfoGsm cellInfoGsm, boolean z) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        return f(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
    }

    public static b33 i(CellInfoLte cellInfoLte, boolean z) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        b33 b33VarF = f(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        b33VarF.o = cellIdentity.getPci();
        return b33VarF;
    }

    public static b33 j(CellInfoWcdma cellInfoWcdma, boolean z) {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        b33 b33VarF = f(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        b33VarF.o = cellIdentity.getPsc();
        return b33VarF;
    }

    public static b33 k(NeighboringCellInfo neighboringCellInfo, String[] strArr) {
        try {
            b33 b33Var = new b33(1, false);
            b33Var.a = Integer.parseInt(strArr[0]);
            b33Var.b = Integer.parseInt(strArr[1]);
            b33Var.c = m33.f(neighboringCellInfo, "getLac", new Object[0]);
            b33Var.d = neighboringCellInfo.getCid();
            b33Var.j = o33.d(neighboringCellInfo.getRssi());
            return b33Var;
        } catch (Throwable th) {
            k33.b(th, "CgiManager", "getGsm");
            return null;
        }
    }

    public static boolean n(int i) {
        return i > 0 && i <= 15;
    }

    public static boolean o(int i, int i2) {
        return (i == -1 || i == 0 || i > 65535 || i2 == -1 || i2 == 0 || i2 == 65535 || i2 >= 268435455) ? false : true;
    }

    public static boolean p(CellIdentityCdma cellIdentityCdma) {
        return cellIdentityCdma != null && cellIdentityCdma.getSystemId() > 0 && cellIdentityCdma.getNetworkId() >= 0 && cellIdentityCdma.getBasestationId() >= 0;
    }

    public static boolean q(CellIdentityGsm cellIdentityGsm) {
        return cellIdentityGsm != null && D(cellIdentityGsm.getLac()) && F(cellIdentityGsm.getCid());
    }

    public static boolean r(CellIdentityLte cellIdentityLte) {
        return cellIdentityLte != null && D(cellIdentityLte.getTac()) && F(cellIdentityLte.getCi());
    }

    public static boolean s(CellIdentityWcdma cellIdentityWcdma) {
        return cellIdentityWcdma != null && D(cellIdentityWcdma.getLac()) && F(cellIdentityWcdma.getCid());
    }

    public final int A(CellLocation cellLocation) {
        if (this.q || cellLocation == null) {
            return 0;
        }
        if (cellLocation instanceof GsmCellLocation) {
            return 1;
        }
        try {
            Class.forName("android.telephony.cdma.CdmaCellLocation");
            return 2;
        } catch (Throwable th) {
            k33.b(th, "Utils", "getCellLocT");
            return 0;
        }
    }

    public final b33 B(CellLocation cellLocation, String[] strArr) {
        GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
        b33 b33Var = new b33(1, true);
        b33Var.a = o33.y(strArr[0]);
        b33Var.b = o33.y(strArr[1]);
        b33Var.c = gsmCellLocation.getLac();
        b33Var.d = gsmCellLocation.getCid();
        b33Var.j = this.f;
        return b33Var;
    }

    public final int E() {
        return this.b & 3;
    }

    public final TelephonyManager G() {
        return this.g;
    }

    public final void H() {
        try {
            this.q = o33.h(this.a);
            if (O() || this.c.isEmpty()) {
                R();
                this.j = o33.o();
            }
            if (this.q) {
                P();
            } else {
                Q();
            }
        } catch (SecurityException e) {
            this.p = e.getMessage();
        } catch (Throwable th) {
            k33.b(th, "CgiManager", SessionControlPacket.SessionControlOp.RENEW_RTMTOKEN);
        }
    }

    public final void I() {
        PhoneStateListener phoneStateListener;
        this.h.c();
        this.m = 0L;
        synchronized (this.u) {
            this.t = true;
        }
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null && (phoneStateListener = this.o) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
            } catch (Throwable th) {
                k33.b(th, "CgiManager", "destroy");
            }
        }
        this.o = null;
        HandlerThread handlerThread = this.s;
        if (handlerThread != null) {
            handlerThread.quit();
            this.s = null;
        }
        this.f = -113;
        this.g = null;
        this.i = null;
    }

    public final void J() {
        this.p = null;
        this.k = null;
        this.b = 0;
        this.c.clear();
        this.e.clear();
    }

    public final String K() {
        return this.d;
    }

    public final void L() {
        Object objG;
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager == null) {
            return;
        }
        try {
            this.b = A(telephonyManager.getCellLocation());
        } catch (SecurityException e) {
            this.p = e.getMessage();
        } catch (Throwable th) {
            this.p = null;
            k33.b(th, "CgiManager", "CgiManager");
            this.b = 0;
        }
        try {
            int iW = W();
            this.l = iW;
            if (iW != 1) {
                objG = o33.g(iW != 2 ? this.a : this.a, "phone2");
            } else {
                objG = o33.g(this.a, "phone_msim");
            }
            this.i = objG;
        } catch (Throwable unused) {
        }
        if (this.s == null) {
            b bVar = new b("listenerPhoneStateThread");
            this.s = bVar;
            bVar.start();
        }
    }

    public final void M() {
        int iG;
        this.o = new a();
        try {
            iG = m33.g("android.telephony.PhoneStateListener", o33.v() < 7 ? "LISTEN_SIGNAL_STRENGTH" : "LISTEN_SIGNAL_STRENGTHS");
        } catch (Throwable unused) {
            iG = 0;
        }
        if (iG == 0) {
            try {
                this.g.listen(this.o, 16);
            } catch (Throwable unused2) {
            }
        } else {
            try {
                this.g.listen(this.o, iG | 16);
            } catch (Throwable unused3) {
            }
        }
    }

    public final CellLocation N() {
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                this.p = null;
                if (x(cellLocation)) {
                    this.k = cellLocation;
                    return cellLocation;
                }
            } catch (SecurityException e) {
                this.p = e.getMessage();
            } catch (Throwable th) {
                this.p = null;
                k33.b(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    public final boolean O() {
        return !this.q && o33.o() - this.j >= RetrofitCreator.Config.DEFAULT_TIMEOUT;
    }

    public final void P() {
        J();
    }

    public final void Q() {
        int iE = E();
        if (iE == 1) {
            if (this.c.isEmpty()) {
                this.b = 0;
            }
        } else if (iE == 2 && this.c.isEmpty()) {
            this.b = 0;
        }
    }

    public final void R() {
        if (!this.q && this.g != null) {
            CellLocation cellLocationS = S();
            if (!x(cellLocationS)) {
                cellLocationS = T();
            }
            if (x(cellLocationS)) {
                this.k = cellLocationS;
                this.m = o33.o();
            } else if (o33.o() - this.m > 60000) {
                this.k = null;
                this.c.clear();
                this.e.clear();
            }
        }
        this.n = true;
        if (x(this.k)) {
            String[] strArrM = o33.m(this.g);
            int iA = A(this.k);
            if (iA == 1) {
                l(this.k, strArrM);
            } else if (iA == 2) {
                w(this.k, strArrM);
            }
        }
        try {
            if (o33.v() >= 18) {
                V();
            }
        } catch (Throwable unused) {
        }
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.d = networkOperator;
            if (TextUtils.isEmpty(networkOperator)) {
                return;
            }
            this.b |= 8;
        }
    }

    public final CellLocation S() {
        TelephonyManager telephonyManager = this.g;
        CellLocation cellLocationC = null;
        if (telephonyManager == null) {
            return null;
        }
        CellLocation cellLocationN = N();
        if (x(cellLocationN)) {
            return cellLocationN;
        }
        if (o33.v() >= 18) {
            try {
                cellLocationC = c(telephonyManager.getAllCellInfo());
            } catch (SecurityException e) {
                this.p = e.getMessage();
            }
        }
        if (cellLocationC != null) {
            return cellLocationC;
        }
        CellLocation cellLocationB = b(telephonyManager, "getCellLocationExt", 1);
        return cellLocationB != null ? cellLocationB : b(telephonyManager, "getCellLocationGemini", 1);
    }

    public final CellLocation T() {
        Object obj = this.i;
        CellLocation cellLocationB = null;
        if (obj == null) {
            return null;
        }
        try {
            Class clsU = U();
            if (clsU.isInstance(obj)) {
                Object objCast = clsU.cast(obj);
                CellLocation cellLocationB2 = b(objCast, "getCellLocation", new Object[0]);
                if (cellLocationB2 != null) {
                    return cellLocationB2;
                }
                CellLocation cellLocationB3 = b(objCast, "getCellLocation", 1);
                if (cellLocationB3 != null) {
                    return cellLocationB3;
                }
                CellLocation cellLocationB4 = b(objCast, "getCellLocationGemini", 1);
                if (cellLocationB4 != null) {
                    return cellLocationB4;
                }
                cellLocationB = b(objCast, "getAllCellInfo", 1);
                if (cellLocationB != null) {
                    return cellLocationB;
                }
            }
        } catch (Throwable th) {
            k33.b(th, "CgiManager", "getSim2Cgi");
        }
        return cellLocationB;
    }

    public final Class U() {
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        int i = this.l;
        try {
            return systemClassLoader.loadClass(i != 0 ? i != 1 ? i != 2 ? null : "android.telephony.TelephonyManager2" : "android.telephony.MSimTelephonyManager" : "android.telephony.TelephonyManager");
        } catch (Throwable th) {
            k33.b(th, "CgiManager", "getSim2TmClass");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V() {
        /*
            r11 = this;
            android.telephony.TelephonyManager r0 = r11.g
            if (r0 != 0) goto L5
            return
        L5:
            java.util.ArrayList r1 = r11.e
            a33 r2 = r11.h
            r3 = 0
            java.util.List r0 = r0.getAllCellInfo()     // Catch: java.lang.SecurityException -> L13
            r11.p = r3     // Catch: java.lang.SecurityException -> L11
            goto L1d
        L11:
            r3 = move-exception
            goto L17
        L13:
            r0 = move-exception
            r10 = r3
            r3 = r0
            r0 = r10
        L17:
            java.lang.String r3 = r3.getMessage()
            r11.p = r3
        L1d:
            if (r0 == 0) goto Lc0
            int r3 = r0.size()
            if (r3 == 0) goto Lc0
            if (r1 == 0) goto L2a
            r1.clear()
        L2a:
            r4 = 0
        L2b:
            if (r4 >= r3) goto Lc0
            java.lang.Object r5 = r0.get(r4)
            android.telephony.CellInfo r5 = (android.telephony.CellInfo) r5
            if (r5 == 0) goto Lbc
            boolean r6 = r5.isRegistered()     // Catch: java.lang.Throwable -> Lbc
            boolean r7 = r5 instanceof android.telephony.CellInfoCdma     // Catch: java.lang.Throwable -> Lbc
            r8 = 65535(0xffff, double:3.23786E-319)
            if (r7 == 0) goto L62
            android.telephony.CellInfoCdma r5 = (android.telephony.CellInfoCdma) r5     // Catch: java.lang.Throwable -> Lbc
            android.telephony.CellIdentityCdma r7 = r5.getCellIdentity()     // Catch: java.lang.Throwable -> Lbc
            boolean r7 = p(r7)     // Catch: java.lang.Throwable -> Lbc
            if (r7 != 0) goto L4e
            goto Lbc
        L4e:
            b33 r5 = r11.g(r5, r6)     // Catch: java.lang.Throwable -> Lbc
            long r6 = r2.b(r5)     // Catch: java.lang.Throwable -> Lbc
            long r6 = java.lang.Math.min(r8, r6)     // Catch: java.lang.Throwable -> Lbc
        L5a:
            int r6 = (int) r6     // Catch: java.lang.Throwable -> Lbc
            short r6 = (short) r6     // Catch: java.lang.Throwable -> Lbc
            r5.l = r6     // Catch: java.lang.Throwable -> Lbc
            r1.add(r5)     // Catch: java.lang.Throwable -> Lbc
            goto Lbc
        L62:
            boolean r7 = r5 instanceof android.telephony.CellInfoGsm     // Catch: java.lang.Throwable -> Lbc
            if (r7 == 0) goto L80
            android.telephony.CellInfoGsm r5 = (android.telephony.CellInfoGsm) r5     // Catch: java.lang.Throwable -> Lbc
            android.telephony.CellIdentityGsm r7 = r5.getCellIdentity()     // Catch: java.lang.Throwable -> Lbc
            boolean r7 = q(r7)     // Catch: java.lang.Throwable -> Lbc
            if (r7 != 0) goto L73
            goto Lbc
        L73:
            b33 r5 = h(r5, r6)     // Catch: java.lang.Throwable -> Lbc
            long r6 = r2.b(r5)     // Catch: java.lang.Throwable -> Lbc
            long r6 = java.lang.Math.min(r8, r6)     // Catch: java.lang.Throwable -> Lbc
            goto L5a
        L80:
            boolean r7 = r5 instanceof android.telephony.CellInfoWcdma     // Catch: java.lang.Throwable -> Lbc
            if (r7 == 0) goto L9e
            android.telephony.CellInfoWcdma r5 = (android.telephony.CellInfoWcdma) r5     // Catch: java.lang.Throwable -> Lbc
            android.telephony.CellIdentityWcdma r7 = r5.getCellIdentity()     // Catch: java.lang.Throwable -> Lbc
            boolean r7 = s(r7)     // Catch: java.lang.Throwable -> Lbc
            if (r7 != 0) goto L91
            goto Lbc
        L91:
            b33 r5 = j(r5, r6)     // Catch: java.lang.Throwable -> Lbc
            long r6 = r2.b(r5)     // Catch: java.lang.Throwable -> Lbc
            long r6 = java.lang.Math.min(r8, r6)     // Catch: java.lang.Throwable -> Lbc
            goto L5a
        L9e:
            boolean r7 = r5 instanceof android.telephony.CellInfoLte     // Catch: java.lang.Throwable -> Lbc
            if (r7 == 0) goto Lbc
            android.telephony.CellInfoLte r5 = (android.telephony.CellInfoLte) r5     // Catch: java.lang.Throwable -> Lbc
            android.telephony.CellIdentityLte r7 = r5.getCellIdentity()     // Catch: java.lang.Throwable -> Lbc
            boolean r7 = r(r7)     // Catch: java.lang.Throwable -> Lbc
            if (r7 != 0) goto Laf
            goto Lbc
        Laf:
            b33 r5 = i(r5, r6)     // Catch: java.lang.Throwable -> Lbc
            long r6 = r2.b(r5)     // Catch: java.lang.Throwable -> Lbc
            long r6 = java.lang.Math.min(r8, r6)     // Catch: java.lang.Throwable -> Lbc
            goto L5a
        Lbc:
            int r4 = r4 + 1
            goto L2b
        Lc0:
            if (r1 == 0) goto Ld1
            int r0 = r1.size()
            if (r0 <= 0) goto Ld1
            int r0 = r11.b
            r0 = r0 | 4
            r11.b = r0
            r2.d(r1)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d33.V():void");
    }

    public final int W() {
        try {
            Class.forName("android.telephony.MSimTelephonyManager");
            this.l = 1;
        } catch (Throwable unused) {
        }
        if (this.l == 0) {
            try {
                Class.forName("android.telephony.TelephonyManager2");
                this.l = 2;
            } catch (Throwable unused2) {
            }
        }
        return this.l;
    }

    public final CellLocation b(Object obj, String str, Object... objArr) {
        CellLocation cellLocation;
        if (obj == null) {
            return null;
        }
        try {
            Object objC = m33.c(obj, str, objArr);
            cellLocation = objC != null ? (CellLocation) objC : null;
        } catch (Throwable unused) {
        }
        if (x(cellLocation)) {
            return cellLocation;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [b33] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.telephony.cdma.CdmaCellLocation] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.telephony.CellLocation c(java.util.List r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto Laf
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto Lb
            goto Laf
        Lb:
            r1 = 0
        Lc:
            int r2 = r11.size()
            if (r1 >= r2) goto L79
            java.lang.Object r2 = r11.get(r1)
            android.telephony.CellInfo r2 = (android.telephony.CellInfo) r2
            if (r2 == 0) goto L76
            boolean r3 = r2.isRegistered()     // Catch: java.lang.Throwable -> L76
            boolean r4 = r2 instanceof android.telephony.CellInfoCdma     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L34
            android.telephony.CellInfoCdma r2 = (android.telephony.CellInfoCdma) r2     // Catch: java.lang.Throwable -> L76
            android.telephony.CellIdentityCdma r4 = r2.getCellIdentity()     // Catch: java.lang.Throwable -> L76
            boolean r4 = p(r4)     // Catch: java.lang.Throwable -> L76
            if (r4 != 0) goto L2f
            goto L76
        L2f:
            b33 r11 = r10.g(r2, r3)     // Catch: java.lang.Throwable -> L76
            goto L7a
        L34:
            boolean r4 = r2 instanceof android.telephony.CellInfoGsm     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L4a
            android.telephony.CellInfoGsm r2 = (android.telephony.CellInfoGsm) r2     // Catch: java.lang.Throwable -> L76
            android.telephony.CellIdentityGsm r4 = r2.getCellIdentity()     // Catch: java.lang.Throwable -> L76
            boolean r4 = q(r4)     // Catch: java.lang.Throwable -> L76
            if (r4 != 0) goto L45
            goto L76
        L45:
            b33 r11 = h(r2, r3)     // Catch: java.lang.Throwable -> L76
            goto L7a
        L4a:
            boolean r4 = r2 instanceof android.telephony.CellInfoWcdma     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L60
            android.telephony.CellInfoWcdma r2 = (android.telephony.CellInfoWcdma) r2     // Catch: java.lang.Throwable -> L76
            android.telephony.CellIdentityWcdma r4 = r2.getCellIdentity()     // Catch: java.lang.Throwable -> L76
            boolean r4 = s(r4)     // Catch: java.lang.Throwable -> L76
            if (r4 != 0) goto L5b
            goto L76
        L5b:
            b33 r11 = j(r2, r3)     // Catch: java.lang.Throwable -> L76
            goto L7a
        L60:
            boolean r4 = r2 instanceof android.telephony.CellInfoLte     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L79
            android.telephony.CellInfoLte r2 = (android.telephony.CellInfoLte) r2     // Catch: java.lang.Throwable -> L76
            android.telephony.CellIdentityLte r4 = r2.getCellIdentity()     // Catch: java.lang.Throwable -> L76
            boolean r4 = r(r4)     // Catch: java.lang.Throwable -> L76
            if (r4 != 0) goto L71
            goto L76
        L71:
            b33 r11 = i(r2, r3)     // Catch: java.lang.Throwable -> L76
            goto L7a
        L76:
            int r1 = r1 + 1
            goto Lc
        L79:
            r11 = r0
        L7a:
            if (r11 == 0) goto Lab
            int r1 = r11.k     // Catch: java.lang.Throwable -> La9
            r2 = 2
            if (r1 != r2) goto L98
            android.telephony.cdma.CdmaCellLocation r1 = new android.telephony.cdma.CdmaCellLocation     // Catch: java.lang.Throwable -> La9
            r1.<init>()     // Catch: java.lang.Throwable -> La9
            int r4 = r11.i     // Catch: java.lang.Throwable -> L94
            int r5 = r11.e     // Catch: java.lang.Throwable -> L94
            int r6 = r11.f     // Catch: java.lang.Throwable -> L94
            int r7 = r11.g     // Catch: java.lang.Throwable -> L94
            int r8 = r11.h     // Catch: java.lang.Throwable -> L94
            r3 = r1
            r3.setCellLocationData(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L94
        L94:
            r9 = r1
            r1 = r0
            r0 = r9
            goto Lac
        L98:
            android.telephony.gsm.GsmCellLocation r1 = new android.telephony.gsm.GsmCellLocation     // Catch: java.lang.Throwable -> La9
            r1.<init>()     // Catch: java.lang.Throwable -> La9
            int r2 = r11.c     // Catch: java.lang.Throwable -> La5
            int r11 = r11.d     // Catch: java.lang.Throwable -> La5
            r1.setLacAndCid(r2, r11)     // Catch: java.lang.Throwable -> La5
            goto Lac
        La5:
            r9 = r1
            r1 = r0
            r0 = r9
            goto L94
        La9:
            r1 = r0
            goto L94
        Lab:
            r1 = r0
        Lac:
            if (r0 != 0) goto Laf
            return r1
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d33.c(java.util.List):android.telephony.CellLocation");
    }

    public final ArrayList e() {
        return this.c;
    }

    public final b33 g(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        String[] strArrM = o33.m(this.g);
        int i2 = 0;
        try {
            i = Integer.parseInt(strArrM[0]);
            try {
                i2 = Integer.parseInt(strArrM[1]);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i = 0;
        }
        b33 b33VarF = f(2, z, i, i2, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
        b33VarF.g = cellIdentity.getSystemId();
        b33VarF.h = cellIdentity.getNetworkId();
        b33VarF.i = cellIdentity.getBasestationId();
        b33VarF.e = cellIdentity.getLatitude();
        b33VarF.f = cellIdentity.getLongitude();
        return b33VarF;
    }

    public final void l(CellLocation cellLocation, String[] strArr) {
        b33 b33VarK;
        if (cellLocation == null || this.g == null) {
            return;
        }
        this.c.clear();
        if (x(cellLocation)) {
            this.b = 1;
            this.c.add(B(cellLocation, strArr));
            List<NeighboringCellInfo> list = Build.VERSION.SDK_INT <= 28 ? (List) m33.c(this.g, "getNeighboringCellInfo", new Object[0]) : null;
            if (list == null || list.isEmpty()) {
                return;
            }
            for (NeighboringCellInfo neighboringCellInfo : list) {
                if (neighboringCellInfo != null && o(neighboringCellInfo.getLac(), neighboringCellInfo.getCid()) && (b33VarK = k(neighboringCellInfo, strArr)) != null && !this.c.contains(b33VarK)) {
                    this.c.add(b33VarK);
                }
            }
        }
    }

    public final boolean t(CellLocation cellLocation) {
        String str;
        boolean z = false;
        if (cellLocation == null) {
            return false;
        }
        int iA = A(cellLocation);
        if (iA == 1) {
            try {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                return o(gsmCellLocation.getLac(), gsmCellLocation.getCid());
            } catch (Throwable th) {
                th = th;
                str = "cgiUseful Cgi.I_GSM_T";
            }
        } else {
            if (iA != 2) {
                return true;
            }
            try {
                if (m33.f(cellLocation, "getSystemId", new Object[0]) > 0 && m33.f(cellLocation, "getNetworkId", new Object[0]) >= 0) {
                    if (m33.f(cellLocation, "getBaseStationId", new Object[0]) >= 0) {
                        z = true;
                    }
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
                str = "cgiUseful Cgi.I_CDMA_T";
            }
        }
        k33.b(th, "CgiManager", str);
        return true;
    }

    public final ArrayList u() {
        return this.e;
    }

    public final void v(int i) {
        ArrayList arrayList;
        if (i == -113) {
            this.f = -113;
            return;
        }
        this.f = i;
        int i2 = this.b;
        if ((i2 != 1 && i2 != 2) || (arrayList = this.c) == null || arrayList.isEmpty()) {
            return;
        }
        try {
            ((b33) this.c.get(0)).j = this.f;
        } catch (Throwable unused) {
        }
    }

    public final void w(CellLocation cellLocation, String[] strArr) {
        if (cellLocation == null) {
            return;
        }
        this.c.clear();
        if (o33.v() < 5) {
            return;
        }
        try {
            boolean z = true;
            if (this.i != null) {
                try {
                    Field declaredField = cellLocation.getClass().getDeclaredField("mGsmCellLoc");
                    if (!declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) declaredField.get(cellLocation);
                    if (gsmCellLocation != null && x(gsmCellLocation)) {
                        l(gsmCellLocation, strArr);
                        return;
                    }
                } catch (Throwable unused) {
                }
            }
            if (x(cellLocation)) {
                this.b = 2;
                b33 b33Var = new b33(2, true);
                b33Var.a = Integer.parseInt(strArr[0]);
                b33Var.b = Integer.parseInt(strArr[1]);
                b33Var.g = m33.f(cellLocation, "getSystemId", new Object[0]);
                b33Var.h = m33.f(cellLocation, "getNetworkId", new Object[0]);
                b33Var.i = m33.f(cellLocation, "getBaseStationId", new Object[0]);
                b33Var.j = this.f;
                b33Var.e = m33.f(cellLocation, "getBaseStationLatitude", new Object[0]);
                int iF = m33.f(cellLocation, "getBaseStationLongitude", new Object[0]);
                b33Var.f = iF;
                int i = b33Var.e;
                if (i != iF || i <= 0) {
                    z = false;
                }
                if (i < 0 || iF < 0 || i == Integer.MAX_VALUE || iF == Integer.MAX_VALUE || z) {
                    b33Var.e = 0;
                    b33Var.f = 0;
                }
                if (this.c.contains(b33Var)) {
                    return;
                }
                this.c.add(b33Var);
            }
        } catch (Throwable th) {
            k33.b(th, "CgiManager", "hdlCdmaLocChange");
        }
    }

    public final boolean x(CellLocation cellLocation) {
        boolean zT = t(cellLocation);
        if (!zT) {
            this.b = 0;
        }
        return zT;
    }

    public final int z() {
        return this.b;
    }
}
