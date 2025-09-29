package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import com.facebook.react.uimanager.ViewProps;
import defpackage.an2;
import defpackage.km2;
import defpackage.xm2;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ac1 {
    public HashMap B;
    public HashMap C;
    public HashMap D;
    public c01[] E;
    public int F;
    public int G;
    public View H;
    public int I;
    public float J;
    public Interpolator K;
    public boolean L;
    public View b;
    public int c;
    public String e;
    public vy[] k;
    public vy l;
    public float p;
    public float q;
    public int[] r;
    public double[] s;
    public double[] t;
    public String[] u;
    public int[] v;
    public Rect a = new Rect();
    public boolean d = false;
    public int f = -1;
    public dc1 g = new dc1();
    public dc1 h = new dc1();
    public zb1 i = new zb1();
    public zb1 j = new zb1();
    public float m = Float.NaN;
    public float n = 0.0f;
    public float o = 1.0f;
    public int w = 4;
    public float[] x = new float[4];
    public ArrayList y = new ArrayList();
    public float[] z = new float[1];
    public ArrayList A = new ArrayList();

    public class a implements Interpolator {
        public final /* synthetic */ h70 a;

        public a(h70 h70Var) {
            this.a = h70Var;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.a.a(f);
        }
    }

    public ac1(View view) {
        int i = pz0.f;
        this.F = i;
        this.G = i;
        this.H = null;
        this.I = i;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        H(view);
    }

    public static Interpolator p(Context context, int i, String str, int i2) {
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, i2);
        }
        if (i == -1) {
            return new a(h70.c(str));
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    public void A(Rect rect, Rect rect2, int i, int i2, int i3) {
        if (i == 1) {
            int i4 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i3 - ((i4 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i == 2) {
            int i5 = rect.left + rect.right;
            rect2.left = i2 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i5 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i == 3) {
            int i6 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i6 / 2);
            rect2.top = i3 - ((i6 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i != 4) {
            return;
        }
        int i7 = rect.left + rect.right;
        rect2.left = i2 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i7 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    public void B(View view) {
        dc1 dc1Var = this.g;
        dc1Var.c = 0.0f;
        dc1Var.d = 0.0f;
        this.L = true;
        dc1Var.p(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.h.p(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.i.i(view);
        this.j.i(view);
    }

    public void C(Rect rect, b bVar, int i, int i2) {
        int i3 = bVar.d;
        if (i3 != 0) {
            A(rect, this.a, i3, i, i2);
            rect = this.a;
        }
        dc1 dc1Var = this.h;
        dc1Var.c = 1.0f;
        dc1Var.d = 1.0f;
        y(dc1Var);
        this.h.p(rect.left, rect.top, rect.width(), rect.height());
        this.h.a(bVar.z(this.c));
        this.j.h(rect, bVar, i3, this.c);
    }

    public void D(int i) {
        this.F = i;
    }

    public void E(View view) {
        dc1 dc1Var = this.g;
        dc1Var.c = 0.0f;
        dc1Var.d = 0.0f;
        dc1Var.p(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.i.i(view);
    }

    public void F(ym2 ym2Var, View view, int i, int i2, int i3) {
        dc1 dc1Var = this.g;
        dc1Var.c = 0.0f;
        dc1Var.d = 0.0f;
        Rect rect = new Rect();
        if (i == 1 || i == 2) {
            throw null;
        }
        this.g.p(rect.left, rect.top, rect.width(), rect.height());
        throw null;
    }

    public void G(Rect rect, b bVar, int i, int i2) {
        int i3 = bVar.d;
        if (i3 != 0) {
            A(rect, this.a, i3, i, i2);
        }
        dc1 dc1Var = this.g;
        dc1Var.c = 0.0f;
        dc1Var.d = 0.0f;
        y(dc1Var);
        this.g.p(rect.left, rect.top, rect.width(), rect.height());
        b.a aVarZ = bVar.z(this.c);
        this.g.a(aVarZ);
        this.m = aVarZ.d.g;
        this.i.h(rect, bVar, i3, this.c);
        this.G = aVarZ.f.i;
        b.c cVar = aVarZ.d;
        this.I = cVar.k;
        this.J = cVar.j;
        Context context = this.b.getContext();
        b.c cVar2 = aVarZ.d;
        this.K = p(context, cVar2.m, cVar2.l, cVar2.n);
    }

    public void H(View view) {
        this.b = view;
        this.c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.e = ((ConstraintLayout.b) layoutParams).a();
        }
    }

    public void I(int i, int i2, float f, long j) {
        String[] strArr;
        double[][] dArr;
        androidx.constraintlayout.widget.a aVar;
        an2 an2VarG;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        xm2 xm2VarG;
        androidx.constraintlayout.widget.a aVar3;
        new HashSet();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashMap map = new HashMap();
        int i3 = this.F;
        if (i3 != pz0.f) {
            this.g.n = i3;
        }
        this.i.f(this.j, hashSet2);
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                pz0 pz0Var = (pz0) it.next();
                if (pz0Var instanceof zz0) {
                    zz0 zz0Var = (zz0) pz0Var;
                    w(new dc1(i, i2, zz0Var, this.g, this.h));
                    int i4 = zz0Var.g;
                    if (i4 != pz0.f) {
                        this.f = i4;
                    }
                } else {
                    pz0Var.h(map);
                    pz0Var.d(hashSet2);
                }
            }
        }
        if (!hashSet2.isEmpty()) {
            this.C = new HashMap();
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    Iterator it3 = this.A.iterator();
                    while (it3.hasNext()) {
                        pz0 pz0Var2 = (pz0) it3.next();
                        HashMap map2 = pz0Var2.e;
                        if (map2 != null && (aVar3 = (androidx.constraintlayout.widget.a) map2.get(str2)) != null) {
                            sparseArray.append(pz0Var2.a, aVar3);
                        }
                    }
                    xm2VarG = xm2.f(str, sparseArray);
                } else {
                    xm2VarG = xm2.g(str);
                }
                if (xm2VarG != null) {
                    xm2VarG.d(str);
                    this.C.put(str, xm2VarG);
                }
            }
            ArrayList arrayList2 = this.A;
            if (arrayList2 != null) {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    pz0 pz0Var3 = (pz0) it4.next();
                    if (pz0Var3 instanceof qz0) {
                        pz0Var3.a(this.C);
                    }
                }
            }
            this.i.a(this.C, 0);
            this.j.a(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = (Integer) map.get(str3)) == null) ? 0 : num.intValue();
                a62 a62Var = (a62) this.C.get(str3);
                if (a62Var != null) {
                    a62Var.e(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap();
            }
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String str4 = (String) it5.next();
                if (!this.B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        Iterator it6 = this.A.iterator();
                        while (it6.hasNext()) {
                            pz0 pz0Var4 = (pz0) it6.next();
                            HashMap map3 = pz0Var4.e;
                            if (map3 != null && (aVar2 = (androidx.constraintlayout.widget.a) map3.get(str5)) != null) {
                                sparseArray2.append(pz0Var4.a, aVar2);
                            }
                        }
                        an2VarG = an2.f(str4, sparseArray2);
                    } else {
                        an2VarG = an2.g(str4, j);
                    }
                    if (an2VarG != null) {
                        an2VarG.c(str4);
                        this.B.put(str4, an2VarG);
                    }
                }
            }
            ArrayList arrayList3 = this.A;
            if (arrayList3 != null) {
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                }
            }
            for (String str6 : this.B.keySet()) {
                ((an2) this.B.get(str6)).d(map.containsKey(str6) ? ((Integer) map.get(str6)).intValue() : 0);
            }
        }
        int size = this.y.size();
        int i5 = size + 2;
        dc1[] dc1VarArr = new dc1[i5];
        dc1VarArr[0] = this.g;
        dc1VarArr[size + 1] = this.h;
        if (this.y.size() > 0 && this.f == -1) {
            this.f = 0;
        }
        Iterator it8 = this.y.iterator();
        int i6 = 1;
        while (it8.hasNext()) {
            dc1VarArr[i6] = (dc1) it8.next();
            i6++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.h.s.keySet()) {
            if (this.g.s.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.u = strArr2;
        this.v = new int[strArr2.length];
        int i7 = 0;
        while (true) {
            strArr = this.u;
            if (i7 >= strArr.length) {
                break;
            }
            String str8 = strArr[i7];
            this.v[i7] = 0;
            int i8 = 0;
            while (true) {
                if (i8 >= i5) {
                    break;
                }
                if (dc1VarArr[i8].s.containsKey(str8) && (aVar = (androidx.constraintlayout.widget.a) dc1VarArr[i8].s.get(str8)) != null) {
                    int[] iArr = this.v;
                    iArr[i7] = iArr[i7] + aVar.g();
                    break;
                }
                i8++;
            }
            i7++;
        }
        boolean z = dc1VarArr[0].n != pz0.f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i9 = 1; i9 < i5; i9++) {
            dc1VarArr[i9].d(dc1VarArr[i9 - 1], zArr, this.u, z);
        }
        int i10 = 0;
        for (int i11 = 1; i11 < length; i11++) {
            if (zArr[i11]) {
                i10++;
            }
        }
        this.r = new int[i10];
        int iMax = Math.max(2, i10);
        this.s = new double[iMax];
        this.t = new double[iMax];
        int i12 = 0;
        for (int i13 = 1; i13 < length; i13++) {
            if (zArr[i13]) {
                this.r[i12] = i13;
                i12++;
            }
        }
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, this.r.length);
        double[] dArr3 = new double[i5];
        for (int i14 = 0; i14 < i5; i14++) {
            dc1VarArr[i14].e(dArr2[i14], this.r);
            dArr3[i14] = dc1VarArr[i14].c;
        }
        int i15 = 0;
        while (true) {
            int[] iArr2 = this.r;
            if (i15 >= iArr2.length) {
                break;
            }
            if (iArr2[i15] < dc1.x.length) {
                String str9 = dc1.x[this.r[i15]] + " [";
                for (int i16 = 0; i16 < i5; i16++) {
                    str9 = str9 + dArr2[i16][i15];
                }
            }
            i15++;
        }
        this.k = new vy[this.u.length + 1];
        int i17 = 0;
        while (true) {
            String[] strArr3 = this.u;
            if (i17 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i17];
            double[] dArr4 = null;
            int i18 = 0;
            int i19 = 0;
            double[][] dArr5 = null;
            while (i18 < i5) {
                if (dc1VarArr[i18].k(str10)) {
                    if (dArr5 == null) {
                        dArr4 = new double[i5];
                        dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, dc1VarArr[i18].i(str10));
                    }
                    dc1 dc1Var = dc1VarArr[i18];
                    dArr = dArr2;
                    dArr4[i19] = dc1Var.c;
                    dc1Var.h(str10, dArr5[i19], 0);
                    i19++;
                } else {
                    dArr = dArr2;
                }
                i18++;
                dArr2 = dArr;
            }
            i17++;
            this.k[i17] = vy.a(this.f, Arrays.copyOf(dArr4, i19), (double[][]) Arrays.copyOf(dArr5, i19));
            dArr2 = dArr2;
        }
        this.k[0] = vy.a(this.f, dArr3, dArr2);
        if (dc1VarArr[0].n != pz0.f) {
            int[] iArr3 = new int[i5];
            double[] dArr6 = new double[i5];
            double[][] dArr7 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, 2);
            for (int i20 = 0; i20 < i5; i20++) {
                iArr3[i20] = dc1VarArr[i20].n;
                dArr6[i20] = r9.c;
                double[] dArr8 = dArr7[i20];
                dArr8[0] = r9.e;
                dArr8[1] = r9.f;
            }
            this.l = vy.b(iArr3, dArr6, dArr7);
        }
        this.D = new HashMap();
        if (this.A != null) {
            Iterator it9 = hashSet3.iterator();
            float fS = Float.NaN;
            while (it9.hasNext()) {
                String str11 = (String) it9.next();
                km2 km2VarF = km2.f(str11);
                if (km2VarF != null) {
                    if (km2VarF.e() && Float.isNaN(fS)) {
                        fS = s();
                    }
                    km2VarF.c(str11);
                    this.D.put(str11, km2VarF);
                }
            }
            Iterator it10 = this.A.iterator();
            while (it10.hasNext()) {
            }
            Iterator it11 = this.D.values().iterator();
            while (it11.hasNext()) {
                ((km2) it11.next()).d(fS);
            }
        }
    }

    public void J(ac1 ac1Var) {
        this.g.s(ac1Var, ac1Var.g);
        this.h.s(ac1Var, ac1Var.h);
    }

    public void a(pz0 pz0Var) {
        this.A.add(pz0Var);
    }

    public void b(ArrayList arrayList) {
        this.A.addAll(arrayList);
    }

    public int c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrH = this.k[0].h();
        if (iArr != null) {
            Iterator it = this.y.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = ((dc1) it.next()).t;
                i++;
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < dArrH.length; i3++) {
            this.k[0].d(dArrH[i3], this.s);
            this.g.f(dArrH[i3], this.r, this.s, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public void d(float[] fArr, int i) {
        double dA;
        float f = 1.0f;
        float f2 = 1.0f / (i - 1);
        HashMap map = this.C;
        a62 a62Var = map == null ? null : (a62) map.get("translationX");
        HashMap map2 = this.C;
        a62 a62Var2 = map2 == null ? null : (a62) map2.get("translationY");
        HashMap map3 = this.D;
        km2 km2Var = map3 == null ? null : (km2) map3.get("translationX");
        HashMap map4 = this.D;
        km2 km2Var2 = map4 != null ? (km2) map4.get("translationY") : null;
        int i2 = 0;
        while (i2 < i) {
            float fMin = i2 * f2;
            float f3 = this.o;
            float f4 = 0.0f;
            if (f3 != f) {
                float f5 = this.n;
                if (fMin < f5) {
                    fMin = 0.0f;
                }
                if (fMin > f5 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f5) * f3, f);
                }
            }
            float f6 = fMin;
            double d = f6;
            h70 h70Var = this.g.a;
            Iterator it = this.y.iterator();
            float f7 = Float.NaN;
            while (it.hasNext()) {
                dc1 dc1Var = (dc1) it.next();
                h70 h70Var2 = dc1Var.a;
                double d2 = d;
                if (h70Var2 != null) {
                    float f8 = dc1Var.c;
                    if (f8 < f6) {
                        f4 = f8;
                        h70Var = h70Var2;
                    } else if (Float.isNaN(f7)) {
                        f7 = dc1Var.c;
                    }
                }
                d = d2;
            }
            double d3 = d;
            if (h70Var != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                dA = (((float) h70Var.a((f6 - f4) / r16)) * (f7 - f4)) + f4;
            } else {
                dA = d3;
            }
            this.k[0].d(dA, this.s);
            vy vyVar = this.l;
            if (vyVar != null) {
                double[] dArr = this.s;
                if (dArr.length > 0) {
                    vyVar.d(dA, dArr);
                }
            }
            int i3 = i2 * 2;
            int i4 = i2;
            this.g.f(dA, this.r, this.s, fArr, i3);
            if (km2Var != null) {
                fArr[i3] = fArr[i3] + km2Var.a(f6);
            } else if (a62Var != null) {
                fArr[i3] = fArr[i3] + a62Var.a(f6);
            }
            if (km2Var2 != null) {
                int i5 = i3 + 1;
                fArr[i5] = fArr[i5] + km2Var2.a(f6);
            } else if (a62Var2 != null) {
                int i6 = i3 + 1;
                fArr[i6] = fArr[i6] + a62Var2.a(f6);
            }
            i2 = i4 + 1;
            f = 1.0f;
        }
    }

    public void e(float f, float[] fArr, int i) {
        this.k[0].d(g(f, null), this.s);
        this.g.j(this.r, this.s, fArr, i);
    }

    public void f(boolean z) {
        c01[] c01VarArr;
        if (!"button".equals(sz.d(this.b)) || (c01VarArr = this.E) == null || c01VarArr.length <= 0) {
            return;
        }
        c01 c01Var = c01VarArr[0];
        throw null;
    }

    public final float g(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.o;
            if (f3 != 1.0d) {
                float f4 = this.n;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        h70 h70Var = this.g.a;
        Iterator it = this.y.iterator();
        float f5 = Float.NaN;
        while (it.hasNext()) {
            dc1 dc1Var = (dc1) it.next();
            h70 h70Var2 = dc1Var.a;
            if (h70Var2 != null) {
                float f6 = dc1Var.c;
                if (f6 < f) {
                    h70Var = h70Var2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = dc1Var.c;
                }
            }
        }
        if (h70Var != null) {
            float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f7;
            f = (((float) h70Var.a(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) h70Var.b(d);
            }
        }
        return f;
    }

    public int h() {
        return this.g.p;
    }

    public void i(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.k[0].d(d, dArr);
        this.k[0].g(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.g.g(d, this.r, dArr, fArr, dArr2, fArr2);
    }

    public float j() {
        return this.p;
    }

    public float k() {
        return this.q;
    }

    public void l(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float fG = g(f, this.z);
        vy[] vyVarArr = this.k;
        int i = 0;
        if (vyVarArr == null) {
            dc1 dc1Var = this.h;
            float f4 = dc1Var.e;
            dc1 dc1Var2 = this.g;
            float f5 = f4 - dc1Var2.e;
            float f6 = dc1Var.f - dc1Var2.f;
            float f7 = (dc1Var.g - dc1Var2.g) + f5;
            float f8 = (dc1Var.i - dc1Var2.i) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = fG;
        vyVarArr[0].g(d, this.t);
        this.k[0].d(d, this.s);
        float f9 = this.z[0];
        while (true) {
            dArr = this.t;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * f9;
            i++;
        }
        vy vyVar = this.l;
        if (vyVar == null) {
            this.g.q(f2, f3, fArr, this.r, dArr, this.s);
            return;
        }
        double[] dArr2 = this.s;
        if (dArr2.length > 0) {
            vyVar.d(d, dArr2);
            this.l.g(d, this.t);
            this.g.q(f2, f3, fArr, this.r, this.t, this.s);
        }
    }

    public int m() {
        int iMax = this.g.b;
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((dc1) it.next()).b);
        }
        return Math.max(iMax, this.h.b);
    }

    public float n() {
        return this.h.e;
    }

    public float o() {
        return this.h.f;
    }

    public dc1 q(int i) {
        return (dc1) this.y.get(i);
    }

    public void r(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float fG = g(f, this.z);
        HashMap map = this.C;
        a62 a62Var = map == null ? null : (a62) map.get("translationX");
        HashMap map2 = this.C;
        a62 a62Var2 = map2 == null ? null : (a62) map2.get("translationY");
        HashMap map3 = this.C;
        a62 a62Var3 = map3 == null ? null : (a62) map3.get(ViewProps.ROTATION);
        HashMap map4 = this.C;
        a62 a62Var4 = map4 == null ? null : (a62) map4.get(ViewProps.SCALE_X);
        HashMap map5 = this.C;
        a62 a62Var5 = map5 == null ? null : (a62) map5.get(ViewProps.SCALE_Y);
        HashMap map6 = this.D;
        km2 km2Var = map6 == null ? null : (km2) map6.get("translationX");
        HashMap map7 = this.D;
        km2 km2Var2 = map7 == null ? null : (km2) map7.get("translationY");
        HashMap map8 = this.D;
        km2 km2Var3 = map8 == null ? null : (km2) map8.get(ViewProps.ROTATION);
        HashMap map9 = this.D;
        km2 km2Var4 = map9 == null ? null : (km2) map9.get(ViewProps.SCALE_X);
        HashMap map10 = this.D;
        km2 km2Var5 = map10 != null ? (km2) map10.get(ViewProps.SCALE_Y) : null;
        qk2 qk2Var = new qk2();
        qk2Var.b();
        qk2Var.d(a62Var3, fG);
        qk2Var.h(a62Var, a62Var2, fG);
        qk2Var.f(a62Var4, a62Var5, fG);
        qk2Var.c(km2Var3, fG);
        qk2Var.g(km2Var, km2Var2, fG);
        qk2Var.e(km2Var4, km2Var5, fG);
        vy vyVar = this.l;
        if (vyVar != null) {
            double[] dArr = this.s;
            if (dArr.length > 0) {
                double d = fG;
                vyVar.d(d, dArr);
                this.l.g(d, this.t);
                this.g.q(f2, f3, fArr, this.r, this.t, this.s);
            }
            qk2Var.a(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.k == null) {
            dc1 dc1Var = this.h;
            float f4 = dc1Var.e;
            dc1 dc1Var2 = this.g;
            float f5 = f4 - dc1Var2.e;
            km2 km2Var6 = km2Var5;
            float f6 = dc1Var.f - dc1Var2.f;
            km2 km2Var7 = km2Var4;
            float f7 = (dc1Var.g - dc1Var2.g) + f5;
            float f8 = (dc1Var.i - dc1Var2.i) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            qk2Var.b();
            qk2Var.d(a62Var3, fG);
            qk2Var.h(a62Var, a62Var2, fG);
            qk2Var.f(a62Var4, a62Var5, fG);
            qk2Var.c(km2Var3, fG);
            qk2Var.g(km2Var, km2Var2, fG);
            qk2Var.e(km2Var7, km2Var6, fG);
            qk2Var.a(f2, f3, i, i2, fArr);
            return;
        }
        double dG = g(fG, this.z);
        this.k[0].g(dG, this.t);
        this.k[0].d(dG, this.s);
        float f9 = this.z[0];
        while (true) {
            double[] dArr2 = this.t;
            if (i3 >= dArr2.length) {
                this.g.q(f2, f3, fArr, this.r, dArr2, this.s);
                qk2Var.a(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * f9;
                i3++;
            }
        }
    }

    public final float s() {
        char c;
        float fHypot;
        float[] fArr = new float[2];
        float f = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        float f2 = 0.0f;
        int i = 0;
        while (i < 100) {
            float f3 = i * f;
            double dA = f3;
            h70 h70Var = this.g.a;
            Iterator it = this.y.iterator();
            float f4 = Float.NaN;
            float f5 = 0.0f;
            while (it.hasNext()) {
                dc1 dc1Var = (dc1) it.next();
                h70 h70Var2 = dc1Var.a;
                if (h70Var2 != null) {
                    float f6 = dc1Var.c;
                    if (f6 < f3) {
                        h70Var = h70Var2;
                        f5 = f6;
                    } else if (Float.isNaN(f4)) {
                        f4 = dc1Var.c;
                    }
                }
            }
            if (h70Var != null) {
                if (Float.isNaN(f4)) {
                    f4 = 1.0f;
                }
                dA = (((float) h70Var.a((f3 - f5) / r17)) * (f4 - f5)) + f5;
            }
            this.k[0].d(dA, this.s);
            float f7 = f2;
            int i2 = i;
            this.g.f(dA, this.r, this.s, fArr, 0);
            if (i2 > 0) {
                c = 0;
                fHypot = (float) (f7 + Math.hypot(d2 - fArr[1], d - fArr[0]));
            } else {
                c = 0;
                fHypot = f7;
            }
            d = fArr[c];
            i = i2 + 1;
            f2 = fHypot;
            d2 = fArr[1];
        }
        return f2;
    }

    public float t() {
        return this.g.e;
    }

    public String toString() {
        return " start: x: " + this.g.e + " y: " + this.g.f + " end: x: " + this.h.e + " y: " + this.h.f;
    }

    public float u() {
        return this.g.f;
    }

    public View v() {
        return this.b;
    }

    public final void w(dc1 dc1Var) {
        if (Collections.binarySearch(this.y, dc1Var) == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(" KeyPath position \"");
            sb.append(dc1Var.d);
            sb.append("\" outside of range");
        }
        this.y.add((-r0) - 1, dc1Var);
    }

    public boolean x(View view, float f, long j, rz0 rz0Var) {
        boolean zI;
        an2.d dVar;
        int i;
        double d;
        int i2;
        float fG = g(f, null);
        int i3 = this.I;
        if (i3 != pz0.f) {
            float f2 = 1.0f / i3;
            float fFloor = ((float) Math.floor(fG / f2)) * f2;
            float f3 = (fG % f2) / f2;
            if (!Float.isNaN(this.J)) {
                f3 = (f3 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            fG = ((interpolator != null ? interpolator.getInterpolation(f3) : ((double) f3) > 0.5d ? 1.0f : 0.0f) * f2) + fFloor;
        }
        float f4 = fG;
        HashMap map = this.C;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((xm2) it.next()).h(view, f4);
            }
        }
        HashMap map2 = this.B;
        if (map2 != null) {
            boolean zH = false;
            dVar = null;
            for (an2 an2Var : map2.values()) {
                if (an2Var instanceof an2.d) {
                    dVar = (an2.d) an2Var;
                } else {
                    zH |= an2Var.h(view, f4, j, rz0Var);
                }
            }
            zI = zH;
        } else {
            zI = false;
            dVar = null;
        }
        vy[] vyVarArr = this.k;
        if (vyVarArr != null) {
            double d2 = f4;
            vyVarArr[0].d(d2, this.s);
            this.k[0].g(d2, this.t);
            vy vyVar = this.l;
            if (vyVar != null) {
                double[] dArr = this.s;
                if (dArr.length > 0) {
                    vyVar.d(d2, dArr);
                    this.l.g(d2, this.t);
                }
            }
            if (this.L) {
                d = d2;
                i2 = 1;
            } else {
                d = d2;
                i2 = 1;
                this.g.r(f4, view, this.r, this.s, this.t, null, this.d);
                this.d = false;
            }
            if (this.G != pz0.f) {
                if (this.H == null) {
                    this.H = ((View) view.getParent()).findViewById(this.G);
                }
                if (this.H != null) {
                    float top2 = (r1.getTop() + this.H.getBottom()) / 2.0f;
                    float left = (this.H.getLeft() + this.H.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        view.setPivotX(left - view.getLeft());
                        view.setPivotY(top2 - view.getTop());
                    }
                }
            }
            HashMap map3 = this.C;
            if (map3 != null) {
                for (a62 a62Var : map3.values()) {
                    if (a62Var instanceof xm2.d) {
                        double[] dArr2 = this.t;
                        if (dArr2.length > i2) {
                            ((xm2.d) a62Var).i(view, f4, dArr2[0], dArr2[i2]);
                        }
                    }
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.t;
                double d3 = dArr3[0];
                double d4 = dArr3[i2];
                i = 0;
                zI |= dVar.i(view, rz0Var, f4, j, d3, d4);
            } else {
                i = 0;
            }
            int i4 = 1;
            while (true) {
                vy[] vyVarArr2 = this.k;
                if (i4 >= vyVarArr2.length) {
                    break;
                }
                vyVarArr2[i4].e(d, this.x);
                az.b((androidx.constraintlayout.widget.a) this.g.s.get(this.u[i4 - 1]), view, this.x);
                i4++;
            }
            zb1 zb1Var = this.i;
            if (zb1Var.b == 0) {
                if (f4 <= 0.0f) {
                    view.setVisibility(zb1Var.c);
                } else if (f4 >= 1.0f) {
                    view.setVisibility(this.j.c);
                } else if (this.j.c != zb1Var.c) {
                    view.setVisibility(i);
                }
            }
            c01[] c01VarArr = this.E;
            if (c01VarArr != null && c01VarArr.length > 0) {
                c01 c01Var = c01VarArr[i];
                throw null;
            }
        } else {
            i = 0;
            dc1 dc1Var = this.g;
            float f5 = dc1Var.e;
            dc1 dc1Var2 = this.h;
            float f6 = f5 + ((dc1Var2.e - f5) * f4);
            float f7 = dc1Var.f;
            float f8 = f7 + ((dc1Var2.f - f7) * f4);
            float f9 = dc1Var.g;
            float f10 = dc1Var2.g;
            float f11 = dc1Var.i;
            float f12 = dc1Var2.i;
            float f13 = f6 + 0.5f;
            int i5 = (int) f13;
            float f14 = f8 + 0.5f;
            int i6 = (int) f14;
            int i7 = (int) (f13 + ((f10 - f9) * f4) + f9);
            int i8 = (int) (f14 + ((f12 - f11) * f4) + f11);
            int i9 = i7 - i5;
            int i10 = i8 - i6;
            if (f10 != f9 || f12 != f11 || this.d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                this.d = false;
            }
            view.layout(i5, i6, i7, i8);
        }
        HashMap map4 = this.D;
        if (map4 != null) {
            for (km2 km2Var : map4.values()) {
                if (km2Var instanceof km2.d) {
                    double[] dArr4 = this.t;
                    ((km2.d) km2Var).h(view, f4, dArr4[i], dArr4[1]);
                } else {
                    km2Var.g(view, f4);
                }
            }
        }
        return zI;
    }

    public final void y(dc1 dc1Var) {
        dc1Var.p((int) this.b.getX(), (int) this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    public void z() {
        this.d = true;
    }
}
