package defpackage;

import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.hyphenate.util.HanziToPinyin;
import defpackage.yv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class aw {
    public static float U0 = 0.5f;
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public boolean F;
    public boolean F0;
    public boolean G;
    public boolean G0;
    public boolean H0;
    public boolean I0;
    public int J0;
    public int K0;
    public boolean L0;
    public boolean M;
    public boolean M0;
    public float[] N0;
    public aw[] O0;
    public aw[] P0;
    public aw Q0;
    public aw R0;
    public int S0;
    public int T0;
    public yv X;
    public yv[] Y;
    public ArrayList Z;
    public boolean[] a0;
    public b[] b0;
    public sq c;
    public aw c0;
    public sq d;
    public int d0;
    public int e0;
    public float f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public String o;
    public int o0;
    public int p0;
    public float q0;
    public float r0;
    public Object s0;
    public int t0;
    public int u0;
    public boolean v0;
    public String w0;
    public String x0;
    public int y0;
    public int z0;
    public boolean a = false;
    public qo2[] b = new qo2[2];
    public gm0 e = null;
    public xk2 f = null;
    public boolean[] g = {true, true};
    public boolean h = false;
    public boolean i = true;
    public boolean j = false;
    public boolean k = true;
    public int l = -1;
    public int m = -1;
    public oo2 n = new oo2(this);
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public int t = -1;
    public int u = -1;
    public int v = 0;
    public int w = 0;
    public int x = 0;
    public int[] y = new int[2];
    public int z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    public int H = -1;
    public float I = 1.0f;
    public int[] J = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float K = 0.0f;
    public boolean L = false;
    public boolean N = false;
    public int O = 0;
    public int P = 0;
    public yv Q = new yv(this, yv.b.LEFT);
    public yv R = new yv(this, yv.b.TOP);
    public yv S = new yv(this, yv.b.RIGHT);
    public yv T = new yv(this, yv.b.BOTTOM);
    public yv U = new yv(this, yv.b.BASELINE);
    public yv V = new yv(this, yv.b.CENTER_X);
    public yv W = new yv(this, yv.b.CENTER_Y);

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.values().length];
            b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[yv.b.values().length];
            a = iArr2;
            try {
                iArr2[yv.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[yv.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[yv.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[yv.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[yv.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[yv.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[yv.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[yv.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[yv.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public aw() {
        yv yvVar = new yv(this, yv.b.CENTER);
        this.X = yvVar;
        this.Y = new yv[]{this.Q, this.S, this.R, this.T, this.U, yvVar};
        this.Z = new ArrayList();
        this.a0 = new boolean[2];
        b bVar = b.FIXED;
        this.b0 = new b[]{bVar, bVar};
        this.c0 = null;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.0f;
        this.g0 = -1;
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        float f = U0;
        this.q0 = f;
        this.r0 = f;
        this.t0 = 0;
        this.u0 = 0;
        this.v0 = false;
        this.w0 = null;
        this.x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new aw[]{null, null};
        this.P0 = new aw[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        d();
    }

    public float A() {
        return this.q0;
    }

    public final void A0(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public int B() {
        return this.J0;
    }

    public final void B0(StringBuilder sb, String str, int i, int i2) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public b C() {
        return this.b0[0];
    }

    public final void C0(StringBuilder sb, String str, float f, int i) {
        if (f == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f);
        sb.append(",");
        sb.append(i);
        sb.append("");
        sb.append("],\n");
    }

    public int D() {
        yv yvVar = this.Q;
        int i = yvVar != null ? yvVar.g : 0;
        yv yvVar2 = this.S;
        return yvVar2 != null ? i + yvVar2.g : i;
    }

    public void D0(boolean z) {
        this.v0 = z;
    }

    public int E() {
        return this.O;
    }

    public void E0(int i) {
        this.n0 = i;
        this.L = i > 0;
    }

    public int F() {
        return this.P;
    }

    public void F0(Object obj) {
        this.s0 = obj;
    }

    public int G(int i) {
        if (i == 0) {
            return Y();
        }
        if (i == 1) {
            return z();
        }
        return 0;
    }

    public void G0(String str) {
        this.w0 = str;
    }

    public int H() {
        return this.J[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H0(java.lang.String r9) throws java.lang.NumberFormatException {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L90
            int r1 = r9.length()
            if (r1 != 0) goto Lb
            goto L90
        Lb:
            int r1 = r9.length()
            r2 = 44
            int r2 = r9.indexOf(r2)
            r3 = 0
            r4 = 1
            r5 = -1
            if (r2 <= 0) goto L39
            int r6 = r1 + (-1)
            if (r2 >= r6) goto L39
            java.lang.String r6 = r9.substring(r3, r2)
            java.lang.String r7 = "W"
            boolean r7 = r6.equalsIgnoreCase(r7)
            if (r7 == 0) goto L2b
            goto L36
        L2b:
            java.lang.String r3 = "H"
            boolean r3 = r6.equalsIgnoreCase(r3)
            if (r3 == 0) goto L35
            r3 = r4
            goto L36
        L35:
            r3 = r5
        L36:
            int r2 = r2 + r4
            r5 = r3
            r3 = r2
        L39:
            r2 = 58
            int r2 = r9.indexOf(r2)
            if (r2 < 0) goto L77
            int r1 = r1 - r4
            if (r2 >= r1) goto L77
            java.lang.String r1 = r9.substring(r3, r2)
            int r2 = r2 + r4
            java.lang.String r9 = r9.substring(r2)
            int r2 = r1.length()
            if (r2 <= 0) goto L86
            int r2 = r9.length()
            if (r2 <= 0) goto L86
            float r1 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.NumberFormatException -> L86
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L86
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L86
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L86
            if (r5 != r4) goto L71
            float r9 = r9 / r1
            float r9 = java.lang.Math.abs(r9)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L71:
            float r1 = r1 / r9
            float r9 = java.lang.Math.abs(r1)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L77:
            java.lang.String r9 = r9.substring(r3)
            int r1 = r9.length()
            if (r1 <= 0) goto L86
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L86:
            r9 = r0
        L87:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8f
            r8.f0 = r9
            r8.g0 = r5
        L8f:
            return
        L90:
            r8.f0 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw.H0(java.lang.String):void");
    }

    public int I() {
        return this.J[0];
    }

    public void I0(int i) {
        if (this.L) {
            int i2 = i - this.n0;
            int i3 = this.e0 + i2;
            this.i0 = i2;
            this.R.t(i2);
            this.T.t(i3);
            this.U.t(i);
            this.q = true;
        }
    }

    public int J() {
        return this.p0;
    }

    public void J0(int i, int i2) {
        if (this.p) {
            return;
        }
        this.Q.t(i);
        this.S.t(i2);
        this.h0 = i;
        this.d0 = i2 - i;
        this.p = true;
    }

    public int K() {
        return this.o0;
    }

    public void K0(int i) {
        this.Q.t(i);
        this.h0 = i;
    }

    public aw L(int i) {
        yv yvVar;
        yv yvVar2;
        if (i != 0) {
            if (i == 1 && (yvVar2 = (yvVar = this.T).f) != null && yvVar2.f == yvVar) {
                return yvVar2.d;
            }
            return null;
        }
        yv yvVar3 = this.S;
        yv yvVar4 = yvVar3.f;
        if (yvVar4 == null || yvVar4.f != yvVar3) {
            return null;
        }
        return yvVar4.d;
    }

    public void L0(int i) {
        this.R.t(i);
        this.i0 = i;
    }

    public aw M() {
        return this.c0;
    }

    public void M0(int i, int i2) {
        if (this.q) {
            return;
        }
        this.R.t(i);
        this.T.t(i2);
        this.i0 = i;
        this.e0 = i2 - i;
        if (this.L) {
            this.U.t(i + this.n0);
        }
        this.q = true;
    }

    public aw N(int i) {
        yv yvVar;
        yv yvVar2;
        if (i != 0) {
            if (i == 1 && (yvVar2 = (yvVar = this.R).f) != null && yvVar2.f == yvVar) {
                return yvVar2.d;
            }
            return null;
        }
        yv yvVar3 = this.Q;
        yv yvVar4 = yvVar3.f;
        if (yvVar4 == null || yvVar4.f != yvVar3) {
            return null;
        }
        return yvVar4.d;
    }

    public void N0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.h0 = i;
        this.i0 = i2;
        if (this.u0 == 8) {
            this.d0 = 0;
            this.e0 = 0;
            return;
        }
        b[] bVarArr = this.b0;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i7 < (i6 = this.d0)) {
            i7 = i6;
        }
        if (bVarArr[1] == bVar2 && i8 < (i5 = this.e0)) {
            i8 = i5;
        }
        this.d0 = i7;
        this.e0 = i8;
        int i9 = this.p0;
        if (i8 < i9) {
            this.e0 = i9;
        }
        int i10 = this.o0;
        if (i7 < i10) {
            this.d0 = i10;
        }
        int i11 = this.A;
        if (i11 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.d0 = Math.min(this.d0, i11);
        }
        int i12 = this.D;
        if (i12 > 0 && this.b0[1] == b.MATCH_CONSTRAINT) {
            this.e0 = Math.min(this.e0, i12);
        }
        int i13 = this.d0;
        if (i7 != i13) {
            this.l = i13;
        }
        int i14 = this.e0;
        if (i8 != i14) {
            this.m = i14;
        }
    }

    public int O() {
        return Z() + this.d0;
    }

    public void O0(boolean z) {
        this.L = z;
    }

    public qo2 P(int i) {
        if (i == 0) {
            return this.e;
        }
        if (i == 1) {
            return this.f;
        }
        return null;
    }

    public void P0(int i) {
        this.e0 = i;
        int i2 = this.p0;
        if (i < i2) {
            this.e0 = i2;
        }
    }

    public void Q(StringBuilder sb) {
        sb.append("  " + this.o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.d0);
        sb.append(sb2.toString());
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append("    actualHeight:" + this.e0);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append("    actualLeft:" + this.h0);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append("    actualTop:" + this.i0);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        S(sb, "left", this.Q);
        S(sb, ViewProps.TOP, this.R);
        S(sb, ViewProps.RIGHT, this.S);
        S(sb, ViewProps.BOTTOM, this.T);
        S(sb, "baseline", this.U);
        S(sb, "centerX", this.V);
        S(sb, "centerY", this.W);
        R(sb, "    width", this.d0, this.o0, this.J[0], this.l, this.z, this.w, this.B, this.N0[0]);
        R(sb, "    height", this.e0, this.p0, this.J[1], this.m, this.C, this.x, this.E, this.N0[1]);
        C0(sb, "    dimensionRatio", this.f0, this.g0);
        A0(sb, "    horizontalBias", this.q0, U0);
        A0(sb, "    verticalBias", this.r0, U0);
        B0(sb, "    horizontalChainStyle", this.J0, 0);
        B0(sb, "    verticalChainStyle", this.K0, 0);
        sb.append("  }");
    }

    public void Q0(float f) {
        this.q0 = f;
    }

    public final void R(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, int i6, float f, float f2) {
        sb.append(str);
        sb.append(" :  {\n");
        B0(sb, "      size", i, 0);
        B0(sb, "      min", i2, 0);
        B0(sb, "      max", i3, Integer.MAX_VALUE);
        B0(sb, "      matchMin", i5, 0);
        B0(sb, "      matchDef", i6, 0);
        A0(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public void R0(int i) {
        this.J0 = i;
    }

    public final void S(StringBuilder sb, String str, yv yvVar) {
        if (yvVar.f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(yvVar.f);
        sb.append("'");
        if (yvVar.h != Integer.MIN_VALUE || yvVar.g != 0) {
            sb.append(",");
            sb.append(yvVar.g);
            if (yvVar.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(yvVar.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public void S0(int i, int i2) {
        this.h0 = i;
        int i3 = i2 - i;
        this.d0 = i3;
        int i4 = this.o0;
        if (i3 < i4) {
            this.d0 = i4;
        }
    }

    public float T() {
        return this.r0;
    }

    public void T0(b bVar) {
        this.b0[0] = bVar;
    }

    public int U() {
        return this.K0;
    }

    public void U0(int i, int i2, int i3, float f) {
        this.w = i;
        this.z = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.A = i3;
        this.B = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.w = 2;
    }

    public b V() {
        return this.b0[1];
    }

    public void V0(float f) {
        this.N0[0] = f;
    }

    public int W() {
        int i = this.Q != null ? this.R.g : 0;
        return this.S != null ? i + this.T.g : i;
    }

    public void W0(int i, boolean z) {
        this.a0[i] = z;
    }

    public int X() {
        return this.u0;
    }

    public void X0(boolean z) {
        this.M = z;
    }

    public int Y() {
        if (this.u0 == 8) {
            return 0;
        }
        return this.d0;
    }

    public void Y0(boolean z) {
        this.N = z;
    }

    public int Z() {
        aw awVar = this.c0;
        return (awVar == null || !(awVar instanceof bw)) ? this.h0 : ((bw) awVar).c1 + this.h0;
    }

    public void Z0(int i, int i2) {
        this.O = i;
        this.P = i2;
        c1(false);
    }

    public int a0() {
        aw awVar = this.c0;
        return (awVar == null || !(awVar instanceof bw)) ? this.i0 : ((bw) awVar).d1 + this.i0;
    }

    public void a1(int i) {
        this.J[1] = i;
    }

    public boolean b0() {
        return this.L;
    }

    public void b1(int i) {
        this.J[0] = i;
    }

    public boolean c0(int i) {
        if (i == 0) {
            return (this.Q.f != null ? 1 : 0) + (this.S.f != null ? 1 : 0) < 2;
        }
        return ((this.R.f != null ? 1 : 0) + (this.T.f != null ? 1 : 0)) + (this.U.f != null ? 1 : 0) < 2;
    }

    public void c1(boolean z) {
        this.i = z;
    }

    public final void d() {
        this.Z.add(this.Q);
        this.Z.add(this.R);
        this.Z.add(this.S);
        this.Z.add(this.T);
        this.Z.add(this.V);
        this.Z.add(this.W);
        this.Z.add(this.X);
        this.Z.add(this.U);
    }

    public boolean d0() {
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            if (((yv) this.Z.get(i)).m()) {
                return true;
            }
        }
        return false;
    }

    public void d1(int i) {
        if (i < 0) {
            this.p0 = 0;
        } else {
            this.p0 = i;
        }
    }

    public void e(bw bwVar, z11 z11Var, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            gi1.a(bwVar, z11Var, this);
            hashSet.remove(this);
            g(z11Var, bwVar.Y1(64));
        }
        if (i == 0) {
            HashSet hashSetD = this.Q.d();
            if (hashSetD != null) {
                Iterator it = hashSetD.iterator();
                while (it.hasNext()) {
                    ((yv) it.next()).d.e(bwVar, z11Var, hashSet, i, true);
                }
            }
            HashSet hashSetD2 = this.S.d();
            if (hashSetD2 != null) {
                Iterator it2 = hashSetD2.iterator();
                while (it2.hasNext()) {
                    ((yv) it2.next()).d.e(bwVar, z11Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSetD3 = this.R.d();
        if (hashSetD3 != null) {
            Iterator it3 = hashSetD3.iterator();
            while (it3.hasNext()) {
                ((yv) it3.next()).d.e(bwVar, z11Var, hashSet, i, true);
            }
        }
        HashSet hashSetD4 = this.T.d();
        if (hashSetD4 != null) {
            Iterator it4 = hashSetD4.iterator();
            while (it4.hasNext()) {
                ((yv) it4.next()).d.e(bwVar, z11Var, hashSet, i, true);
            }
        }
        HashSet hashSetD5 = this.U.d();
        if (hashSetD5 != null) {
            Iterator it5 = hashSetD5.iterator();
            while (it5.hasNext()) {
                ((yv) it5.next()).d.e(bwVar, z11Var, hashSet, i, true);
            }
        }
    }

    public boolean e0() {
        return (this.l == -1 && this.m == -1) ? false : true;
    }

    public void e1(int i) {
        if (i < 0) {
            this.o0 = 0;
        } else {
            this.o0 = i;
        }
    }

    public boolean f() {
        return (this instanceof un2) || (this instanceof uk0);
    }

    public boolean f0(int i, int i2) {
        yv yvVar;
        yv yvVar2;
        if (i == 0) {
            yv yvVar3 = this.Q.f;
            return yvVar3 != null && yvVar3.n() && (yvVar2 = this.S.f) != null && yvVar2.n() && (this.S.f.e() - this.S.f()) - (this.Q.f.e() + this.Q.f()) >= i2;
        }
        yv yvVar4 = this.R.f;
        return yvVar4 != null && yvVar4.n() && (yvVar = this.T.f) != null && yvVar.n() && (this.T.f.e() - this.T.f()) - (this.R.f.e() + this.R.f()) >= i2;
        return false;
    }

    public void f1(int i, int i2) {
        this.h0 = i;
        this.i0 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(defpackage.z11 r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 1508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw.g(z11, boolean):void");
    }

    public void g0(yv.b bVar, aw awVar, yv.b bVar2, int i, int i2) {
        q(bVar).b(awVar.q(bVar2), i, i2, true);
    }

    public void g1(aw awVar) {
        this.c0 = awVar;
    }

    public boolean h() {
        return this.u0 != 8;
    }

    public final boolean h0(int i) {
        yv yvVar;
        yv yvVar2;
        int i2 = i * 2;
        yv[] yvVarArr = this.Y;
        yv yvVar3 = yvVarArr[i2];
        yv yvVar4 = yvVar3.f;
        return (yvVar4 == null || yvVar4.f == yvVar3 || (yvVar2 = (yvVar = yvVarArr[i2 + 1]).f) == null || yvVar2.f != yvVar) ? false : true;
    }

    public void h1(float f) {
        this.r0 = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0585 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:382:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(defpackage.z11 r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.m52 r43, defpackage.m52 r44, aw.b r45, boolean r46, defpackage.yv r47, defpackage.yv r48, int r49, int r50, int r51, int r52, float r53, boolean r54, boolean r55, boolean r56, boolean r57, boolean r58, int r59, int r60, int r61, int r62, float r63, boolean r64) {
        /*
            Method dump skipped, instructions count: 1469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw.i(z11, boolean, boolean, boolean, boolean, m52, m52, aw$b, boolean, yv, yv, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public boolean i0() {
        return this.r;
    }

    public void i1(int i) {
        this.K0 = i;
    }

    public void j(yv.b bVar, aw awVar, yv.b bVar2) {
        k(bVar, awVar, bVar2, 0);
    }

    public boolean j0(int i) {
        return this.a0[i];
    }

    public void j1(int i, int i2) {
        this.i0 = i;
        int i3 = i2 - i;
        this.e0 = i3;
        int i4 = this.p0;
        if (i3 < i4) {
            this.e0 = i4;
        }
    }

    public void k(yv.b bVar, aw awVar, yv.b bVar2, int i) {
        yv.b bVar3;
        yv.b bVar4;
        boolean z;
        yv.b bVar5 = yv.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 != bVar5) {
                yv.b bVar6 = yv.b.LEFT;
                if (bVar2 == bVar6 || bVar2 == yv.b.RIGHT) {
                    k(bVar6, awVar, bVar2, 0);
                    k(yv.b.RIGHT, awVar, bVar2, 0);
                    q(bVar5).a(awVar.q(bVar2), 0);
                    return;
                }
                yv.b bVar7 = yv.b.TOP;
                if (bVar2 == bVar7 || bVar2 == yv.b.BOTTOM) {
                    k(bVar7, awVar, bVar2, 0);
                    k(yv.b.BOTTOM, awVar, bVar2, 0);
                    q(bVar5).a(awVar.q(bVar2), 0);
                    return;
                }
                return;
            }
            yv.b bVar8 = yv.b.LEFT;
            yv yvVarQ = q(bVar8);
            yv.b bVar9 = yv.b.RIGHT;
            yv yvVarQ2 = q(bVar9);
            yv.b bVar10 = yv.b.TOP;
            yv yvVarQ3 = q(bVar10);
            yv.b bVar11 = yv.b.BOTTOM;
            yv yvVarQ4 = q(bVar11);
            boolean z2 = true;
            if ((yvVarQ == null || !yvVarQ.o()) && (yvVarQ2 == null || !yvVarQ2.o())) {
                k(bVar8, awVar, bVar8, 0);
                k(bVar9, awVar, bVar9, 0);
                z = true;
            } else {
                z = false;
            }
            if ((yvVarQ3 == null || !yvVarQ3.o()) && (yvVarQ4 == null || !yvVarQ4.o())) {
                k(bVar10, awVar, bVar10, 0);
                k(bVar11, awVar, bVar11, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                q(bVar5).a(awVar.q(bVar5), 0);
                return;
            }
            if (z) {
                yv.b bVar12 = yv.b.CENTER_X;
                q(bVar12).a(awVar.q(bVar12), 0);
                return;
            } else {
                if (z2) {
                    yv.b bVar13 = yv.b.CENTER_Y;
                    q(bVar13).a(awVar.q(bVar13), 0);
                    return;
                }
                return;
            }
        }
        yv.b bVar14 = yv.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = yv.b.LEFT) || bVar2 == yv.b.RIGHT)) {
            yv yvVarQ5 = q(bVar4);
            yv yvVarQ6 = awVar.q(bVar2);
            yv yvVarQ7 = q(yv.b.RIGHT);
            yvVarQ5.a(yvVarQ6, 0);
            yvVarQ7.a(yvVarQ6, 0);
            q(bVar14).a(yvVarQ6, 0);
            return;
        }
        yv.b bVar15 = yv.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = yv.b.TOP) || bVar2 == yv.b.BOTTOM)) {
            yv yvVarQ8 = awVar.q(bVar2);
            q(bVar3).a(yvVarQ8, 0);
            q(yv.b.BOTTOM).a(yvVarQ8, 0);
            q(bVar15).a(yvVarQ8, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            yv.b bVar16 = yv.b.LEFT;
            q(bVar16).a(awVar.q(bVar16), 0);
            yv.b bVar17 = yv.b.RIGHT;
            q(bVar17).a(awVar.q(bVar17), 0);
            q(bVar14).a(awVar.q(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            yv.b bVar18 = yv.b.TOP;
            q(bVar18).a(awVar.q(bVar18), 0);
            yv.b bVar19 = yv.b.BOTTOM;
            q(bVar19).a(awVar.q(bVar19), 0);
            q(bVar15).a(awVar.q(bVar2), 0);
            return;
        }
        yv yvVarQ9 = q(bVar);
        yv yvVarQ10 = awVar.q(bVar2);
        if (yvVarQ9.p(yvVarQ10)) {
            yv.b bVar20 = yv.b.BASELINE;
            if (bVar == bVar20) {
                yv yvVarQ11 = q(yv.b.TOP);
                yv yvVarQ12 = q(yv.b.BOTTOM);
                if (yvVarQ11 != null) {
                    yvVarQ11.q();
                }
                if (yvVarQ12 != null) {
                    yvVarQ12.q();
                }
            } else if (bVar == yv.b.TOP || bVar == yv.b.BOTTOM) {
                yv yvVarQ13 = q(bVar20);
                if (yvVarQ13 != null) {
                    yvVarQ13.q();
                }
                yv yvVarQ14 = q(bVar5);
                if (yvVarQ14.j() != yvVarQ10) {
                    yvVarQ14.q();
                }
                yv yvVarG = q(bVar).g();
                yv yvVarQ15 = q(bVar15);
                if (yvVarQ15.o()) {
                    yvVarG.q();
                    yvVarQ15.q();
                }
            } else if (bVar == yv.b.LEFT || bVar == yv.b.RIGHT) {
                yv yvVarQ16 = q(bVar5);
                if (yvVarQ16.j() != yvVarQ10) {
                    yvVarQ16.q();
                }
                yv yvVarG2 = q(bVar).g();
                yv yvVarQ17 = q(bVar14);
                if (yvVarQ17.o()) {
                    yvVarG2.q();
                    yvVarQ17.q();
                }
            }
            yvVarQ9.a(yvVarQ10, i);
        }
    }

    public boolean k0() {
        yv yvVar = this.Q;
        yv yvVar2 = yvVar.f;
        if (yvVar2 != null && yvVar2.f == yvVar) {
            return true;
        }
        yv yvVar3 = this.S;
        yv yvVar4 = yvVar3.f;
        return yvVar4 != null && yvVar4.f == yvVar3;
    }

    public void k1(b bVar) {
        this.b0[1] = bVar;
    }

    public void l(yv yvVar, yv yvVar2, int i) {
        if (yvVar.h() == this) {
            k(yvVar.k(), yvVar2.h(), yvVar2.k(), i);
        }
    }

    public boolean l0() {
        return this.M;
    }

    public void l1(int i, int i2, int i3, float f) {
        this.x = i;
        this.C = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.D = i3;
        this.E = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.x = 2;
    }

    public void m(aw awVar, float f, int i) {
        yv.b bVar = yv.b.CENTER;
        g0(bVar, awVar, bVar, i, 0);
        this.K = f;
    }

    public boolean m0() {
        yv yvVar = this.R;
        yv yvVar2 = yvVar.f;
        if (yvVar2 != null && yvVar2.f == yvVar) {
            return true;
        }
        yv yvVar3 = this.T;
        yv yvVar4 = yvVar3.f;
        return yvVar4 != null && yvVar4.f == yvVar3;
    }

    public void m1(float f) {
        this.N0[1] = f;
    }

    public void n(aw awVar, HashMap map) {
        this.t = awVar.t;
        this.u = awVar.u;
        this.w = awVar.w;
        this.x = awVar.x;
        int[] iArr = this.y;
        int[] iArr2 = awVar.y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.z = awVar.z;
        this.A = awVar.A;
        this.C = awVar.C;
        this.D = awVar.D;
        this.E = awVar.E;
        this.F = awVar.F;
        this.G = awVar.G;
        this.H = awVar.H;
        this.I = awVar.I;
        int[] iArr3 = awVar.J;
        this.J = Arrays.copyOf(iArr3, iArr3.length);
        this.K = awVar.K;
        this.L = awVar.L;
        this.M = awVar.M;
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.X.q();
        this.b0 = (b[]) Arrays.copyOf(this.b0, 2);
        this.c0 = this.c0 == null ? null : (aw) map.get(awVar.c0);
        this.d0 = awVar.d0;
        this.e0 = awVar.e0;
        this.f0 = awVar.f0;
        this.g0 = awVar.g0;
        this.h0 = awVar.h0;
        this.i0 = awVar.i0;
        this.j0 = awVar.j0;
        this.k0 = awVar.k0;
        this.l0 = awVar.l0;
        this.m0 = awVar.m0;
        this.n0 = awVar.n0;
        this.o0 = awVar.o0;
        this.p0 = awVar.p0;
        this.q0 = awVar.q0;
        this.r0 = awVar.r0;
        this.s0 = awVar.s0;
        this.t0 = awVar.t0;
        this.u0 = awVar.u0;
        this.v0 = awVar.v0;
        this.w0 = awVar.w0;
        this.x0 = awVar.x0;
        this.y0 = awVar.y0;
        this.z0 = awVar.z0;
        this.A0 = awVar.A0;
        this.B0 = awVar.B0;
        this.C0 = awVar.C0;
        this.D0 = awVar.D0;
        this.E0 = awVar.E0;
        this.F0 = awVar.F0;
        this.G0 = awVar.G0;
        this.H0 = awVar.H0;
        this.J0 = awVar.J0;
        this.K0 = awVar.K0;
        this.L0 = awVar.L0;
        this.M0 = awVar.M0;
        float[] fArr = this.N0;
        float[] fArr2 = awVar.N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        aw[] awVarArr = this.O0;
        aw[] awVarArr2 = awVar.O0;
        awVarArr[0] = awVarArr2[0];
        awVarArr[1] = awVarArr2[1];
        aw[] awVarArr3 = this.P0;
        aw[] awVarArr4 = awVar.P0;
        awVarArr3[0] = awVarArr4[0];
        awVarArr3[1] = awVarArr4[1];
        aw awVar2 = awVar.Q0;
        this.Q0 = awVar2 == null ? null : (aw) map.get(awVar2);
        aw awVar3 = awVar.R0;
        this.R0 = awVar3 != null ? (aw) map.get(awVar3) : null;
    }

    public boolean n0() {
        return this.N;
    }

    public void n1(int i) {
        this.u0 = i;
    }

    public void o(z11 z11Var) {
        z11Var.q(this.Q);
        z11Var.q(this.R);
        z11Var.q(this.S);
        z11Var.q(this.T);
        if (this.n0 > 0) {
            z11Var.q(this.U);
        }
    }

    public boolean o0() {
        return this.i && this.u0 != 8;
    }

    public void o1(int i) {
        this.d0 = i;
        int i2 = this.o0;
        if (i < i2) {
            this.d0 = i2;
        }
    }

    public void p() {
        if (this.e == null) {
            this.e = new gm0(this);
        }
        if (this.f == null) {
            this.f = new xk2(this);
        }
    }

    public boolean p0() {
        return this.p || (this.Q.n() && this.S.n());
    }

    public void p1(int i) {
        if (i < 0 || i > 3) {
            return;
        }
        this.v = i;
    }

    public yv q(yv.b bVar) {
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return this.Q;
            case 2:
                return this.R;
            case 3:
                return this.S;
            case 4:
                return this.T;
            case 5:
                return this.U;
            case 6:
                return this.X;
            case 7:
                return this.V;
            case 8:
                return this.W;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public boolean q0() {
        return this.q || (this.R.n() && this.T.n());
    }

    public void q1(int i) {
        this.h0 = i;
    }

    public int r() {
        return this.n0;
    }

    public boolean r0() {
        return this.s;
    }

    public void r1(int i) {
        this.i0 = i;
    }

    public float s(int i) {
        if (i == 0) {
            return this.q0;
        }
        if (i == 1) {
            return this.r0;
        }
        return -1.0f;
    }

    public void s0() {
        this.r = true;
    }

    public void s1(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.H == -1) {
            if (z3 && !z4) {
                this.H = 0;
            } else if (!z3 && z4) {
                this.H = 1;
                if (this.g0 == -1) {
                    this.I = 1.0f / this.I;
                }
            }
        }
        if (this.H == 0 && (!this.R.o() || !this.T.o())) {
            this.H = 1;
        } else if (this.H == 1 && (!this.Q.o() || !this.S.o())) {
            this.H = 0;
        }
        if (this.H == -1 && (!this.R.o() || !this.T.o() || !this.Q.o() || !this.S.o())) {
            if (this.R.o() && this.T.o()) {
                this.H = 0;
            } else if (this.Q.o() && this.S.o()) {
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
        if (this.H == -1) {
            int i = this.z;
            if (i > 0 && this.C == 0) {
                this.H = 0;
            } else {
                if (i != 0 || this.C <= 0) {
                    return;
                }
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
    }

    public int t() {
        return a0() + this.e0;
    }

    public void t0() {
        this.s = true;
    }

    public void t1(boolean z, boolean z2) {
        int i;
        int i2;
        boolean zK = z & this.e.k();
        boolean zK2 = z2 & this.f.k();
        gm0 gm0Var = this.e;
        int i3 = gm0Var.h.g;
        xk2 xk2Var = this.f;
        int i4 = xk2Var.h.g;
        int i5 = gm0Var.i.g;
        int i6 = xk2Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (zK) {
            this.h0 = i3;
        }
        if (zK2) {
            this.i0 = i4;
        }
        if (this.u0 == 8) {
            this.d0 = 0;
            this.e0 = 0;
            return;
        }
        if (zK) {
            if (this.b0[0] == b.FIXED && i8 < (i2 = this.d0)) {
                i8 = i2;
            }
            this.d0 = i8;
            int i10 = this.o0;
            if (i8 < i10) {
                this.d0 = i10;
            }
        }
        if (zK2) {
            if (this.b0[1] == b.FIXED && i9 < (i = this.e0)) {
                i9 = i;
            }
            this.e0 = i9;
            int i11 = this.p0;
            if (i9 < i11) {
                this.e0 = i11;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.x0 != null) {
            str = "type: " + this.x0 + HanziToPinyin.Token.SEPARATOR;
        } else {
            str = "";
        }
        sb.append(str);
        if (this.w0 != null) {
            str2 = "id: " + this.w0 + HanziToPinyin.Token.SEPARATOR;
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.h0);
        sb.append(", ");
        sb.append(this.i0);
        sb.append(") - (");
        sb.append(this.d0);
        sb.append(" x ");
        sb.append(this.e0);
        sb.append(")");
        return sb.toString();
    }

    public Object u() {
        return this.s0;
    }

    public boolean u0() {
        b[] bVarArr = this.b0;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public void u1(z11 z11Var, boolean z) {
        xk2 xk2Var;
        gm0 gm0Var;
        int iY = z11Var.y(this.Q);
        int iY2 = z11Var.y(this.R);
        int iY3 = z11Var.y(this.S);
        int iY4 = z11Var.y(this.T);
        if (z && (gm0Var = this.e) != null) {
            l20 l20Var = gm0Var.h;
            if (l20Var.j) {
                l20 l20Var2 = gm0Var.i;
                if (l20Var2.j) {
                    iY = l20Var.g;
                    iY3 = l20Var2.g;
                }
            }
        }
        if (z && (xk2Var = this.f) != null) {
            l20 l20Var3 = xk2Var.h;
            if (l20Var3.j) {
                l20 l20Var4 = xk2Var.i;
                if (l20Var4.j) {
                    iY2 = l20Var3.g;
                    iY4 = l20Var4.g;
                }
            }
        }
        int i = iY4 - iY2;
        if (iY3 - iY < 0 || i < 0 || iY == Integer.MIN_VALUE || iY == Integer.MAX_VALUE || iY2 == Integer.MIN_VALUE || iY2 == Integer.MAX_VALUE || iY3 == Integer.MIN_VALUE || iY3 == Integer.MAX_VALUE || iY4 == Integer.MIN_VALUE || iY4 == Integer.MAX_VALUE) {
            iY = 0;
            iY4 = 0;
            iY2 = 0;
            iY3 = 0;
        }
        N0(iY, iY2, iY3, iY4);
    }

    public String v() {
        return this.w0;
    }

    public void v0() {
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.X.q();
        this.c0 = null;
        this.K = 0.0f;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.0f;
        this.g0 = -1;
        this.h0 = 0;
        this.i0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = 0;
        this.p0 = 0;
        float f = U0;
        this.q0 = f;
        this.r0 = f;
        b[] bVarArr = this.b0;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.s0 = null;
        this.t0 = 0;
        this.u0 = 0;
        this.x0 = null;
        this.G0 = false;
        this.H0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        float[] fArr = this.N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.t = -1;
        this.u = -1;
        int[] iArr = this.J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.w = 0;
        this.x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.z = 0;
        this.C = 0;
        this.h = false;
        this.H = -1;
        this.I = 1.0f;
        this.I0 = false;
        boolean[] zArr = this.g;
        zArr[0] = true;
        zArr[1] = true;
        this.N = false;
        boolean[] zArr2 = this.a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.i = true;
        int[] iArr2 = this.y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.l = -1;
        this.m = -1;
    }

    public b w(int i) {
        if (i == 0) {
            return C();
        }
        if (i == 1) {
            return V();
        }
        return null;
    }

    public void w0() {
        x0();
        h1(U0);
        Q0(U0);
    }

    public float x() {
        return this.f0;
    }

    public void x0() {
        aw awVarM = M();
        if (awVarM != null && (awVarM instanceof bw) && ((bw) M()).Q1()) {
            return;
        }
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((yv) this.Z.get(i)).q();
        }
    }

    public int y() {
        return this.g0;
    }

    public void y0() {
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((yv) this.Z.get(i)).r();
        }
    }

    public int z() {
        if (this.u0 == 8) {
            return 0;
        }
        return this.e0;
    }

    public void z0(gh ghVar) {
        this.Q.s(ghVar);
        this.R.s(ghVar);
        this.S.s(ghVar);
        this.T.s(ghVar);
        this.U.s(ghVar);
        this.X.s(ghVar);
        this.V.s(ghVar);
        this.W.s(ghVar);
    }
}
