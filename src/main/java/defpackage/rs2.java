package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class rs2 {
    public static double h = 0.6499999761581421d;
    public d a;
    public c b;
    public b c;
    public a d;
    public rr2 e;
    public m03 f;
    public ns2 g;

    public class a {
        public boolean a;
        public boolean b;
        public dt2 c;
        public boolean d;
        public boolean e;
        public String f;
        public Context g;
        public int h;
        public int i;
        public String j;
        public String k;
        public String l;
        public String m;
        public boolean n;

        /* renamed from: rs2$a$a, reason: collision with other inner class name */
        public class C0107a implements ot2 {
            public C0107a() {
            }

            @Override // defpackage.ot2
            public final String a(int i, int i2, int i3) {
                String str = z33.h;
                if (str != null && !str.equals("")) {
                    return String.format(Locale.US, z33.h, Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
                }
                ps2.a();
                return String.format(Locale.US, ps2.b(), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2), a.this.f);
            }
        }

        public /* synthetic */ a(rs2 rs2Var, Context context, byte b) {
            this(context);
        }

        public final void a() {
            dt2 dt2Var = rs2.this.d.c;
            if (dt2Var == null) {
                return;
            }
            Iterator it = dt2Var.iterator();
            while (it.hasNext()) {
                es2 es2Var = (es2) it.next();
                if (es2Var != null) {
                    es2Var.d();
                }
            }
            rs2.this.d.c.clear();
            rs2.this.d.c = null;
        }

        public final void b(Context context, String str) {
            if (this.c == null) {
                this.c = new dt2();
            }
            String str2 = z33.g;
            if (str2 != null && !str2.equals("")) {
                this.j = z33.g;
            } else if (str.equals("zh_cn")) {
                this.j = "GridMapV3";
            } else if (str.equals("en")) {
                this.j = "GridMapEnV3";
            }
            es2 es2Var = new es2(rs2.this.g);
            es2Var.m = new C0107a();
            String str3 = z33.h;
            if (str3 == null || str3.equals("")) {
                es2Var.k = true;
            } else {
                es2Var.k = false;
            }
            es2Var.d = this.j;
            es2Var.g = true;
            es2Var.i = true;
            es2Var.e = z33.c;
            es2Var.f = z33.d;
            es2Var.a = new kt2(rs2.this, es2Var);
            es2Var.b(true);
            f(es2Var, context);
        }

        public final void c(Canvas canvas) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                es2 es2Var = (es2) this.c.get(i);
                if (es2Var != null && es2Var.c()) {
                    es2Var.a(canvas);
                }
            }
        }

        public final void d(Canvas canvas, Matrix matrix, float f, float f2) {
            try {
                if (this.a) {
                    canvas.save();
                    canvas.translate(f, f2);
                    canvas.concat(matrix);
                    c(canvas);
                    if (rs2.this.f.C.b()) {
                        k(canvas);
                    }
                    rs2.this.f.C.a(canvas);
                    canvas.restore();
                    if (!rs2.this.f.C.b()) {
                        k(canvas);
                    }
                    if (!this.d && !this.e) {
                        e(false);
                        rs2.this.b.a.a0(new Matrix());
                        rs2.this.b.a.i0(1.0f);
                        rs2.this.b.a.E0();
                    }
                } else {
                    c(canvas);
                    rs2.this.f.C.a(canvas);
                    k(canvas);
                }
                n(canvas);
            } catch (Throwable th) {
                ut2.j(th, "Mediator", "draw");
            }
        }

        public final void e(boolean z) {
            this.a = z;
        }

        public final boolean f(es2 es2Var, Context context) {
            boolean zAdd = false;
            if (es2Var == null || es2Var.d.equals("") || p(es2Var.d)) {
                return false;
            }
            es2Var.r = new dt2();
            es2Var.p = new ss2(this.h, this.i, es2Var.j, es2Var.l, es2Var);
            qr2 qr2Var = new qr2(context, rs2.this.b.a.r, es2Var);
            es2Var.q = qr2Var;
            qr2Var.d(es2Var.p);
            int size = this.c.size();
            if (es2Var.g && size != 0) {
                int i = size - 1;
                while (true) {
                    if (i >= 0) {
                        es2 es2Var2 = (es2) this.c.get(i);
                        if (es2Var2 != null && es2Var2.g) {
                            this.c.add(i, es2Var);
                            break;
                        }
                        i--;
                    } else {
                        break;
                    }
                }
            } else {
                zAdd = this.c.add(es2Var);
            }
            m();
            if (es2Var.c()) {
                h(es2Var.d, true);
            }
            return zAdd;
        }

        public final boolean h(String str, boolean z) {
            if (str.equals("")) {
                return false;
            }
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                es2 es2Var = (es2) this.c.get(i);
                if (es2Var != null && es2Var.d.equals(str)) {
                    es2Var.b(z);
                    if (!es2Var.g) {
                        return true;
                    }
                    if (z) {
                        int i2 = es2Var.e;
                        if (i2 > es2Var.f) {
                            rs2.this.b.d(i2);
                            rs2.this.b.j(es2Var.f);
                        }
                        o(str);
                        rs2.this.b.h(false);
                        return true;
                    }
                }
            }
            return false;
        }

        public final es2 i(String str) {
            dt2 dt2Var;
            if (!str.equals("") && (dt2Var = this.c) != null && dt2Var.size() != 0) {
                int size = this.c.size();
                for (int i = 0; i < size; i++) {
                    es2 es2Var = (es2) this.c.get(i);
                    if (es2Var != null && es2Var.d.equals(str)) {
                        return es2Var;
                    }
                }
            }
            return null;
        }

        public final void j() {
            c cVar = rs2.this.b;
            if (cVar == null || cVar.a == null) {
                return;
            }
            rs2.this.b.a.postInvalidate();
        }

        public final void k(Canvas canvas) {
            if (this.b) {
                rs2.this.e.f(canvas);
            }
        }

        public final void l(boolean z) {
            this.b = z;
        }

        public final void m() {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                es2 es2Var = (es2) this.c.get(i);
                if (es2Var != null) {
                    es2Var.n = i;
                }
            }
        }

        public final void n(Canvas canvas) {
            rs2.this.f.G.f(canvas);
        }

        public final void o(String str) {
            if (str.equals("")) {
                return;
            }
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                es2 es2Var = (es2) this.c.get(i);
                if (es2Var != null && !es2Var.d.equals(str) && es2Var.g && es2Var.c()) {
                    es2Var.b(false);
                }
            }
        }

        public final boolean p(String str) {
            dt2 dt2Var = this.c;
            if (dt2Var == null) {
                return false;
            }
            int size = dt2Var.size();
            for (int i = 0; i < size; i++) {
                es2 es2Var = (es2) this.c.get(i);
                if (es2Var != null && es2Var.d.equals(str)) {
                    return true;
                }
            }
            return false;
        }

        public a(Context context) {
            this.a = false;
            this.b = true;
            this.c = null;
            this.d = false;
            this.e = false;
            this.f = "zh_cn";
            this.h = 0;
            this.i = 0;
            this.k = "SatelliteMap3";
            this.l = "GridTmc3";
            this.m = "SateliteTmc3";
            this.n = false;
            if (context == null) {
                return;
            }
            this.g = context;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = rs2.this.g.a;
            int i3 = (i / i2) + 3;
            int i4 = (displayMetrics.heightPixels / i2) + 3;
            int i5 = (i3 * i4) + i3 + i4;
            this.h = i5;
            int i6 = (i5 / 8) + 1;
            this.i = i6;
            if (i6 == 0) {
                this.i = 1;
            } else if (i6 > 5) {
                this.i = 5;
            }
            b(context, "zh_cn");
        }
    }

    public class b {
        public boolean a = false;
        public int b = 0;

        public b() {
            e();
        }

        public final void a() {
            dt2 dt2Var;
            if (rs2.this.d.n) {
                rs2.this.d.j();
            }
            int i = this.b + 1;
            this.b = i;
            if (i < 20 || i % 20 != 0 || (dt2Var = rs2.this.d.c) == null || dt2Var.size() == 0) {
                return;
            }
            int size = rs2.this.d.c.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((es2) rs2.this.d.c.get(i2)).a.q();
            }
        }

        public final void b() {
            rs2 rs2Var = rs2.this;
            rs2Var.b.c = false;
            dt2 dt2Var = rs2Var.d.c;
            if (dt2Var == null || dt2Var.size() == 0) {
                return;
            }
            int size = rs2.this.d.c.size();
            for (int i = 0; i < size; i++) {
                ((es2) rs2.this.d.c.get(i)).a.g();
            }
        }

        public final void c() {
            dt2 dt2Var = rs2.this.d.c;
            if (dt2Var == null || dt2Var.size() == 0) {
                return;
            }
            try {
                int size = rs2.this.d.c.size();
                for (int i = 0; i < size; i++) {
                    ((es2) rs2.this.d.c.get(i)).a.j();
                }
            } catch (Throwable unused) {
            }
        }

        public final void d() {
            kt2 kt2Var;
            dt2 dt2Var = rs2.this.d.c;
            if (dt2Var == null || dt2Var.size() == 0) {
                return;
            }
            int size = rs2.this.d.c.size();
            for (int i = 0; i < size; i++) {
                es2 es2Var = (es2) rs2.this.d.c.get(i);
                if (es2Var != null && (kt2Var = es2Var.a) != null) {
                    kt2Var.b();
                }
            }
        }

        public final void e() {
            dt2 dt2Var = rs2.this.d.c;
            if (dt2Var == null || dt2Var.size() == 0) {
                return;
            }
            int size = rs2.this.d.c.size();
            for (int i = 0; i < size; i++) {
                rs2.this.d.c.get(i);
            }
        }
    }

    public class c {
        public m03 a;
        public ArrayList b;
        public boolean c;

        public /* synthetic */ c(rs2 rs2Var, m03 m03Var, byte b) {
            this(m03Var);
        }

        public static int m() {
            return z33.n;
        }

        public static int n() {
            return z33.o;
        }

        public final int a() {
            try {
                return rs2.this.g.k;
            } catch (Throwable th) {
                ut2.j(th, "Mediator", "getMaxZoomLevel");
                return 0;
            }
        }

        public final void c(float f) {
            double d;
            rs2 rs2Var = rs2.this;
            ns2 ns2Var = rs2Var.g;
            if (f != ns2Var.l) {
                ns2Var.l = f;
                double d2 = ns2Var.f / (1 << r2);
                float f2 = f - ((int) f);
                double d3 = f2;
                if (d3 < rs2.h) {
                    int i = ns2Var.b;
                    int i2 = (int) (i * ((d3 * 0.4d) + 1.0d));
                    ns2Var.a = i2;
                    d = d2 / (i2 / i);
                } else {
                    int i3 = ns2Var.b;
                    int i4 = (int) (i3 / (2.0f / (2.0f - ((1.0f - f2) * 0.4f))));
                    ns2Var.a = i4;
                    d = (d2 / 2.0d) / (i4 / i3);
                }
                ns2Var.m = d;
                m03 m03Var = rs2Var.f;
                m03Var.n[1] = f;
                m03Var.t.c(f);
            }
            h(false);
        }

        public final void d(int i) {
            if (i <= 0) {
                return;
            }
            try {
                rs2.this.g.k = i;
                z33.b(i);
            } catch (Throwable th) {
                ut2.j(th, "Mediator", "setMaxZoomLevel");
            }
        }

        public final void e(int i, int i2) {
            if (i == z33.n && i2 == z33.o) {
                return;
            }
            z33.n = i;
            z33.o = i2;
            h(false);
        }

        public final void f(sr2 sr2Var) {
            if (sr2Var == null) {
                return;
            }
            if (z33.s) {
                rs2.this.g.n = ns2.b(sr2Var);
            }
            h(false);
        }

        public final void g(pt2 pt2Var) {
            this.b.add(pt2Var);
        }

        public final void h(boolean z) {
            jt2 jt2Var;
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((pt2) it.next()).a(z);
            }
            m03 m03Var = rs2.this.f;
            if (m03Var == null || (jt2Var = m03Var.C) == null) {
                return;
            }
            jt2Var.d();
            rs2.this.f.postInvalidate();
        }

        public final int i() {
            try {
                return rs2.this.g.j;
            } catch (Throwable th) {
                ut2.j(th, "Mediator", "getMinZoomLevel");
                return 0;
            }
        }

        public final void j(int i) {
            if (i <= 0) {
                return;
            }
            try {
                rs2.this.g.j = i;
                z33.d(i);
            } catch (Throwable th) {
                ut2.j(th, "Mediator", "setMinZoomLevel");
            }
        }

        public final void k(sr2 sr2Var) {
            sr2 sr2VarP = rs2.this.b.p();
            if (sr2Var == null || sr2Var.equals(sr2VarP)) {
                return;
            }
            if (z33.s) {
                rs2.this.g.n = ns2.b(sr2Var);
            }
            h(true);
        }

        public final void l(pt2 pt2Var) {
            this.b.remove(pt2Var);
        }

        public final float o() {
            try {
                return rs2.this.g.l;
            } catch (Throwable th) {
                ut2.j(th, "Mediator", "getZoomLevel");
                return 0.0f;
            }
        }

        public final sr2 p() {
            sr2 sr2VarL = ns2.l(rs2.this.g.n);
            rs2 rs2Var = rs2.this;
            b bVar = rs2Var.c;
            return (bVar == null || !bVar.a) ? sr2VarL : rs2Var.g.o;
        }

        public final m03 q() {
            return this.a;
        }

        public c(m03 m03Var) {
            this.c = true;
            this.a = m03Var;
            this.b = new ArrayList();
        }
    }

    public class d implements xs2 {
        public float a = 0.0f;
        public HashMap b = new HashMap();

        public d() {
        }

        @Override // defpackage.xs2
        public final sr2 a(int i, int i2) {
            PointF pointF = new PointF(i, i2);
            ns2 ns2Var = rs2.this.g;
            return ns2Var.c(pointF, ns2Var.n, ns2Var.p, ns2Var.m, ns2Var.q);
        }

        @Override // defpackage.xs2
        public final Point b(sr2 sr2Var, Point point) {
            boolean zE;
            int i;
            int i2;
            if (sr2Var == null) {
                return null;
            }
            ns2 ns2Var = rs2.this.g;
            PointF pointFF = ns2Var.f(sr2Var, ns2Var.n, ns2Var.p, ns2Var.m);
            ts2 ts2VarA0 = rs2.this.b.a.A0();
            Point point2 = rs2.this.b.a.a().g.p;
            if (ts2VarA0.l) {
                try {
                    zE = rs2.this.f.A.e();
                } catch (RemoteException e) {
                    e.printStackTrace();
                    zE = true;
                }
                if (ts2VarA0.k && zE) {
                    float f = ts2.o;
                    float f2 = (int) pointFF.x;
                    PointF pointF = ts2VarA0.f;
                    float f3 = pointF.x;
                    PointF pointF2 = ts2VarA0.g;
                    float f4 = ((f2 - f3) * f) + f3 + (pointF2.x - f3);
                    float f5 = (int) pointFF.y;
                    float f6 = pointF.y;
                    float f7 = (f * (f5 - f6)) + f6 + (pointF2.y - f6);
                    i2 = (int) f4;
                    i = (int) f7;
                    if (f4 >= i2 + 0.5d) {
                        i2++;
                    }
                    if (f7 >= i + 0.5d) {
                        i++;
                    }
                } else {
                    int i3 = (int) pointFF.x;
                    i = (int) pointFF.y;
                    i2 = i3;
                }
            } else {
                float f8 = rs2.this.g.c;
                int i4 = (int) pointFF.x;
                float f9 = ((i4 - r5) * f8) + point2.x;
                int i5 = (int) pointFF.y;
                float f10 = (f8 * (i5 - r1)) + point2.y;
                i2 = (int) f9;
                int i6 = (int) f10;
                if (f9 >= i2 + 0.5d) {
                    i2++;
                }
                i = ((double) f10) >= ((double) i6) + 0.5d ? i6 + 1 : i6;
            }
            Point point3 = new Point(i2, i);
            if (point != null) {
                point.x = point3.x;
                point.y = point3.y;
            }
            return point3;
        }

        public final float c(float f) {
            float fO = rs2.this.b.o();
            if (this.b.size() > 30 || fO != this.a) {
                this.a = fO;
                this.b.clear();
            }
            if (!this.b.containsKey(Float.valueOf(f))) {
                float fA = rs2.this.g.a(a(0, 0), a(0, 100));
                if (fA <= 0.0f) {
                    return 0.0f;
                }
                this.b.put(Float.valueOf(f), Float.valueOf((f / fA) * 100.0f));
            }
            return ((Float) this.b.get(Float.valueOf(f))).floatValue();
        }

        public final int d(int i, int i2, int i3) {
            return e(i, i2, i3, false);
        }

        public final int e(int i, int i2, int i3, boolean z) {
            if (i <= 0) {
                i = c.m();
            }
            if (i2 <= 0) {
                i2 = c.n();
            }
            sr2 sr2VarA = a(i3, i2 - i3);
            sr2 sr2VarA2 = a(i - i3, i3);
            return z ? Math.abs(sr2VarA.a() - sr2VarA2.a()) : Math.abs(sr2VarA.c() - sr2VarA2.c());
        }

        public final int f(int i, int i2, int i3) {
            return e(i, i2, i3, true);
        }
    }

    public rs2(Context context, m03 m03Var, int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException, ParseException {
        this.g = null;
        this.f = m03Var;
        byte b2 = 0;
        c cVar = new c(this, m03Var, b2);
        this.b = cVar;
        ns2 ns2Var = new ns2(cVar);
        this.g = ns2Var;
        ns2Var.a = i;
        ns2Var.b = i;
        ns2Var.h();
        b(context);
        this.d = new a(this, context, b2);
        this.a = new d();
        this.c = new b();
        this.e = new rr2(m03Var);
        this.b.h(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.content.Context r12) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.text.ParseException {
        /*
            java.lang.String r0 = "Mediator"
            java.lang.String r1 = "initialize"
            android.util.DisplayMetrics r2 = new android.util.DisplayMetrics
            r2.<init>()
            android.content.Context r2 = r12.getApplicationContext()
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.NoSuchFieldException -> L20 java.lang.SecurityException -> L22
            java.lang.String r4 = "densityDpi"
            java.lang.reflect.Field r3 = r3.getField(r4)     // Catch: java.lang.NoSuchFieldException -> L20 java.lang.SecurityException -> L22
            goto L2c
        L20:
            r3 = move-exception
            goto L24
        L22:
            r3 = move-exception
            goto L28
        L24:
            defpackage.ut2.j(r3, r0, r1)
            goto L2b
        L28:
            defpackage.ut2.j(r3, r0, r1)
        L2b:
            r3 = 0
        L2c:
            r4 = 3
            r5 = 153600(0x25800, double:7.58885E-319)
            r7 = 2
            r8 = 1
            if (r3 == 0) goto L6a
            int r9 = r2.widthPixels
            int r10 = r2.heightPixels
            int r9 = r9 * r10
            long r9 = (long) r9
            r11 = 160(0xa0, float:2.24E-43)
            int r0 = r3.getInt(r2)     // Catch: java.lang.IllegalAccessException -> L41 java.lang.IllegalArgumentException -> L46
            goto L4b
        L41:
            r2 = move-exception
            defpackage.ut2.j(r2, r0, r1)
            goto L4a
        L46:
            r2 = move-exception
            defpackage.ut2.j(r2, r0, r1)
        L4a:
            r0 = r11
        L4b:
            r1 = 120(0x78, float:1.68E-43)
            if (r0 > r1) goto L52
            defpackage.z33.m = r8
            goto L7e
        L52:
            if (r0 <= r11) goto L67
            r1 = 240(0xf0, float:3.36E-43)
            if (r0 > r1) goto L5b
            defpackage.z33.m = r7
            goto L7e
        L5b:
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 <= 0) goto L62
            defpackage.z33.m = r7
            goto L7e
        L62:
            if (r0 >= 0) goto L67
            defpackage.z33.m = r8
            goto L7e
        L67:
            defpackage.z33.m = r4
            goto L7e
        L6a:
            int r0 = r2.widthPixels
            int r1 = r2.heightPixels
            int r0 = r0 * r1
            long r0 = (long) r0
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L77
            defpackage.z33.m = r7
            goto L7e
        L77:
            if (r0 >= 0) goto L7c
            defpackage.z33.m = r8
            goto L7e
        L7c:
            defpackage.z33.m = r4
        L7e:
            int r0 = defpackage.z33.m
            if (r0 == r7) goto L86
            r0 = 18
            defpackage.z33.c = r0
        L86:
            defpackage.ws2.d(r12)
            boolean r12 = defpackage.h81.c()
            java.lang.String r0 = "UpdateDataActiveEnable"
            if (r12 == 0) goto L97
            defpackage.ws2.b()
            defpackage.ws2.f(r0, r8)
        L97:
            defpackage.ws2.b()
            boolean r12 = defpackage.ws2.i(r0)
            defpackage.h81.d(r12)
            d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs2.b(android.content.Context):void");
    }

    public static void d() throws ParseException {
        if (h81.c()) {
            ws2.b();
            String strC = ws2.c("updateDataPeriodDate");
            if (strC == null || strC.equals("")) {
                ws2.b();
                ws2.e("updateDataPeriodDate", pr2.b());
                return;
            }
            double dA = pr2.a(strC, pr2.b());
            ws2.b();
            if (dA > ws2.a("period_day", z33.q)) {
                e();
            }
        }
    }

    public static void e() {
        ws2.b();
        String strG = ws2.g("cache_path");
        if (strG != null) {
            qr2.e(strG);
        }
        ws2.b();
        ws2.e("updateDataPeriodDate", pr2.b());
    }

    public final void a() {
        this.d.a();
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        if (h81.c() && z33.e()) {
            e();
        }
    }

    public final void c(boolean z) {
        this.d.l(z);
    }
}
