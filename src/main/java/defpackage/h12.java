package defpackage;

import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class h12 {
    public long A;
    public boolean A0;
    public int B;
    public boolean B0;
    public int C;
    public boolean C0;
    public boolean D;
    public boolean D0;
    public boolean E;
    public boolean E0;
    public boolean F;
    public boolean F0;
    public boolean G;
    public boolean G0;
    public boolean H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public boolean J0;
    public boolean K;
    public xl1 K0;
    public boolean L;
    public yp0 L0;
    public boolean M;
    public hv M0;
    public boolean N;
    public gj2 N0;
    public boolean O;
    public nl2 O0;
    public boolean P;
    public qh1 P0;
    public List Q;
    public tg1 Q0;
    public List R;
    public LocalMediaFolder R0;
    public boolean S;
    public String T;
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;
    public int a;
    public String a0;
    public boolean b;
    public String b0;
    public boolean c;
    public String c0;
    public String d;
    public int d0;
    public String e;
    public boolean e0;
    public String f;
    public boolean f0;
    public String g;
    public boolean g0;
    public int h;
    public int h0;
    public boolean i;
    public boolean i0;
    public int j;
    public boolean j0;
    public int k;
    public boolean k0;
    public int l;
    public boolean l0;
    public int m;
    public boolean m0;
    public int n;
    public int n0;
    public int o;
    public boolean o0;
    public int p;
    public boolean p0;
    public int q;
    public boolean q0;
    public int r;
    public boolean r0;
    public int s;
    public boolean s0;
    public int t;
    public boolean t0;
    public int u;
    public boolean u0;
    public int v;
    public boolean v0;
    public int w;
    public boolean w0;
    public long x;
    public boolean x0;
    public long y;
    public boolean y0;
    public long z;
    public boolean z0;
    public final ArrayList S0 = new ArrayList();
    public final ArrayList T0 = new ArrayList();
    public final ArrayList U0 = new ArrayList();
    public final ArrayList V0 = new ArrayList();

    public h12() {
        i();
    }

    public void a(List list) {
        if (list != null) {
            this.U0.clear();
            this.U0.addAll(list);
        }
    }

    public void b(ArrayList arrayList) {
        if (arrayList != null) {
            this.V0.clear();
            this.V0.addAll(arrayList);
        }
    }

    public void c(LocalMedia localMedia) {
        this.S0.add(localMedia);
    }

    public void d(ArrayList arrayList) {
        if (arrayList != null) {
            this.T0.clear();
            this.T0.addAll(arrayList);
        }
    }

    public void e() {
        this.L0 = null;
        this.M0 = null;
        this.N0 = null;
        this.P0 = null;
        this.Q0 = null;
        this.O0 = null;
        this.R0 = null;
        this.V0.clear();
        this.S0.clear();
        this.U0.clear();
        this.T0.clear();
        zl1.e(zl1.j());
        bg.a();
        wc0.a();
        LocalMedia.c();
    }

    public String f() {
        return this.S0.size() > 0 ? ((LocalMedia) this.S0.get(0)).r() : "";
    }

    public int g() {
        return this.S0.size();
    }

    public synchronized ArrayList h() {
        return this.S0;
    }

    public final void i() {
        this.a = f12.c();
        this.b = false;
        this.j = 2;
        this.K0 = new xl1();
        this.k = 9;
        this.l = 0;
        this.m = 1;
        this.n = 0;
        this.o = 0;
        this.p = 1;
        this.B = -2;
        this.C = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.x = 0L;
        this.y = 0L;
        this.z = 0L;
        this.A = 0L;
        this.u = 60;
        this.v = 0;
        this.w = 4;
        this.i = false;
        this.P = false;
        this.D = true;
        this.E = false;
        this.F = true;
        this.G = true;
        this.S = false;
        this.c = false;
        this.H = true;
        this.I = true;
        this.J = true;
        this.O = false;
        this.M = false;
        this.N = false;
        this.d = ".jpeg";
        this.e = ".mp4";
        this.f = "image/jpeg";
        this.g = "video/mp4";
        this.T = "";
        this.U = "";
        this.V = "";
        this.Q = new ArrayList();
        this.W = "";
        this.X = "";
        this.Y = "";
        this.Z = "";
        this.a0 = "";
        this.d0 = 60;
        this.e0 = true;
        this.f0 = false;
        this.g0 = false;
        this.h0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.m0 = !k02.f();
        this.n0 = f12.a();
        this.o0 = false;
        this.h = -1;
        this.p0 = false;
        this.q0 = true;
        this.s0 = false;
        this.t0 = false;
        this.u0 = false;
        this.v0 = false;
        this.w0 = false;
        this.K = true;
        this.L = this.a != f12.b();
        this.x0 = false;
        this.r0 = false;
        this.y0 = true;
        this.z0 = false;
        this.R = new ArrayList();
        this.b0 = "";
        this.A0 = true;
        this.c0 = "";
        this.B0 = false;
        this.C0 = false;
        this.D0 = true;
        this.E0 = false;
        this.F0 = false;
        this.G0 = true;
        this.H0 = false;
        this.I0 = true;
        this.J0 = false;
    }
}
