package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.websocket.OKWebSocketClient;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.MarkerOptions;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import defpackage.a;
import defpackage.ct2;
import defpackage.d81;
import defpackage.ms2;
import defpackage.rs2;
import defpackage.ts2;
import defpackage.u33;
import defpackage.w33;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class m03 extends View implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener, tr2, ts2.b, ct2.a, u33.a, w33.a {
    public static int E0 = Color.rgb(222, 215, 214);
    public static Paint F0 = null;
    public static Bitmap G0 = null;
    public cs2 A;
    public int A0;
    public qt2 B;
    public int B0;
    public jt2 C;
    public boolean C0;
    public at2 D;
    public float D0;
    public n31 E;
    public y33 F;
    public ls2 G;
    public mz2 H;
    public boolean I;
    public boolean J;
    public t33 K;
    public ns2 L;
    public boolean M;
    public boolean N;
    public View O;
    public a.b P;
    public qs2 Q;
    public a.k R;
    public Drawable S;
    public zr2 T;
    public boolean U;
    public boolean V;
    public boolean W;
    public Context a;
    public a.f a0;
    public rs2 b;
    public boolean b0;
    public hs2 c;
    public Timer c0;
    public boolean d;
    public Thread d0;
    public boolean e;
    public TimerTask e0;
    public q81 f;
    public Handler f0;
    public vr2 g;
    public Handler g0;
    public final Handler h0;
    public final int[] i;
    public int i0;
    public boolean j;
    public Point j0;
    public GestureDetector k0;
    public ts2.a l0;
    public int m;
    public ArrayList m0;
    public float[] n;
    public ArrayList n0;
    public Scroller o0;
    public tn p;
    public int p0;
    public long q;
    public int q0;
    public boolean r;
    public Matrix r0;
    public ks2 s;
    public float s0;
    public rt2 t;
    public boolean t0;
    public ms2 u;
    public float u0;
    public gs2 v;
    public float v0;
    public Location w;
    public int w0;
    public c33 x;
    public int x0;
    public boolean y;
    public long y0;
    public us2 z;
    public int z0;

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            try {
                m03.this.h0.sendEmptyMessage(19);
            } catch (Throwable th) {
                ut2.j(th, "AMapDelegateImpGLSurfaceView", "TimerTask run");
            }
        }
    }

    public class b extends Handler {
        public String a = "onTouchHandler";

        public b() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                m03.P(m03.this);
            } catch (Throwable th) {
                ut2.j(th, "AMapDelegateImpGLSurfaceView", this.a);
            }
        }
    }

    public class c extends Handler {
        public String a = "handleMessage";

        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0066 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:9:0x0010, B:19:0x0026, B:21:0x002b, B:23:0x0038, B:34:0x0070, B:36:0x007d, B:38:0x0083, B:28:0x0046, B:30:0x004e, B:32:0x005a, B:33:0x0066, B:40:0x0089, B:43:0x0094, B:48:0x00a2, B:50:0x00af, B:51:0x00b8, B:53:0x00c0, B:55:0x00c8, B:57:0x00d4, B:58:0x00f2, B:60:0x00fd, B:59:0x00f8, B:62:0x0108, B:46:0x009a, B:64:0x010c, B:66:0x0115, B:68:0x011c, B:70:0x0120, B:71:0x0124, B:73:0x012a, B:75:0x0136, B:78:0x0143, B:80:0x018a, B:81:0x018c, B:83:0x0194, B:85:0x01a2, B:87:0x01ab, B:86:0x01a6), top: B:91:0x0010, inners: #1 }] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void handleMessage(android.os.Message r8) {
            /*
                Method dump skipped, instructions count: 450
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: m03.c.handleMessage(android.os.Message):void");
        }
    }

    public class d implements ot2 {
        public d() {
        }

        @Override // defpackage.ot2
        public final String a(int i, int i2, int i3) {
            StringBuilder sb = new StringBuilder();
            ps2.a();
            sb.append(ps2.e());
            sb.append("/appmaptile?z=");
            sb.append(i3);
            sb.append("&x=");
            sb.append(i);
            sb.append("&y=");
            sb.append(i2);
            sb.append("&lang=zh_cn&size=1&scale=1&style=6");
            return sb.toString();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (m03.this.B != null) {
                m03.this.B.e();
            }
        }
    }

    public class f implements Runnable {
        public Context a;

        public f(Context context, a.c cVar) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ut2.m(new File(ut2.o(this.a)));
            } catch (Throwable th) {
                mw2.o(th, "AMapDelegateImpGLSurfaceView", "RemoveCacheRunnable");
            }
        }
    }

    public m03(Context context) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context);
        this.d = false;
        this.e = true;
        this.i = new int[]{10000000, 5000000, 2000000, 1000000, 500000, 200000, 100000, Conversation.STATUS_ON_MESSAGE, HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT, 20000, 10000, 5000, 2000, OKWebSocketClient.CODE.NORMAL_CLOSE, 500, 200, 100, 50, 25, 10, 5};
        this.j = true;
        this.m = 1;
        this.n = new float[2];
        this.r = false;
        this.s = new ks2(this);
        this.y = false;
        this.H = null;
        this.I = false;
        this.J = false;
        this.M = false;
        this.N = false;
        this.S = null;
        this.U = false;
        this.V = false;
        this.W = false;
        this.b0 = false;
        this.c0 = null;
        this.d0 = null;
        this.e0 = new a();
        this.f0 = new Handler();
        this.g0 = new b();
        this.h0 = new c();
        this.i0 = 0;
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.p0 = 0;
        this.q0 = 0;
        this.r0 = new Matrix();
        this.s0 = 1.0f;
        this.t0 = false;
        this.y0 = 0L;
        this.z0 = 0;
        this.A0 = 0;
        this.B0 = 0;
        this.C0 = false;
        this.D0 = -1.0f;
        P0();
        setClickable(true);
        X(context);
    }

    public static /* synthetic */ a.i C0(m03 m03Var) {
        m03Var.getClass();
        return null;
    }

    public static /* synthetic */ a.d F0(m03 m03Var) {
        m03Var.getClass();
        return null;
    }

    public static /* synthetic */ a.InterfaceC0000a G0(m03 m03Var) {
        m03Var.getClass();
        return null;
    }

    public static synchronized Paint H() {
        try {
            if (F0 == null) {
                Paint paint = new Paint();
                F0 = paint;
                paint.setColor(-7829368);
                F0.setAlpha(90);
                F0.setPathEffect(new DashPathEffect(new float[]{2.0f, 2.5f}, 1.0f));
            }
        } catch (Throwable th) {
            throw th;
        }
        return F0;
    }

    public static /* synthetic */ a.InterfaceC0000a J0(m03 m03Var) {
        m03Var.getClass();
        return null;
    }

    public static /* synthetic */ boolean L0(m03 m03Var) {
        m03Var.J = false;
        return false;
    }

    public static float O(float f2, float f3, double d2) {
        return (float) (d2 / Math.pow(2.0d, f2 - f3));
    }

    public static /* synthetic */ a.j P(m03 m03Var) {
        m03Var.getClass();
        return null;
    }

    public static int V0() {
        return E0;
    }

    public static /* synthetic */ a.g l0(m03 m03Var) {
        m03Var.getClass();
        return null;
    }

    public static /* synthetic */ a.i z0(m03 m03Var) {
        m03Var.getClass();
        return null;
    }

    @Override // defpackage.qm0
    public final ds A(CircleOptions circleOptions) {
        rs2 rs2Var;
        try {
            rs2Var = this.b;
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "addCircle");
        }
        if (rs2Var == null) {
            return null;
        }
        ur2 ur2VarA = rs2Var.e.a(circleOptions);
        postInvalidate();
        if (ur2VarA != null) {
            return new ds(ur2VarA);
        }
        return null;
    }

    public final ts2 A0() {
        return this.l0;
    }

    @Override // defpackage.qm0
    public final float B() {
        rs2.c cVar;
        rs2 rs2Var = this.b;
        if (rs2Var == null || (cVar = rs2Var.b) == null) {
            return 0.0f;
        }
        try {
            return cVar.o();
        } catch (Exception e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "getZoomLevel");
            return 0.0f;
        }
    }

    public final float B0() {
        return this.s0;
    }

    @Override // defpackage.qm0
    public final void C(boolean z) {
        if (z) {
            this.D.setVisibility(0);
            K0();
        } else {
            this.D.c("");
            this.D.b(0);
            this.D.setVisibility(8);
        }
    }

    @Override // u33.a
    public final void D() {
        this.h0.sendEmptyMessage(17);
    }

    @Override // defpackage.qm0
    public final float E() {
        rs2.c cVar;
        rs2 rs2Var = this.b;
        return (rs2Var == null || (cVar = rs2Var.b) == null) ? z33.c : cVar.a();
    }

    public final void E0() {
        this.u0 = 0.0f;
        this.v0 = 0.0f;
    }

    @Override // defpackage.qm0
    public final void F(boolean z) {
        try {
            n31 n31Var = this.E;
            if (n31Var == null) {
                this.v.b(false);
            } else if (z) {
                n31Var.activate(this.x);
                this.v.b(true);
                if (this.z == null) {
                    this.z = new us2(this, this.a);
                }
            } else {
                us2 us2Var = this.z;
                if (us2Var != null) {
                    us2Var.a();
                    this.z = null;
                }
                this.E.a();
                this.v.b(false);
            }
            if (!z) {
                this.A.a(z);
            }
            this.y = z;
        } catch (Throwable th) {
            mw2.o(th, "AMapDelegateImpGLSurfaceView", "setMyLocationEnabled");
            th.printStackTrace();
        }
    }

    @Override // defpackage.qm0
    public final Location G() {
        c33 c33Var;
        if (this.E == null || (c33Var = this.x) == null) {
            return null;
        }
        return c33Var.b;
    }

    public final void H0() {
        this.h0.sendEmptyMessage(10);
    }

    public final void I() {
        Point point = this.j0;
        if (point == null) {
            return;
        }
        int i = point.x;
        int i2 = this.z0;
        int i3 = point.y;
        int i4 = this.A0;
        point.x = i2;
        point.y = i4;
        this.c.u(i - i2, i3 - i4);
    }

    public final CameraPosition J() {
        if (Q0() == null) {
            return null;
        }
        return CameraPosition.c(new LatLng(r0.c() / 1000000.0d, r0.a() / 1000000.0d), B());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K() {
        /*
            r9 = this;
            at2 r0 = r9.D
            if (r0 != 0) goto L5
            return
        L5:
            float r0 = r9.D0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L5a
            int r0 = r9.getWidth()
            int r1 = r9.getHeight()
            android.content.Context r2 = r9.a
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.densityDpi
            r3 = 120(0x78, float:1.68E-43)
            r4 = 100
            if (r2 <= r3) goto L34
            r5 = 160(0xa0, float:2.24E-43)
            r6 = 480(0x1e0, float:6.73E-43)
            if (r2 > r5) goto L36
            int r0 = java.lang.Math.max(r0, r1)
            if (r0 > r6) goto L34
            goto L54
        L34:
            r3 = r4
            goto L54
        L36:
            r3 = 240(0xf0, float:3.36E-43)
            if (r2 > r3) goto L48
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 < r1) goto L45
            r3 = 60
            goto L54
        L45:
            r3 = 70
            goto L54
        L48:
            r0 = 320(0x140, float:4.48E-43)
            r3 = 50
            if (r2 > r0) goto L4f
            goto L54
        L4f:
            if (r2 > r6) goto L52
            goto L54
        L52:
            r3 = 40
        L54:
            float r0 = (float) r3
            r1 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 / r1
            r9.D0 = r0
        L5a:
            com.amap.api.maps2d.model.LatLng r0 = r9.L()
            if (r0 != 0) goto L61
            return
        L61:
            float r1 = r9.B()
            float r2 = r9.D0
            double r3 = r0.a
            r5 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r3 = r3 * r5
            r7 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r3 = r3 / r7
            double r3 = java.lang.Math.cos(r3)
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = r3 * r7
            double r3 = r3 * r5
            r5 = 4708606483430899712(0x415854a640000000, double:6378137.0)
            double r3 = r3 * r5
            double r5 = (double) r1
            double r5 = java.lang.Math.pow(r7, r5)
            r7 = 4643211215818981376(0x4070000000000000, double:256.0)
            double r5 = r5 * r7
            double r3 = r3 / r5
            float r0 = (float) r3
            double r3 = (double) r0
            int[] r0 = r9.i
            int r1 = (int) r1
            r0 = r0[r1]
            double r5 = (double) r0
            double r1 = (double) r2
            double r3 = r3 * r1
            double r5 = r5 / r3
            int r1 = (int) r5
            java.lang.String r0 = defpackage.ut2.g(r0)
            at2 r2 = r9.D
            r2.b(r1)
            at2 r1 = r9.D
            r1.c(r0)
            at2 r0 = r9.D
            r0.postInvalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m03.K():void");
    }

    public final void K0() {
        this.h0.sendEmptyMessage(15);
    }

    public final LatLng L() {
        if (Q0() == null) {
            return null;
        }
        return new LatLng(a43.a(r0.c()), a43.a(r0.a()));
    }

    public final yr2 M() {
        sr2 sr2VarQ0 = Q0();
        if (sr2VarQ0 == null) {
            return null;
        }
        yr2 yr2Var = new yr2();
        yr2Var.a = (int) sr2VarQ0.g();
        yr2Var.b = (int) sr2VarQ0.h();
        return yr2Var;
    }

    public final float N(float f2) {
        rs2.c cVar;
        rs2 rs2Var = this.b;
        if (rs2Var == null || (cVar = rs2Var.b) == null) {
            return f2;
        }
        if (f2 < cVar.i()) {
            f2 = this.b.b.i();
        }
        return f2 > ((float) this.b.b.a()) ? this.b.b.a() : f2;
    }

    public final void N0() {
        try {
            tn tnVar = this.p;
            if (tnVar != null) {
                c0(tnVar, this.q, null);
                this.p = null;
                this.q = 0L;
            }
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "handleUnHandleMessage");
        }
    }

    public final void O0() {
        View view = this.O;
        if (view == null || this.Q == null) {
            return;
        }
        ms2.a aVar = (ms2.a) view.getLayoutParams();
        if (aVar != null) {
            aVar.b = this.Q.o();
        }
        this.u.a();
    }

    public final void P0() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        Method[] methods = View.class.getMethods();
        int length = methods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = methods[i];
            if (method != null && method.getName().equals("setLayerType")) {
                break;
            } else {
                i++;
            }
        }
        if (method != null) {
            try {
                method.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(null)), null);
            } catch (Exception e2) {
                ut2.j(e2, "AMapDelegateImpGLSurfaceView", "setLayerType");
            }
        }
    }

    public final PointF Q(PointF pointF) {
        PointF pointF2 = new PointF();
        int width = getWidth();
        int height = getHeight();
        int i = width >> 1;
        float f2 = pointF.x - i;
        int i2 = height >> 1;
        double d2 = pointF.y - i2;
        double d3 = f2;
        double dAtan2 = Math.atan2(d2, d3);
        double dSqrt = Math.sqrt(Math.pow(d3, 2.0d) + Math.pow(d2, 2.0d));
        double d4 = dAtan2 - 0.0d;
        pointF2.x = (float) ((Math.cos(d4) * dSqrt) + i);
        pointF2.y = (float) ((dSqrt * Math.sin(d4)) + i2);
        return pointF2;
    }

    public final sr2 Q0() {
        rs2.c cVar;
        rs2 rs2Var = this.b;
        if (rs2Var == null || (cVar = rs2Var.b) == null) {
            return null;
        }
        return cVar.p();
    }

    public final LatLng R(LatLng latLng) {
        yr2 yr2Var = new yr2();
        c(latLng.a, latLng.b, yr2Var);
        yr2Var.b -= 60;
        or2 or2Var = new or2();
        T(yr2Var.a, yr2Var.b, or2Var);
        return new LatLng(or2Var.b, or2Var.a);
    }

    public final void R0() {
        g0(this.a);
        this.u.addView(this, 0, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void S(float f2, Point point, boolean z, long j) {
        if (this.c == null || this.b == null) {
            return;
        }
        float fB = B();
        float fN = ut2.n(fB + f2);
        if (fN - fB <= 0.0f) {
            return;
        }
        new yr2();
        yr2 yr2VarM = M();
        if (point == null || yr2VarM == null) {
            return;
        }
        yr2 yr2Var = new yr2();
        U(point.x, point.y, yr2Var);
        int i = yr2VarM.a - yr2Var.a;
        int i2 = yr2VarM.b - yr2Var.b;
        double d2 = i;
        double d3 = f2;
        int iPow = (int) ((d2 / Math.pow(2.0d, d3)) - d2);
        double d4 = i2;
        int iPow2 = (int) ((d4 / Math.pow(2.0d, d3)) - d4);
        int i3 = yr2Var.a + iPow;
        yr2VarM.a = i3;
        int i4 = yr2Var.b + iPow2;
        yr2VarM.b = i4;
        sr2 sr2VarL = ns2.l(new sr2(i4, i3, false));
        if (z) {
            this.c.m(fN, point.x, point.y, (int) j);
        } else {
            this.c.i(sr2VarL);
            u33.a().c();
        }
    }

    public final boolean S0() {
        es2 es2VarI;
        rs2 rs2Var = this.b;
        if (rs2Var == null || rs2Var.d == null || (es2VarI = a().d.i(a().d.k)) == null) {
            return false;
        }
        return es2VarI.c();
    }

    public final void T(int i, int i2, or2 or2Var) {
        PointF pointF = new PointF(i, i2);
        ns2 ns2Var = this.L;
        sr2 sr2VarC = ns2Var.c(pointF, ns2Var.n, ns2Var.p, ns2Var.m, ns2Var.q);
        double dA = a43.a(sr2VarC.c());
        double dA2 = a43.a(sr2VarC.a());
        or2Var.b = dA;
        or2Var.a = dA2;
    }

    public final void T0() {
        this.b.a();
        hs2 hs2Var = this.c;
        if (hs2Var != null) {
            hs2Var.I();
            this.c.J();
        }
        this.c = null;
        this.b = null;
    }

    public final void U(int i, int i2, yr2 yr2Var) {
        B();
        PointF pointF = new PointF(i, i2);
        ns2 ns2Var = this.L;
        sr2 sr2VarC = ns2Var.c(pointF, ns2Var.n, ns2Var.p, ns2Var.m, ns2Var.q);
        yr2Var.a = (int) sr2VarC.g();
        yr2Var.b = (int) sr2VarC.h();
    }

    public final void U0() {
        if (this.M) {
            this.M = false;
        }
        if (this.W) {
            this.W = false;
            v33 v33VarA = v33.a();
            v33VarA.g = true;
            this.s.a(v33VarA);
        }
        if (this.N) {
            this.N = false;
            v33 v33VarA2 = v33.a();
            v33VarA2.g = true;
            this.s.a(v33VarA2);
        }
        this.V = false;
        if (this.f != null) {
            this.f = null;
            this.g = null;
        }
    }

    public final void V(d81 d81Var, boolean z, long j) {
        int i;
        int i2;
        float fFloatValue;
        if (this.c == null) {
            return;
        }
        try {
            LatLngBounds latLngBounds = d81Var.i;
            if (latLngBounds != null && latLngBounds.c != null && latLngBounds.b != null) {
                if (d81Var.n == 0) {
                    d81Var.n = rs2.c.m();
                }
                if (d81Var.o == 0) {
                    d81Var.o = rs2.c.n();
                }
                LatLng latLng = latLngBounds.c;
                double d2 = latLng.a * 1000000.0d;
                LatLng latLng2 = latLngBounds.b;
                float f2 = (float) (d2 - (latLng2.a * 1000000.0d));
                float f3 = (float) ((latLng.b * 1000000.0d) - (latLng2.b * 1000000.0d));
                Pair pairD = this.c.d(f2 == 0.0f ? 1.0f : f2, f3 == 0.0f ? 1.0f : f3, d81Var.n, d81Var.o, d81Var.j + d81Var.k, d81Var.l + d81Var.m);
                if (pairD != null) {
                    fFloatValue = ((Float) pairD.first).floatValue();
                    ((Boolean) pairD.second).booleanValue();
                    yr2 yr2Var = new yr2();
                    LatLng latLng3 = latLngBounds.c;
                    c(latLng3.a, latLng3.b, yr2Var);
                    yr2 yr2Var2 = new yr2();
                    LatLng latLng4 = latLngBounds.b;
                    c(latLng4.a, latLng4.b, yr2Var2);
                    int iAbs = Math.abs(yr2Var.a - yr2Var2.a);
                    int iAbs2 = Math.abs(yr2Var2.b - yr2Var.b);
                    if (iAbs2 == 0) {
                        iAbs2 = 1;
                    }
                    if (iAbs == 0) {
                        iAbs = 1;
                    }
                    int iO = (int) O(B(), fFloatValue, iAbs);
                    int iO2 = (int) O(B(), fFloatValue, iAbs2);
                    LatLng latLng5 = latLngBounds.b;
                    i = (int) ((latLng5.a * 1000000.0d) + ((((d81Var.l - d81Var.m) + iO2) * r18) / (iO2 * 2)));
                    i2 = (int) ((latLng5.b * 1000000.0d) + ((((d81Var.k - d81Var.j) + iO) * r19) / (iO * 2)));
                } else {
                    LatLng latLng6 = latLngBounds.c;
                    double d3 = latLng6.a * 1000000.0d;
                    LatLng latLng7 = latLngBounds.b;
                    i = (int) ((d3 + (latLng7.a * 1000000.0d)) / 2.0d);
                    i2 = (int) (((latLng6.b * 1000000.0d) + (latLng7.b * 1000000.0d)) / 2.0d);
                    fFloatValue = -1.0f;
                }
                sr2 sr2Var = new sr2(i, i2);
                if (z) {
                    this.c.k(sr2Var, (int) j);
                } else {
                    this.c.i(sr2Var);
                }
                if (fFloatValue != -1.0f) {
                    this.c.b(fFloatValue);
                }
            }
        } catch (Exception e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "newLatLngBoundsWithSize");
        }
    }

    public final void W(vr2 vr2Var) {
        int i;
        int i2;
        a.b bVar;
        if (vr2Var == null) {
            return;
        }
        if (vr2Var.getTitle() == null && vr2Var.u() == null) {
            return;
        }
        m0();
        q81 q81Var = new q81(vr2Var);
        a.b bVar2 = this.P;
        if (bVar2 != null) {
            this.O = bVar2.k(q81Var);
        }
        try {
            if (this.S == null) {
                this.S = vs2.c(this.a, "infowindow_bg2d.9.png");
            }
        } catch (Exception e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "showInfoWindow");
        }
        if (this.O == null && (bVar = this.P) != null) {
            this.O = bVar.m(q81Var);
        }
        View view = this.O;
        if (view == null) {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setBackgroundDrawable(this.S);
            TextView textView = new TextView(this.a);
            textView.setText(vr2Var.getTitle());
            textView.setTextColor(-16777216);
            TextView textView2 = new TextView(this.a);
            textView2.setTextColor(-16777216);
            textView2.setText(vr2Var.u());
            linearLayout.setOrientation(1);
            linearLayout.addView(textView);
            linearLayout.addView(textView2);
            this.O = linearLayout;
        } else if (view.getBackground() == null) {
            this.O.setBackgroundDrawable(this.S);
        }
        ViewGroup.LayoutParams layoutParams = this.O.getLayoutParams();
        this.O.setDrawingCacheEnabled(true);
        this.O.setDrawingCacheQuality(0);
        or2 or2VarB = vr2Var.b();
        if (layoutParams != null) {
            int i3 = layoutParams.width;
            i2 = layoutParams.height;
            i = i3;
        } else {
            i = -2;
            i2 = -2;
        }
        ms2.a aVar = new ms2.a(i, i2, vr2Var.o(), (-((int) or2VarB.a)) + (vr2Var.getWidth() / 2), (-((int) or2VarB.b)) + 2, 81);
        this.Q = (qs2) vr2Var;
        ms2 ms2Var = this.u;
        if (ms2Var != null) {
            ms2Var.addView(this.O, aVar);
        }
    }

    public final void X(Context context) {
        z33.b = yu2.f(context);
        this.a = context;
        try {
            this.d0 = new r33(this.a, this);
            this.T = new ys2(this);
            setBackgroundColor(Color.rgb(222, 215, 214));
            w33.a().b(this);
            u33.a().b(this);
            this.H = new mz2(this);
            this.x = new c33(this);
            this.K = new t33(context);
            this.C = new jt2(this.a, this);
            this.b = new rs2(this.a, this, z33.j);
            this.C.d();
            rs2 rs2Var = this.b;
            this.L = rs2Var.g;
            this.c = new hs2(rs2Var);
            this.A = new nt2(this);
            this.t = new rt2(this.a, this.c, this);
            this.u = new ms2(this.a, this);
            this.v = new gs2(this.a, this);
            this.B = new qt2(this.a);
            this.D = new at2(this.a, this);
            this.F = new y33(this.a, this.s, this);
            this.G = new ls2(this.a, this);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            R0();
            this.u.addView(this.C, layoutParams);
            this.u.addView(this.B, layoutParams);
            this.u.addView(this.D, layoutParams);
            this.u.addView(this.G, new ms2.a(layoutParams));
            this.u.addView(this.t, new ms2.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 83));
            this.u.addView(this.v, new ms2.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 83));
            try {
                if (!e0().f()) {
                    this.v.setVisibility(8);
                }
            } catch (RemoteException e2) {
                ut2.j(e2, "AMapDelegateImpGLSurfaceView", "initEnviornment");
            }
            this.F.setVisibility(8);
            this.u.addView(this.F, new ms2.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 51));
            this.z = new us2(this, this.a);
            this.t.setId(s33.b);
            this.d0.setName("AuthThread");
            this.d0.start();
            if (this.c0 == null) {
                Timer timer = new Timer();
                this.c0 = timer;
                timer.schedule(this.e0, RetrofitCreator.Config.DEFAULT_TIMEOUT, 1000L);
            }
            this.E = new c23(this.a);
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "initEnviornment");
        }
    }

    public final void Y(MotionEvent motionEvent) {
        if (!this.V || this.g == null || this.f == null) {
            return;
        }
        int x = (int) motionEvent.getX();
        int y = (int) (motionEvent.getY() - 60.0f);
        or2 or2Var = new or2();
        T(x, y, or2Var);
        LatLng latLng = new LatLng(or2Var.b, or2Var.a);
        vr2 vr2Var = this.g;
        if (vr2Var == null || !vr2Var.n()) {
            return;
        }
        this.g.q(latLng);
    }

    public final void Z(boolean z) {
        if (S0() == z || this.b == null) {
            return;
        }
        if (!z) {
            a().d.h(a().d.k, false);
            a().d.h(a().d.j, true);
            a().b.h(false);
            return;
        }
        if (a().d.i(a().d.k) != null) {
            a().d.h(a().d.k, true);
            a().b.h(false);
            return;
        }
        es2 es2Var = new es2(this.L);
        es2Var.a = new kt2(this.b, es2Var);
        es2Var.m = new d();
        es2Var.d = a().d.k;
        es2Var.g = true;
        es2Var.b(true);
        es2Var.i = true;
        es2Var.e = z33.c;
        es2Var.f = z33.d;
        a().d.f(es2Var, this.a);
        a().d.h(a().d.k, true);
        a().b.h(false);
    }

    @Override // defpackage.tr2
    public final rs2 a() {
        return this.b;
    }

    public final boolean a0(Matrix matrix) {
        try {
            if (!this.A.e()) {
                return false;
            }
        } catch (RemoteException e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        this.r0.set(matrix);
        postInvalidate();
        return true;
    }

    @Override // defpackage.qm0
    public final void b(int i) {
        qt2 qt2Var = this.B;
        if (qt2Var != null) {
            qt2Var.a(i);
            this.B.postInvalidate();
            if (this.D.getVisibility() == 0) {
                this.D.postInvalidate();
            }
        }
    }

    public final void b0(tn tnVar, a.InterfaceC0000a interfaceC0000a) {
        if (tnVar == null) {
            return;
        }
        try {
            c0(tnVar, 250L, interfaceC0000a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // defpackage.tr2
    public final xs2 c() {
        rs2 rs2Var = this.b;
        if (rs2Var == null) {
            return null;
        }
        return rs2Var.a;
    }

    public final void c0(tn tnVar, long j, a.InterfaceC0000a interfaceC0000a) {
        if (tnVar == null) {
            return;
        }
        d81 d81VarA = tnVar.a();
        d81.a aVar = d81VarA.a;
        d81.a aVar2 = d81.a.newLatLngBounds;
        if (aVar == aVar2 && !ut2.k(getWidth(), getHeight())) {
            this.p = tnVar;
            this.q = j;
            return;
        }
        hs2 hs2Var = this.c;
        if (hs2Var == null) {
            return;
        }
        try {
            if (hs2Var.K()) {
                this.c.L();
            }
            if (this.I) {
                this.J = true;
            }
            d81.a aVar3 = d81VarA.a;
            if (aVar3 == d81.a.scrollBy) {
                H0();
                if (this.b != null && this.d) {
                    this.c.h((int) d81VarA.b, (int) d81VarA.c, (int) j);
                    postInvalidate();
                    return;
                }
                return;
            }
            if (aVar3 == d81.a.zoomIn) {
                this.c.n((int) j);
                return;
            }
            if (aVar3 == d81.a.zoomOut) {
                this.c.w((int) j);
                return;
            }
            if (aVar3 == d81.a.zoomTo) {
                this.c.c(d81VarA.d, (int) j);
                return;
            }
            if (aVar3 == d81.a.zoomBy) {
                float f2 = d81VarA.e;
                Point point = d81VarA.h;
                if (point == null) {
                    point = new Point(rs2.c.m() / 2, rs2.c.n() / 2);
                }
                S(f2, point, true, j);
                return;
            }
            if (aVar3 == d81.a.newCameraPosition) {
                CameraPosition cameraPosition = d81VarA.f;
                this.c.b(cameraPosition.b);
                LatLng latLng = cameraPosition.a;
                this.c.k(new sr2((int) (latLng.a * 1000000.0d), (int) (latLng.b * 1000000.0d)), (int) j);
                return;
            }
            if (aVar3 == d81.a.changeCenter) {
                LatLng latLng2 = d81VarA.f.a;
                this.c.k(new sr2((int) (latLng2.a * 1000000.0d), (int) (latLng2.b * 1000000.0d)), (int) j);
                return;
            }
            if (aVar3 != aVar2 && aVar3 != d81.a.newLatLngBoundsWithSize) {
                d81VarA.g = true;
                this.s.a((v33) d81VarA);
                return;
            }
            H0();
            V(d81VarA, true, j);
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "animateCameraWithDurationAndCallback");
        }
    }

    @Override // defpackage.qm0
    public final void clear() {
        try {
            m0();
            rs2 rs2Var = this.b;
            if (rs2Var == null) {
                return;
            }
            rs2Var.e.d();
            this.G.m();
            this.C.c();
            us2 us2Var = this.z;
            if (us2Var != null) {
                us2Var.a();
            }
            postInvalidate();
        } catch (Exception e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "clear");
            new StringBuilder("AMapDelegateImpGLSurfaceView clear erro").append(e2.getMessage());
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "clear");
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (!this.o0.computeScrollOffset() || !this.o0.isFinished()) {
            super.computeScroll();
            return;
        }
        int currX = this.o0.getCurrX() - this.p0;
        int currY = this.o0.getCurrY() - this.q0;
        this.p0 = this.o0.getCurrX();
        this.q0 = this.o0.getCurrY();
        rs2 rs2Var = this.b;
        rs2.d dVar = rs2Var.a;
        Point point = rs2Var.g.p;
        sr2 sr2VarA = dVar.a(point.x + currX, point.y + currY);
        if (!this.o0.isFinished()) {
            this.b.b.k(sr2VarA);
        } else {
            u33.a().c();
            this.b.b.h(false);
        }
    }

    @Override // defpackage.qm0
    public final void d() {
        rs2.b bVar;
        rs2 rs2Var = this.b;
        if (rs2Var != null && (bVar = rs2Var.c) != null) {
            bVar.d();
        }
        jt2 jt2Var = this.C;
        if (jt2Var != null) {
            jt2Var.e();
        }
    }

    public final PointF d0(PointF pointF) {
        PointF pointF2 = new PointF();
        int width = getWidth();
        int height = getHeight();
        int i = width >> 1;
        float f2 = pointF.x - i;
        int i2 = height >> 1;
        double d2 = pointF.y - i2;
        double d3 = f2;
        double dAtan2 = Math.atan2(d2, d3);
        double dSqrt = Math.sqrt(Math.pow(d3, 2.0d) + Math.pow(d2, 2.0d));
        double d4 = dAtan2 + 0.0d;
        pointF2.x = (float) ((Math.cos(d4) * dSqrt) + i);
        pointF2.y = (float) ((dSqrt * Math.sin(d4)) + i2);
        return pointF2;
    }

    @Override // defpackage.qm0
    public final void destroy() {
        try {
            Timer timer = this.c0;
            if (timer != null) {
                timer.cancel();
                this.c0 = null;
            }
            TimerTask timerTask = this.e0;
            if (timerTask != null) {
                timerTask.cancel();
                this.e0 = null;
            }
            Handler handler = this.g0;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Handler handler2 = this.h0;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            Thread thread = this.d0;
            if (thread != null) {
                thread.interrupt();
                this.d0 = null;
            }
            n31 n31Var = this.E;
            if (n31Var != null) {
                n31Var.a();
                this.E = null;
            }
            w33.a().d(this);
            ct2.a().b(this);
            u33.a().d(this);
            this.t.b();
            this.D.a();
            this.B.c();
            this.v.a();
            this.F.b();
            this.b.e.h();
            this.G.s();
            Drawable drawable = this.S;
            if (drawable != null) {
                drawable.setCallback(null);
            }
            this.u.removeAllViews();
            m0();
            jt2 jt2Var = this.C;
            if (jt2Var != null) {
                jt2Var.g();
            }
            rs2 rs2Var = this.b;
            if (rs2Var != null) {
                rs2Var.c.b();
                T0();
            }
            this.E = null;
            this.a0 = null;
            z33.h = null;
            z33.g = null;
            mw2.k();
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "destroy");
        }
    }

    @Override // defpackage.qm0
    public final void e() {
        postInvalidate();
        this.u.postInvalidate();
    }

    public final cs2 e0() {
        return this.A;
    }

    @Override // defpackage.qm0
    public final q81 f(MarkerOptions markerOptions) {
        if (markerOptions == null) {
            return null;
        }
        try {
            qs2 qs2Var = new qs2(markerOptions, this.G);
            this.G.e(qs2Var);
            postInvalidate();
            return new q81(qs2Var);
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "addMarker");
            return null;
        }
    }

    public final void f0(int i, int i2) {
        if (this.j0 == null) {
            return;
        }
        this.z0 = i;
        this.A0 = i2;
        I();
    }

    @Override // defpackage.qm0
    public final float g() {
        rs2.c cVar;
        rs2 rs2Var = this.b;
        return (rs2Var == null || (cVar = rs2Var.b) == null) ? z33.d : cVar.i();
    }

    public final void g0(Context context) {
        this.j0 = null;
        this.k0 = new GestureDetector(context, this);
        this.l0 = ts2.a(this);
        this.o0 = new Scroller(context);
        new DisplayMetrics();
        DisplayMetrics displayMetrics = context.getApplicationContext().getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.w0 = i;
        int i2 = displayMetrics.heightPixels;
        this.x0 = i2;
        this.p0 = i / 2;
        this.q0 = i2 / 2;
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void getMapScreenShot(a.i iVar) {
        this.U = true;
    }

    @Override // defpackage.qm0
    public final View getView() {
        return this.u;
    }

    @Override // defpackage.qm0
    public final void h(boolean z) {
    }

    @Override // defpackage.qm0
    public final void i(tn tnVar) {
        if (tnVar == null) {
            return;
        }
        this.H.a(tnVar.a());
    }

    public final boolean i0(float f2) {
        try {
            if (!this.A.e()) {
                return false;
            }
        } catch (RemoteException e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        n0(f2);
        return false;
    }

    @Override // defpackage.qm0
    public final void j(a.b bVar) {
        this.P = bVar;
    }

    public final boolean j0(vr2 vr2Var) {
        qs2 qs2Var = this.Q;
        if (qs2Var == null || this.O == null || vr2Var == null) {
            return false;
        }
        return qs2Var.getId().equals(vr2Var.getId());
    }

    @Override // defpackage.qm0
    public final void k(boolean z) {
        if (z) {
            this.t.setVisibility(0);
        } else {
            this.t.setVisibility(8);
        }
    }

    public final boolean k0(MotionEvent motionEvent) {
        boolean zH = false;
        try {
            zH = this.l0.h(motionEvent, getWidth(), getHeight());
            if (!zH) {
                zH = this.k0.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1 && this.W) {
                u33.a().c();
            }
            if (motionEvent.getAction() == 2) {
                Y(motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                U0();
            }
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "handleTouch");
        }
        return zH;
    }

    @Override // ts2.b
    public final boolean l() {
        try {
            if (!this.A.e()) {
                return false;
            }
        } catch (RemoteException e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "startScale");
        }
        try {
            if (!e0().e()) {
                return false;
            }
        } catch (RemoteException e3) {
            ut2.j(e3, "AMapDelegateImpGLSurfaceView", "startScale");
        }
        rs2 rs2Var = this.b;
        if (rs2Var != null && rs2Var.d != null) {
            rs2Var.c(this.e);
            this.b.d.e(true);
            this.b.d.e = true;
        }
        this.t0 = true;
        return true;
    }

    @Override // defpackage.qm0
    public final boolean m() {
        return this.y;
    }

    public final void m0() {
        View view = this.O;
        if (view != null) {
            view.clearFocus();
            this.O.destroyDrawingCache();
            ms2 ms2Var = this.u;
            if (ms2Var != null) {
                ms2Var.removeView(this.O);
            }
            Drawable background = this.O.getBackground();
            if (background != null) {
                background.setCallback(null);
            }
            this.O = null;
        }
        this.Q = null;
    }

    @Override // ts2.b
    public final boolean n() {
        this.t0 = false;
        try {
            if (!this.A.e()) {
                return false;
            }
        } catch (RemoteException e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "endScale");
        }
        u33.a().c();
        return true;
    }

    public final void n0(float f2) {
        this.s0 = f2;
    }

    @Override // defpackage.qm0
    public final Handler o() {
        return this.h0;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        rs2.c cVar;
        try {
            if (!this.A.e()) {
                return true;
            }
        } catch (RemoteException e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "onDoubleTap");
        }
        if (this.j) {
            if (this.A.j()) {
                this.c.G();
            } else {
                this.c.o((int) motionEvent.getX(), (int) motionEvent.getY());
            }
        }
        if (this.B0 > 1) {
            return true;
        }
        this.C0 = true;
        rs2 rs2Var = this.b;
        if (rs2Var != null && (cVar = rs2Var.b) != null) {
            this.t.c(cVar.o() + 1.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.W = false;
        if (!this.C0 && !this.K.b()) {
            this.K.d();
        }
        this.C0 = false;
        this.B0 = 0;
        Point point = this.j0;
        if (point == null) {
            this.j0 = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            return true;
        }
        point.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        rs2.a aVar;
        rs2.c cVar;
        try {
            Paint paintH = H();
            canvas.drawColor(V0());
            int width = getWidth();
            int height = getHeight();
            int i = width > height ? width : height;
            float left = getLeft();
            float top2 = getTop();
            for (int i2 = 0; i2 < i; i2 += 256) {
                float f2 = i2;
                canvas.drawLine(left, f2, left + getWidth(), f2, paintH);
                canvas.drawLine(f2, top2, f2, top2 + getHeight(), paintH);
            }
            if (this.U) {
                setDrawingCacheEnabled(true);
                buildDrawingCache();
                Bitmap drawingCache = getDrawingCache();
                Message messageObtainMessage = this.h0.obtainMessage();
                messageObtainMessage.what = 16;
                messageObtainMessage.obj = drawingCache;
                this.h0.sendMessage(messageObtainMessage);
                this.U = false;
            }
            rs2 rs2Var = this.b;
            if (rs2Var != null && (cVar = rs2Var.b) != null) {
                cVar.e(getWidth(), getHeight());
            }
            rs2 rs2Var2 = this.b;
            if (rs2Var2 != null && (aVar = rs2Var2.d) != null) {
                aVar.d(canvas, this.r0, this.u0, this.v0);
            }
            if (!this.K.b()) {
                this.h0.sendEmptyMessage(13);
            }
            if (this.b0) {
                return;
            }
            this.h0.sendEmptyMessage(11);
            this.b0 = true;
        } catch (Throwable th) {
            ut2.j(th, "AMapDelegateImpGLSurfaceView", "onDraw");
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (!this.l0.j && motionEvent.getEventTime() - this.l0.n >= 30) {
            postInvalidate();
            this.W = false;
            try {
                if (!this.A.l()) {
                    return true;
                }
            } catch (RemoteException e2) {
                ut2.j(e2, "AMapDelegateImpGLSurfaceView", "onFling");
            }
            int i = this.w0;
            int i2 = this.x0;
            this.o0.fling(this.p0, this.q0, (((int) (-f2)) * 3) / 5, (((int) (-f3)) * 3) / 5, -i, i, -i2, i2);
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.b == null) {
            return true;
        }
        return this.d && this.c.onKey(this, i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.b == null) {
            return true;
        }
        return this.d && this.c.onKey(this, i, keyEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        try {
            this.W = false;
            vr2 vr2VarA = this.G.a(motionEvent);
            this.g = vr2VarA;
            if (vr2VarA == null) {
                return;
            }
            this.f = new q81(vr2VarA);
            vr2 vr2Var = this.g;
            if (vr2Var == null || !vr2Var.n()) {
                return;
            }
            this.g.q(R(this.g.o()));
            this.G.n(this.g);
            this.V = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // defpackage.qm0
    public final void onResume() {
        rs2.b bVar;
        rs2 rs2Var = this.b;
        if (rs2Var != null && (bVar = rs2Var.c) != null) {
            bVar.c();
        }
        jt2 jt2Var = this.C;
        if (jt2Var != null) {
            jt2Var.f();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return super.onSaveInstanceState();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (!this.l0.j && motionEvent2.getEventTime() - this.l0.n >= 30) {
            try {
                if (!this.A.l()) {
                    this.W = false;
                    return true;
                }
            } catch (RemoteException e2) {
                ut2.j(e2, "AMapDelegateImpGLSurfaceView", "onScroll");
            }
            if (this.B0 > 1) {
                this.W = false;
                return true;
            }
            this.W = true;
            f0((int) motionEvent2.getX(), (int) motionEvent2.getY());
            postInvalidate();
            H0();
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        LatLng latLngO;
        if (this.c == null || this.b == null) {
            return false;
        }
        Iterator it = this.m0.iterator();
        while (it.hasNext()) {
            ((GestureDetector.OnGestureListener) it.next()).onSingleTapUp(motionEvent);
        }
        this.W = false;
        if (this.M) {
            this.M = false;
            return true;
        }
        try {
            if (this.O != null) {
                ls2.g(new Rect(this.O.getLeft(), this.O.getTop(), this.O.getRight(), this.O.getBottom()), (int) motionEvent.getX(), (int) motionEvent.getY());
            }
            if (!this.G.l(motionEvent)) {
                if (this.a0 != null) {
                    or2 or2Var = new or2();
                    T((int) motionEvent.getX(), (int) motionEvent.getY(), or2Var);
                    this.a0.a(new LatLng(or2Var.b, or2Var.a));
                }
                return true;
            }
            vr2 vr2VarQ = this.G.q();
            if (vr2VarQ != null && vr2VarQ.isVisible()) {
                q81 q81Var = new q81(vr2VarQ);
                a.k kVar = this.R;
                if (kVar != null) {
                    if (kVar.j(q81Var) || this.G.h() <= 0) {
                        this.G.n(vr2VarQ);
                        return true;
                    }
                    try {
                        if (this.G.q() != null && !vr2VarQ.k() && (latLngO = vr2VarQ.o()) != null) {
                            this.c.i(ut2.c(latLngO));
                            u33.a().c();
                        }
                    } catch (Throwable th) {
                        ut2.j(th, "AMapDelegateImpGLSurfaceView", "onSingleTapConfirmed");
                    }
                }
                W(vr2VarQ);
                this.G.n(vr2VarQ);
            }
            return true;
        } catch (Throwable th2) {
            ut2.j(th2, "AMapDelegateImpGLSurfaceView", "onSingleTapConfirmed");
            return true;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b.g.i(new Point(i / 2, i2 / 2));
        this.b.b.e(i, i2);
        if (this.c.a() != 0.0f && this.c.r() != 0.0f) {
            hs2 hs2Var = this.c;
            hs2Var.f(hs2Var.a(), this.c.r());
            this.c.y();
            this.c.E();
        }
        O0();
        try {
            postDelayed(new e(), 20L);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!z33.r || this.b == null) {
            return true;
        }
        if (!this.d) {
            return false;
        }
        k0(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // defpackage.qm0
    public final CameraPosition p() {
        LatLng latLngL = L();
        if (latLngL == null) {
            return null;
        }
        return CameraPosition.b().c(latLngL).e(B()).b();
    }

    public final Point p0() {
        return this.B.d();
    }

    @Override // ts2.b
    public final boolean q(float f2, float f3) {
        hs2 hs2Var = this.c;
        if (hs2Var != null) {
            hs2Var.I();
        }
        if (this.t0) {
            this.u0 += f2;
            this.v0 += f3;
        }
        postInvalidate();
        return this.t0;
    }

    @Override // defpackage.qm0
    public final void r(boolean z) {
        if (z) {
            this.F.setVisibility(0);
        } else {
            this.F.setVisibility(8);
        }
    }

    public final void r0(float f2) {
        try {
            if (!this.A.e()) {
                return;
            }
        } catch (RemoteException e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "doScale");
        }
        rs2 rs2Var = this.b;
        if (rs2Var == null || rs2Var.b == null) {
            return;
        }
        this.B0 = 2;
        int iM = rs2.c.m() / 2;
        int iN = rs2.c.n() / 2;
        float fN = N((float) (this.b.b.o() + (Math.log(f2) / Math.log(2.0d))));
        if (fN != this.b.b.o()) {
            float[] fArr = this.n;
            float f3 = fArr[1];
            fArr[0] = f3;
            fArr[1] = fN;
            if (f3 != fN) {
                sr2 sr2VarA = this.b.a.a(iM, iN);
                this.b.b.c(fN);
                this.b.b.f(sr2VarA);
                K();
            }
        }
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void removecache(a.c cVar) {
        if (this.f0 != null) {
            try {
                f fVar = new f(this.a, cVar);
                this.f0.removeCallbacks(fVar);
                this.f0.post(fVar);
            } catch (Throwable th) {
                mw2.o(th, "AMapDelegateImpGLSurfaceView", "removecache");
                th.printStackTrace();
            }
        }
    }

    @Override // defpackage.qm0
    public final void s(Location location) {
        if (location == null) {
            return;
        }
        try {
            if (m() && this.E != null) {
                if (this.z == null) {
                    this.z = new us2(this, this.a);
                }
                if (this.z != null && location.getLongitude() != 0.0d && location.getLatitude() != 0.0d) {
                    this.z.c(location);
                }
                this.w = new Location(location);
                return;
            }
            us2 us2Var = this.z;
            if (us2Var != null) {
                us2Var.a();
            }
            this.z = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public final void setClickable(boolean z) {
        this.d = z;
        super.setClickable(z);
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnCameraChangeListener(a.d dVar) throws RemoteException {
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnInfoWindowClickListener(a.e eVar) throws RemoteException {
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnMapClickListener(a.f fVar) throws RemoteException {
        this.a0 = fVar;
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnMapLongClickListener(a.h hVar) throws RemoteException {
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnMapTouchListener(a.j jVar) throws RemoteException {
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnMaploadedListener(a.g gVar) throws RemoteException {
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnMarkerClickListener(a.k kVar) throws RemoteException {
        this.R = kVar;
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnMarkerDragListener(a.l lVar) throws RemoteException {
    }

    @Override // defpackage.tr2, defpackage.qm0
    public final void setOnMyLocationChangeListener(a.m mVar) throws RemoteException {
    }

    @Override // defpackage.qm0
    public final void t(int i) {
        if (i == 2) {
            this.m = 2;
            Z(true);
            this.B.b(true);
        } else {
            this.m = 1;
            Z(false);
            this.B.b(false);
        }
        postInvalidate();
    }

    public final boolean t0() {
        return this.e;
    }

    @Override // defpackage.qm0
    public final void u(boolean z) {
        if (z) {
            this.v.setVisibility(0);
        } else {
            this.v.setVisibility(8);
        }
    }

    public final hs2 u0() {
        return this.c;
    }

    @Override // defpackage.qm0
    public final void v(tn tnVar) {
        if (tnVar == null) {
            return;
        }
        b0(tnVar, null);
    }

    @Override // defpackage.qm0
    public final boolean w(String str) {
        rs2 rs2Var = this.b;
        if (rs2Var == null) {
            return false;
        }
        try {
            return rs2Var.e.i(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final oq1 w0() {
        return new oq1(this.T);
    }

    @Override // ts2.b
    public final boolean x(float f2) {
        rs2.a aVar;
        try {
            if (!this.A.e()) {
                return false;
            }
        } catch (RemoteException e2) {
            ut2.j(e2, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        rs2 rs2Var = this.b;
        if (rs2Var != null && (aVar = rs2Var.d) != null) {
            aVar.e = false;
        }
        H0();
        r0(f2);
        this.t0 = false;
        postInvalidateDelayed(8L);
        this.b.c(true);
        return true;
    }

    public final int x0() {
        rs2 rs2Var = this.b;
        if (rs2Var == null || rs2Var.b == null) {
            return 0;
        }
        return rs2.c.n();
    }

    @Override // defpackage.qm0
    public final gi2 y() {
        return new gi2(this.A);
    }

    public final int y0() {
        rs2 rs2Var = this.b;
        if (rs2Var == null || rs2Var.b == null) {
            return 0;
        }
        return rs2.c.m();
    }

    @Override // w33.a
    public final void z() {
    }

    @Override // defpackage.tr2
    public final void c(double d2, double d3, yr2 yr2Var) {
        if (this.L == null) {
            return;
        }
        B();
        sr2 sr2Var = new sr2((int) a43.b(d2), (int) a43.b(d3));
        ns2 ns2Var = this.L;
        PointF pointFF = ns2Var.f(sr2Var, ns2Var.n, ns2Var.p, ns2Var.m);
        if (yr2Var != null) {
            yr2Var.a = (int) pointFF.x;
            yr2Var.b = (int) pointFF.y;
        }
    }
}
