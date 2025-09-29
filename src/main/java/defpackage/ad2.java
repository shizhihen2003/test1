package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import defpackage.e50;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ad2 extends oc {
    public final StringBuilder D;
    public final RectF E;
    public final Matrix F;
    public final Paint G;
    public final Paint H;
    public final Map I;
    public final q41 J;
    public final List K;
    public final zc2 L;
    public final x51 M;
    public final w41 N;
    public mc O;
    public mc P;
    public mc Q;
    public mc R;
    public mc S;
    public mc T;
    public mc U;
    public mc V;
    public mc W;
    public mc X;

    public class a extends Paint {
        public a(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    public class b extends Paint {
        public b(int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e50.a.values().length];
            a = iArr;
            try {
                iArr[e50.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e50.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e50.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class d {
        public String a;
        public float b;

        public d() {
            this.a = "";
            this.b = 0.0f;
        }

        public void c(String str, float f) {
            this.a = str;
            this.b = f;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public ad2(x51 x51Var, v01 v01Var) {
        t4 t4Var;
        t4 t4Var2;
        s4 s4Var;
        s4 s4Var2;
        super(x51Var, v01Var);
        this.D = new StringBuilder(2);
        this.E = new RectF();
        this.F = new Matrix();
        this.G = new a(1);
        this.H = new b(1);
        this.I = new HashMap();
        this.J = new q41();
        this.K = new ArrayList();
        this.M = x51Var;
        this.N = v01Var.b();
        zc2 zc2VarA = v01Var.s().a();
        this.L = zc2VarA;
        zc2VarA.a(this);
        j(zc2VarA);
        d5 d5VarT = v01Var.t();
        if (d5VarT != null && (s4Var2 = d5VarT.a) != null) {
            mc mcVarA = s4Var2.a();
            this.O = mcVarA;
            mcVarA.a(this);
            j(this.O);
        }
        if (d5VarT != null && (s4Var = d5VarT.b) != null) {
            mc mcVarA2 = s4Var.a();
            this.Q = mcVarA2;
            mcVarA2.a(this);
            j(this.Q);
        }
        if (d5VarT != null && (t4Var2 = d5VarT.c) != null) {
            mc mcVarA3 = t4Var2.a();
            this.S = mcVarA3;
            mcVarA3.a(this);
            j(this.S);
        }
        if (d5VarT == null || (t4Var = d5VarT.d) == null) {
            return;
        }
        mc mcVarA4 = t4Var.a();
        this.U = mcVarA4;
        mcVarA4.a(this);
        j(this.U);
    }

    public final String P(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!d0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.J.c(j)) {
            return (String) this.J.e(j);
        }
        this.D.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.D.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.D.toString();
        this.J.j(j, string);
        return string;
    }

    public final void Q(e50 e50Var, int i) {
        mc mcVar = this.P;
        if (mcVar != null) {
            this.G.setColor(((Integer) mcVar.h()).intValue());
        } else {
            mc mcVar2 = this.O;
            if (mcVar2 != null) {
                this.G.setColor(((Integer) mcVar2.h()).intValue());
            } else {
                this.G.setColor(e50Var.h);
            }
        }
        mc mcVar3 = this.R;
        if (mcVar3 != null) {
            this.H.setColor(((Integer) mcVar3.h()).intValue());
        } else {
            mc mcVar4 = this.Q;
            if (mcVar4 != null) {
                this.H.setColor(((Integer) mcVar4.h()).intValue());
            } else {
                this.H.setColor(e50Var.i);
            }
        }
        int iIntValue = ((((this.x.h() == null ? 100 : ((Integer) this.x.h().h()).intValue()) * JfifUtil.MARKER_FIRST_BYTE) / 100) * i) / JfifUtil.MARKER_FIRST_BYTE;
        this.G.setAlpha(iIntValue);
        this.H.setAlpha(iIntValue);
        mc mcVar5 = this.T;
        if (mcVar5 != null) {
            this.H.setStrokeWidth(((Float) mcVar5.h()).floatValue());
            return;
        }
        mc mcVar6 = this.S;
        if (mcVar6 != null) {
            this.H.setStrokeWidth(((Float) mcVar6.h()).floatValue());
        } else {
            this.H.setStrokeWidth(e50Var.j * gk2.e());
        }
    }

    public final void R(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final void S(xf0 xf0Var, float f, e50 e50Var, Canvas canvas) {
        List listA0 = a0(xf0Var);
        for (int i = 0; i < listA0.size(); i++) {
            Path pathB = ((gw) listA0.get(i)).b();
            pathB.computeBounds(this.E, false);
            this.F.reset();
            this.F.preTranslate(0.0f, (-e50Var.g) * gk2.e());
            this.F.preScale(f, f);
            pathB.transform(this.F);
            if (e50Var.k) {
                V(pathB, this.G, canvas);
                V(pathB, this.H, canvas);
            } else {
                V(pathB, this.H, canvas);
                V(pathB, this.G, canvas);
            }
        }
    }

    public final void T(String str, e50 e50Var, Canvas canvas) {
        if (e50Var.k) {
            R(str, this.G, canvas);
            R(str, this.H, canvas);
        } else {
            R(str, this.H, canvas);
            R(str, this.G, canvas);
        }
    }

    public final void U(String str, e50 e50Var, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strP = P(str, length);
            length += strP.length();
            T(strP, e50Var, canvas);
            canvas.translate(this.G.measureText(strP) + f, 0.0f);
        }
    }

    public final void V(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final void W(String str, e50 e50Var, uf0 uf0Var, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            xf0 xf0Var = (xf0) this.N.c().f(xf0.c(str.charAt(i), uf0Var.a(), uf0Var.c()));
            if (xf0Var != null) {
                S(xf0Var, f2, e50Var, canvas);
                canvas.translate((((float) xf0Var.b()) * f2 * gk2.e()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X(defpackage.e50 r19, defpackage.uf0 r20, android.graphics.Canvas r21) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            android.graphics.Typeface r0 = r7.c0(r9)
            if (r0 != 0) goto Lf
            return
        Lf:
            java.lang.String r1 = r8.a
            x51 r2 = r7.M
            r2.W()
            android.graphics.Paint r2 = r7.G
            r2.setTypeface(r0)
            mc r0 = r7.W
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.h()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L2c
        L2a:
            float r0 = r8.c
        L2c:
            android.graphics.Paint r2 = r7.G
            float r3 = defpackage.gk2.e()
            float r3 = r3 * r0
            r2.setTextSize(r3)
            android.graphics.Paint r2 = r7.H
            android.graphics.Paint r3 = r7.G
            android.graphics.Typeface r3 = r3.getTypeface()
            r2.setTypeface(r3)
            android.graphics.Paint r2 = r7.H
            android.graphics.Paint r3 = r7.G
            float r3 = r3.getTextSize()
            r2.setTextSize(r3)
            int r2 = r8.e
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            mc r3 = r7.V
            if (r3 == 0) goto L62
            java.lang.Object r3 = r3.h()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L60:
            float r2 = r2 + r3
            goto L71
        L62:
            mc r3 = r7.U
            if (r3 == 0) goto L71
            java.lang.Object r3 = r3.h()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L60
        L71:
            float r3 = defpackage.gk2.e()
            float r2 = r2 * r3
            float r2 = r2 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r11 = r2 / r0
            java.util.List r12 = r7.b0(r1)
            int r13 = r12.size()
            r14 = 0
            r0 = -1
            r15 = r0
            r6 = r14
        L87:
            if (r6 >= r13) goto Ld3
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r8.m
            if (r0 != 0) goto L97
            r0 = 0
        L95:
            r2 = r0
            goto L9a
        L97:
            float r0 = r0.x
            goto L95
        L9a:
            r4 = 0
            r16 = 0
            r0 = r18
            r3 = r20
            r5 = r11
            r17 = r6
            r6 = r16
            java.util.List r0 = r0.f0(r1, r2, r3, r4, r5, r6)
            r1 = r14
        Lab:
            int r2 = r0.size()
            if (r1 >= r2) goto Ld0
            java.lang.Object r2 = r0.get(r1)
            ad2$d r2 = (ad2.d) r2
            int r15 = r15 + 1
            r21.save()
            float r3 = ad2.d.a(r2)
            r7.e0(r10, r8, r15, r3)
            java.lang.String r2 = ad2.d.b(r2)
            r7.U(r2, r8, r10, r11)
            r21.restore()
            int r1 = r1 + 1
            goto Lab
        Ld0:
            int r6 = r17 + 1
            goto L87
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad2.X(e50, uf0, android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y(defpackage.e50 r21, android.graphics.Matrix r22, defpackage.uf0 r23, android.graphics.Canvas r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            mc r0 = r8.W
            if (r0 == 0) goto L13
            java.lang.Object r0 = r0.h()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L15
        L13:
            float r0 = r9.c
        L15:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r10 = r0 / r1
            float r11 = defpackage.gk2.g(r22)
            java.lang.String r0 = r9.a
            java.util.List r12 = r8.b0(r0)
            int r13 = r12.size()
            int r0 = r9.e
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = r0 / r1
            mc r1 = r8.V
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r1.h()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L3b:
            float r0 = r0 + r1
        L3c:
            r14 = r0
            goto L4d
        L3e:
            mc r1 = r8.U
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r1.h()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L3b
        L4d:
            r15 = 0
            r0 = -1
            r7 = r0
            r6 = r15
        L51:
            if (r6 >= r13) goto Lb2
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r9.m
            if (r0 != 0) goto L61
            r0 = 0
        L5f:
            r2 = r0
            goto L64
        L61:
            float r0 = r0.x
            goto L5f
        L64:
            r16 = 1
            r0 = r20
            r3 = r23
            r4 = r10
            r5 = r14
            r17 = r6
            r6 = r16
            java.util.List r6 = r0.f0(r1, r2, r3, r4, r5, r6)
            r5 = r15
        L75:
            int r0 = r6.size()
            if (r5 >= r0) goto Laf
            java.lang.Object r0 = r6.get(r5)
            ad2$d r0 = (ad2.d) r0
            int r7 = r7 + 1
            r24.save()
            float r1 = ad2.d.a(r0)
            r4 = r24
            r8.e0(r4, r9, r7, r1)
            java.lang.String r1 = ad2.d.b(r0)
            r0 = r20
            r2 = r21
            r3 = r23
            r16 = r5
            r5 = r11
            r18 = r6
            r6 = r10
            r19 = r7
            r7 = r14
            r0.W(r1, r2, r3, r4, r5, r6, r7)
            r24.restore()
            int r5 = r16 + 1
            r6 = r18
            r7 = r19
            goto L75
        Laf:
            int r6 = r17 + 1
            goto L51
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad2.Y(e50, android.graphics.Matrix, uf0, android.graphics.Canvas):void");
    }

    public final d Z(int i) {
        for (int size = this.K.size(); size < i; size++) {
            this.K.add(new d(null));
        }
        return (d) this.K.get(i - 1);
    }

    public final List a0(xf0 xf0Var) {
        if (this.I.containsKey(xf0Var)) {
            return (List) this.I.get(xf0Var);
        }
        List listA = xf0Var.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new gw(this.M, this, (f32) listA.get(i), this.N));
        }
        this.I.put(xf0Var, arrayList);
        return arrayList;
    }

    public final List b0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\r").split("\r"));
    }

    public final Typeface c0(uf0 uf0Var) {
        Typeface typeface;
        mc mcVar = this.X;
        if (mcVar != null && (typeface = (Typeface) mcVar.h()) != null) {
            return typeface;
        }
        Typeface typefaceX = this.M.X(uf0Var);
        return typefaceX != null ? typefaceX : uf0Var.d();
    }

    public final boolean d0(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    @Override // defpackage.oc, defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.N.b().width(), this.N.b().height());
    }

    public final void e0(Canvas canvas, e50 e50Var, int i, float f) {
        PointF pointF = e50Var.l;
        PointF pointF2 = e50Var.m;
        float fE = gk2.e();
        float f2 = (i * e50Var.f * fE) + (pointF == null ? 0.0f : (e50Var.f * fE) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = c.a[e50Var.d.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    public final List f0(String str, float f, uf0 uf0Var, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                xf0 xf0Var = (xf0) this.N.c().f(xf0.c(cCharAt, uf0Var.a(), uf0Var.c()));
                if (xf0Var != null) {
                    fMeasureText = ((float) xf0Var.b()) * f2 * gk2.e();
                }
            } else {
                fMeasureText = this.G.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                d dVarZ = Z(i);
                if (i3 == i2) {
                    dVarZ.c(str.substring(i2, i4).trim(), (f4 - f7) - ((r9.length() - r7.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    dVarZ.c(str.substring(i2, i3 - 1).trim(), ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            Z(i).c(str.substring(i2), f4);
        }
        return this.K.subList(0, i);
    }

    @Override // defpackage.oc, defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        super.g(obj, m61Var);
        if (obj == f61.a) {
            mc mcVar = this.P;
            if (mcVar != null) {
                H(mcVar);
            }
            if (m61Var == null) {
                this.P = null;
                return;
            }
            jk2 jk2Var = new jk2(m61Var);
            this.P = jk2Var;
            jk2Var.a(this);
            j(this.P);
            return;
        }
        if (obj == f61.b) {
            mc mcVar2 = this.R;
            if (mcVar2 != null) {
                H(mcVar2);
            }
            if (m61Var == null) {
                this.R = null;
                return;
            }
            jk2 jk2Var2 = new jk2(m61Var);
            this.R = jk2Var2;
            jk2Var2.a(this);
            j(this.R);
            return;
        }
        if (obj == f61.s) {
            mc mcVar3 = this.T;
            if (mcVar3 != null) {
                H(mcVar3);
            }
            if (m61Var == null) {
                this.T = null;
                return;
            }
            jk2 jk2Var3 = new jk2(m61Var);
            this.T = jk2Var3;
            jk2Var3.a(this);
            j(this.T);
            return;
        }
        if (obj == f61.t) {
            mc mcVar4 = this.V;
            if (mcVar4 != null) {
                H(mcVar4);
            }
            if (m61Var == null) {
                this.V = null;
                return;
            }
            jk2 jk2Var4 = new jk2(m61Var);
            this.V = jk2Var4;
            jk2Var4.a(this);
            j(this.V);
            return;
        }
        if (obj == f61.F) {
            mc mcVar5 = this.W;
            if (mcVar5 != null) {
                H(mcVar5);
            }
            if (m61Var == null) {
                this.W = null;
                return;
            }
            jk2 jk2Var5 = new jk2(m61Var);
            this.W = jk2Var5;
            jk2Var5.a(this);
            j(this.W);
            return;
        }
        if (obj != f61.M) {
            if (obj == f61.O) {
                this.L.q(m61Var);
                return;
            }
            return;
        }
        mc mcVar6 = this.X;
        if (mcVar6 != null) {
            H(mcVar6);
        }
        if (m61Var == null) {
            this.X = null;
            return;
        }
        jk2 jk2Var6 = new jk2(m61Var);
        this.X = jk2Var6;
        jk2Var6.a(this);
        j(this.X);
    }

    @Override // defpackage.oc
    public void u(Canvas canvas, Matrix matrix, int i) {
        e50 e50Var = (e50) this.L.h();
        uf0 uf0Var = (uf0) this.N.g().get(e50Var.b);
        if (uf0Var == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        Q(e50Var, i);
        if (this.M.d1()) {
            Y(e50Var, matrix, uf0Var, canvas);
        } else {
            X(e50Var, uf0Var, canvas);
        }
        canvas.restore();
    }
}
