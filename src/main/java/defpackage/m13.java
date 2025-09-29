package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import cn.leancloud.command.SessionControlPacket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes.dex */
public final class m13 {
    public Context a;
    public TelephonyManager g;
    public v03 h;
    public SignalStrength k;
    public TelephonyManager$CellInfoCallback n;
    public p03 u;
    public boolean b = false;
    public boolean c = false;
    public ArrayList d = new ArrayList();
    public String e = null;
    public ArrayList f = new ArrayList();
    public long i = 0;
    public PhoneStateListener j = null;
    public boolean l = false;
    public Object m = new Object();
    public boolean o = false;
    public boolean p = false;
    public StringBuilder q = null;
    public String r = null;
    public String s = null;
    public String t = null;

    public class a extends TelephonyManager$CellInfoCallback {
        public a() {
        }

        public final void onCellInfo(List list) {
            try {
                if (l23.A() - m13.this.i < 500) {
                    return;
                }
                m13.t(m13.this);
                m13.this.j(m13.this.O());
                m13.this.k(list);
                m13.this.i = l23.A();
            } catch (SecurityException e) {
                m13.this.t = e.getMessage();
            } catch (Throwable th) {
                d23.h(th, "Cgi", "cellInfo");
            }
        }
    }

    public class b extends PhoneStateListener {
        public b() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellInfoChanged(List list) {
            try {
                f23.c();
                if (m13.this.u != null) {
                    m13.this.u.p();
                }
                if (l23.A() - m13.this.i < 500) {
                    return;
                }
                m13.this.j(m13.this.O());
                m13.this.k(list);
                m13.this.i = l23.A();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellLocationChanged(CellLocation cellLocation) {
            f23.c();
            if (l23.A() - m13.this.i < 500) {
                return;
            }
            try {
                m13.this.j(cellLocation);
                m13.this.k(m13.this.P());
                m13.this.i = l23.A();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i) {
            super.onDataConnectionStateChanged(i);
        }

        @Override // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            try {
                int state = serviceState.getState();
                if (state == 0) {
                    m13.this.o(false, false);
                } else {
                    if (state != 1) {
                        return;
                    }
                    m13.this.E();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthChanged(int i) {
            super.onSignalStrengthChanged(i);
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (signalStrength == null) {
                return;
            }
            m13 m13Var = m13.this;
            m13Var.k = signalStrength;
            try {
                if (m13Var.u != null) {
                    m13.this.u.p();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public m13(Context context, Handler handler) {
        this.g = null;
        this.h = null;
        this.a = context;
        this.g = (TelephonyManager) l23.g(context, "phone");
        J();
        v03 v03Var = new v03(context, "cellAge", handler);
        this.h = v03Var;
        v03Var.c();
    }

    public static w03 d(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        w03 w03Var = new w03(i, z);
        w03Var.a = i2;
        w03Var.b = i3;
        w03Var.c = i4;
        w03Var.d = i5;
        w03Var.k = i6;
        return w03Var;
    }

    public static w03 f(CellInfoGsm cellInfoGsm, boolean z) {
        if (cellInfoGsm == null || cellInfoGsm.getCellIdentity() == null) {
            return null;
        }
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        w03 w03VarD = d(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
        w03VarD.o = cellInfoGsm.getCellIdentity().getBsic();
        w03VarD.p = cellInfoGsm.getCellIdentity().getArfcn();
        w03VarD.q = cellInfoGsm.getCellSignalStrength().getTimingAdvance();
        w03VarD.s = cellInfoGsm.getCellSignalStrength().getDbm();
        return w03VarD;
    }

    public static w03 g(CellInfoLte cellInfoLte, boolean z) {
        if (cellInfoLte == null || cellInfoLte.getCellIdentity() == null) {
            return null;
        }
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        w03 w03VarD = d(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        w03VarD.o = cellIdentity.getPci();
        w03VarD.p = cellIdentity.getEarfcn();
        w03VarD.q = cellInfoLte.getCellSignalStrength().getTimingAdvance();
        w03VarD.s = cellInfoLte.getCellSignalStrength().getDbm();
        return w03VarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.w03 h(android.telephony.CellInfoNr r14, boolean r15) {
        /*
            if (r14 == 0) goto L96
            android.telephony.CellIdentity r0 = defpackage.g13.a(r14)
            if (r0 != 0) goto La
            goto L96
        La:
            android.telephony.CellIdentity r0 = defpackage.g13.a(r14)
            android.telephony.CellIdentityNr r0 = defpackage.l13.a(r0)
            int r1 = defpackage.h13.a(r0)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            if (r1 != r2) goto L33
            java.lang.String r2 = "HUAWEI"
            java.lang.String r4 = android.os.Build.MANUFACTURER
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L33
            java.lang.String r2 = "getHwTac"
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L2f
            int r1 = defpackage.h23.f(r0, r2, r4)     // Catch: java.lang.Throwable -> L2f
            goto L33
        L2f:
            r2 = move-exception
            r2.printStackTrace()
        L33:
            long r4 = defpackage.y03.a(r0)
            java.lang.String r2 = defpackage.z03.a(r0)     // Catch: java.lang.Throwable -> L4c
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r6 = defpackage.a13.a(r0)     // Catch: java.lang.Throwable -> L4a
            int r3 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Throwable -> L4a
        L47:
            r9 = r2
            r10 = r3
            goto L52
        L4a:
            r6 = move-exception
            goto L4e
        L4c:
            r6 = move-exception
            r2 = r3
        L4e:
            r6.printStackTrace()
            goto L47
        L52:
            android.telephony.CellSignalStrength r2 = defpackage.k13.a(r14)
            android.telephony.CellSignalStrengthNr r2 = defpackage.b13.a(r2)
            int r13 = defpackage.c13.a(r2)
            r7 = 5
            int r11 = defpackage.h13.a(r0)
            r12 = 0
            r8 = r15
            w03 r15 = d(r7, r8, r9, r10, r11, r12, r13)
            r15.e = r4
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r1 <= r2) goto L76
            r15.c = r3
            goto L7f
        L76:
            if (r1 <= r3) goto L7d
            r15.c = r3
            r15.q = r1
            goto L7f
        L7d:
            r15.c = r1
        L7f:
            int r1 = defpackage.i13.a(r0)
            r15.o = r1
            int r0 = defpackage.j13.a(r0)
            r15.p = r0
            android.telephony.CellSignalStrength r14 = defpackage.k13.a(r14)
            int r14 = r14.getDbm()
            r15.s = r14
            return r15
        L96:
            r14 = 0
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m13.h(android.telephony.CellInfoNr, boolean):w03");
    }

    public static w03 i(CellInfoWcdma cellInfoWcdma, boolean z) {
        if (cellInfoWcdma == null || cellInfoWcdma.getCellIdentity() == null) {
            return null;
        }
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        w03 w03VarD = d(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        w03VarD.o = cellIdentity.getPsc();
        w03VarD.p = cellInfoWcdma.getCellIdentity().getUarfcn();
        w03VarD.s = cellInfoWcdma.getCellSignalStrength().getDbm();
        return w03VarD;
    }

    public static boolean p(int i) {
        return i > 0 && i <= 15;
    }

    public static int q(int i) {
        return (i * 2) - 113;
    }

    public static /* synthetic */ boolean t(m13 m13Var) {
        m13Var.o = true;
        return true;
    }

    public final synchronized w03 A() {
        if (this.p) {
            return null;
        }
        ArrayList arrayList = this.f;
        if (arrayList.size() <= 0) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w03 w03Var = (w03) it.next();
            if (w03Var.n) {
                return w03Var.clone();
            }
        }
        return ((w03) arrayList.get(0)).clone();
    }

    public final int B() {
        return L() | (this.b ? 4 : 0) | (this.c ? 8 : 0);
    }

    public final int C() {
        return L() & 3;
    }

    public final TelephonyManager D() {
        return this.g;
    }

    public final synchronized void E() {
        this.t = null;
        this.d.clear();
        this.f.clear();
        this.b = false;
        this.c = false;
    }

    public final String F() {
        return this.t;
    }

    public final String G() {
        return this.e;
    }

    public final synchronized String H() {
        try {
            if (this.p) {
                E();
            }
            StringBuilder sb = this.q;
            if (sb == null) {
                this.q = new StringBuilder();
            } else {
                sb.delete(0, sb.length());
            }
            if (C() == 1) {
                for (int i = 1; i < this.d.size(); i++) {
                    StringBuilder sb2 = this.q;
                    sb2.append("#");
                    sb2.append(((w03) this.d.get(i)).b);
                    StringBuilder sb3 = this.q;
                    sb3.append("|");
                    sb3.append(((w03) this.d.get(i)).c);
                    StringBuilder sb4 = this.q;
                    sb4.append("|");
                    sb4.append(((w03) this.d.get(i)).d);
                }
            }
            for (int i2 = 1; i2 < this.f.size(); i2++) {
                w03 w03Var = (w03) this.f.get(i2);
                int i3 = w03Var.l;
                if (i3 == 1 || i3 == 3 || i3 == 4 || i3 == 5) {
                    StringBuilder sb5 = this.q;
                    sb5.append("#");
                    sb5.append(w03Var.l);
                    StringBuilder sb6 = this.q;
                    sb6.append("|");
                    sb6.append(w03Var.a);
                    StringBuilder sb7 = this.q;
                    sb7.append("|");
                    sb7.append(w03Var.b);
                    StringBuilder sb8 = this.q;
                    sb8.append("|");
                    sb8.append(w03Var.c);
                    StringBuilder sb9 = this.q;
                    sb9.append("|");
                    sb9.append(w03Var.a());
                } else if (i3 == 2) {
                    StringBuilder sb10 = this.q;
                    sb10.append("#");
                    sb10.append(w03Var.l);
                    StringBuilder sb11 = this.q;
                    sb11.append("|");
                    sb11.append(w03Var.a);
                    StringBuilder sb12 = this.q;
                    sb12.append("|");
                    sb12.append(w03Var.h);
                    StringBuilder sb13 = this.q;
                    sb13.append("|");
                    sb13.append(w03Var.i);
                    StringBuilder sb14 = this.q;
                    sb14.append("|");
                    sb14.append(w03Var.j);
                }
            }
            if (this.q.length() > 0) {
                this.q.deleteCharAt(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.q.toString();
    }

    public final boolean I() {
        try {
            TelephonyManager telephonyManager = this.g;
            if (telephonyManager != null) {
                if (!TextUtils.isEmpty(telephonyManager.getSimOperator())) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.g.getSimCountryIso())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            int iE = l23.e(l23.K(this.a));
            return iE == 0 || iE == 4 || iE == 2 || iE == 5 || iE == 3;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public final void J() {
        if (this.g == null) {
            return;
        }
        K();
    }

    public final void K() {
        try {
            if (this.j == null) {
                this.j = new b();
            }
            int i = Build.VERSION.SDK_INT;
            int i2 = 336;
            if (i < 31) {
                f23.c();
            } else if (this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                this.s = "hasFineLocPerm";
                f23.c();
            } else {
                this.s = "hasNoFineLocPerm";
                f23.c();
                i2 = 320;
            }
            if (i >= 31) {
                boolean z = this.a.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                boolean z2 = this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
                if (z && z2) {
                    i2 |= 1024;
                }
                f23.c();
                this.r = z ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                this.s = z2 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                f23.c();
            } else {
                f23.c();
                i2 |= 1024;
            }
            PhoneStateListener phoneStateListener = this.j;
            if (phoneStateListener != null) {
                this.g.listen(phoneStateListener, i2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int L() {
        w03 w03VarZ = z();
        if (w03VarZ != null) {
            return w03VarZ.l;
        }
        return 0;
    }

    public final CellLocation M() {
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                this.t = null;
                return cellLocation;
            } catch (SecurityException e) {
                this.t = e.getMessage();
            } catch (Throwable th) {
                this.t = null;
                d23.h(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    public final boolean N() {
        return !this.p && l23.A() - this.i >= 45000;
    }

    public final CellLocation O() {
        if (this.g == null) {
            return null;
        }
        return M();
    }

    public final List P() {
        TelephonyManager telephonyManager;
        List<CellInfo> allCellInfo;
        try {
            if (l23.J() < 18 || (telephonyManager = this.g) == null) {
                return null;
            }
            try {
                allCellInfo = telephonyManager.getAllCellInfo();
            } catch (SecurityException e) {
                e = e;
                allCellInfo = null;
            }
            try {
                this.t = null;
            } catch (SecurityException e2) {
                e = e2;
                this.t = e.getMessage();
                return allCellInfo;
            }
            return allCellInfo;
        } catch (Throwable th) {
            d23.h(th, "Cgi", "getNewCells");
            return null;
        }
    }

    public final List c() {
        ArrayList arrayList = new ArrayList();
        List<CellInfo> allCellInfo = this.g.getAllCellInfo();
        if (allCellInfo != null) {
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
                    wz2 wz2Var = new wz2(cellInfo.isRegistered(), true);
                    wz2Var.q = cellIdentity.getLatitude();
                    wz2Var.r = cellIdentity.getLongitude();
                    wz2Var.m = cellIdentity.getSystemId();
                    wz2Var.n = cellIdentity.getNetworkId();
                    wz2Var.p = cellIdentity.getBasestationId();
                    wz2Var.d = cellInfoCdma.getCellSignalStrength().getAsuLevel();
                    wz2Var.c = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    arrayList.add(wz2Var);
                } else if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                    xz2 xz2Var = new xz2(cellInfo.isRegistered(), true);
                    xz2Var.a = String.valueOf(cellIdentity2.getMcc());
                    xz2Var.b = String.valueOf(cellIdentity2.getMnc());
                    xz2Var.m = cellIdentity2.getLac();
                    xz2Var.n = cellIdentity2.getCid();
                    xz2Var.c = cellInfoGsm.getCellSignalStrength().getDbm();
                    xz2Var.d = cellInfoGsm.getCellSignalStrength().getAsuLevel();
                    xz2Var.q = cellIdentity2.getArfcn();
                    xz2Var.r = cellIdentity2.getBsic();
                    arrayList.add(xz2Var);
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    yz2 yz2Var = new yz2(cellInfo.isRegistered());
                    yz2Var.a = String.valueOf(cellIdentity3.getMcc());
                    yz2Var.b = String.valueOf(cellIdentity3.getMnc());
                    yz2Var.p = cellIdentity3.getPci();
                    yz2Var.d = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    yz2Var.n = cellIdentity3.getCi();
                    yz2Var.m = cellIdentity3.getTac();
                    yz2Var.r = cellInfoLte.getCellSignalStrength().getTimingAdvance();
                    yz2Var.c = cellInfoLte.getCellSignalStrength().getDbm();
                    yz2Var.q = cellIdentity3.getEarfcn();
                    arrayList.add(yz2Var);
                } else if (cellInfo instanceof CellInfoWcdma) {
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                    zz2 zz2Var = new zz2(cellInfo.isRegistered(), true);
                    zz2Var.a = String.valueOf(cellIdentity4.getMcc());
                    zz2Var.b = String.valueOf(cellIdentity4.getMnc());
                    zz2Var.m = cellIdentity4.getLac();
                    zz2Var.n = cellIdentity4.getCid();
                    zz2Var.p = cellIdentity4.getPsc();
                    zz2Var.d = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
                    zz2Var.c = cellInfoWcdma.getCellSignalStrength().getDbm();
                    zz2Var.q = cellIdentity4.getUarfcn();
                    arrayList.add(zz2Var);
                }
            }
        }
        return arrayList;
    }

    public final w03 e(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        if (cellInfoCdma != null && cellInfoCdma.getCellIdentity() != null) {
            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
            if (cellIdentity.getSystemId() > 0 && cellIdentity.getNetworkId() >= 0 && cellIdentity.getBasestationId() >= 0) {
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                String[] strArrX = l23.x(this.g);
                int i2 = 0;
                try {
                    i = Integer.parseInt(strArrX[0]);
                    try {
                        i2 = Integer.parseInt(strArrX[1]);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    i = 0;
                }
                w03 w03VarD = d(2, z, i, i2, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
                w03VarD.h = cellIdentity2.getSystemId();
                w03VarD.i = cellIdentity2.getNetworkId();
                w03VarD.j = cellIdentity2.getBasestationId();
                w03VarD.f = cellIdentity2.getLatitude();
                w03VarD.g = cellIdentity2.getLongitude();
                w03VarD.s = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                return w03VarD;
            }
        }
        return null;
    }

    public final synchronized void j(CellLocation cellLocation) {
        try {
            String[] strArrX = l23.x(this.g);
            this.d.clear();
            if (cellLocation instanceof GsmCellLocation) {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                w03 w03Var = new w03(1, true);
                w03Var.a = l23.R(strArrX[0]);
                w03Var.b = l23.R(strArrX[1]);
                w03Var.c = gsmCellLocation.getLac();
                w03Var.d = gsmCellLocation.getCid();
                SignalStrength signalStrength = this.k;
                if (signalStrength != null) {
                    int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                    w03Var.s = gsmSignalStrength == 99 ? Integer.MAX_VALUE : q(gsmSignalStrength);
                }
                w03Var.r = false;
                this.h.d(w03Var);
                this.d.add(w03Var);
                return;
            }
            if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                w03 w03Var2 = new w03(2, true);
                w03Var2.a = Integer.parseInt(strArrX[0]);
                w03Var2.b = Integer.parseInt(strArrX[1]);
                w03Var2.f = cdmaCellLocation.getBaseStationLatitude();
                w03Var2.g = cdmaCellLocation.getBaseStationLongitude();
                w03Var2.h = cdmaCellLocation.getSystemId();
                w03Var2.i = cdmaCellLocation.getNetworkId();
                w03Var2.j = cdmaCellLocation.getBaseStationId();
                SignalStrength signalStrength2 = this.k;
                if (signalStrength2 != null) {
                    w03Var2.s = signalStrength2.getCdmaDbm();
                }
                w03Var2.r = false;
                this.h.d(w03Var2);
                this.d.add(w03Var2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(List list) {
        try {
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (list != null && list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    CellInfo cellInfo = (CellInfo) list.get(i);
                    if (cellInfo != null) {
                        boolean zIsRegistered = cellInfo.isRegistered();
                        w03 w03VarE = cellInfo instanceof CellInfoCdma ? e((CellInfoCdma) cellInfo, zIsRegistered) : cellInfo instanceof CellInfoGsm ? f((CellInfoGsm) cellInfo, zIsRegistered) : cellInfo instanceof CellInfoWcdma ? i((CellInfoWcdma) cellInfo, zIsRegistered) : cellInfo instanceof CellInfoLte ? g((CellInfoLte) cellInfo, zIsRegistered) : (Build.VERSION.SDK_INT < 29 || !x03.a(cellInfo)) ? null : h(d13.a(cellInfo), zIsRegistered);
                        if (w03VarE != null) {
                            this.h.d(w03VarE);
                            w03VarE.m = (short) Math.min(WebSocketProtocol.PAYLOAD_SHORT_MAX, this.h.r(w03VarE));
                            w03VarE.r = true;
                            this.f.add(w03VarE);
                        }
                    }
                }
                this.b = false;
                ArrayList arrayList2 = this.f;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    this.b = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l(p03 p03Var) {
        this.u = p03Var;
    }

    public final void n(boolean z) {
        PhoneStateListener phoneStateListener;
        this.h.g(z);
        this.i = 0L;
        synchronized (this.m) {
            this.l = true;
        }
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null && (phoneStateListener = this.j) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
            } catch (Throwable th) {
                d23.h(th, "CgiManager", "destroy");
            }
        }
        this.j = null;
        this.k = null;
        this.g = null;
    }

    public final void o(boolean z, boolean z2) {
        try {
            this.p = l23.m(this.a);
            if (N()) {
                s(z, z2);
                j(O());
                k(P());
            }
            if (this.p) {
                E();
            }
        } catch (SecurityException e) {
            this.t = e.getMessage();
        } catch (Throwable th) {
            d23.h(th, "CgiManager", SessionControlPacket.SessionControlOp.RENEW_RTMTOKEN);
        }
    }

    public final void r() {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                String str = this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                String str2 = this.a.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                boolean z = (TextUtils.isEmpty(this.s) || this.s.equals(str)) ? false : true;
                if ((TextUtils.isEmpty(this.r) || this.r.equals(str2)) && !z) {
                    return;
                }
                f23.c();
                K();
            }
        } catch (Throwable unused) {
            f23.c();
        }
    }

    public final void s(boolean z, boolean z2) {
        if (!this.p && this.g != null && Build.VERSION.SDK_INT >= 29 && this.a.getApplicationInfo().targetSdkVersion >= 29) {
            if (this.n == null) {
                this.n = new a();
            }
            this.g.requestCellInfoUpdate(ly2.f().c(), this.n);
            if (z2 || z) {
                for (int i = 0; !this.o && i < 20; i++) {
                    try {
                        Thread.sleep(5L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.c = false;
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.e = networkOperator;
            if (!TextUtils.isEmpty(networkOperator)) {
                this.c = true;
            }
        }
        this.i = l23.A();
    }

    public final synchronized ArrayList v() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((w03) it.next()).clone());
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList w() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.f;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((w03) it.next()).clone());
            }
        }
        return arrayList;
    }

    public final synchronized w03 z() {
        if (this.p) {
            return null;
        }
        ArrayList arrayList = this.d;
        if (arrayList.size() <= 0) {
            return null;
        }
        return ((w03) arrayList.get(0)).clone();
    }
}
