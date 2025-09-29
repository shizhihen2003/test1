package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import defpackage.v01;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class ev extends oc {
    public mc D;
    public final List E;
    public final RectF F;
    public final RectF G;
    public final Paint H;
    public float I;
    public boolean J;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v01.b.values().length];
            a = iArr;
            try {
                iArr[v01.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v01.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ev(x51 x51Var, v01 v01Var, List list, w41 w41Var) {
        int i;
        oc ocVar;
        super(x51Var, v01Var);
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Paint();
        this.J = true;
        t4 t4VarU = v01Var.u();
        if (t4VarU != null) {
            mc mcVarA = t4VarU.a();
            this.D = mcVarA;
            j(mcVarA);
            this.D.a(this);
        } else {
            this.D = null;
        }
        q41 q41Var = new q41(w41Var.k().size());
        int size = list.size() - 1;
        oc ocVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            v01 v01Var2 = (v01) list.get(size);
            oc ocVarV = oc.v(this, v01Var2, x51Var, w41Var);
            if (ocVarV != null) {
                q41Var.j(ocVarV.z().d(), ocVarV);
                if (ocVar2 != null) {
                    ocVar2.J(ocVarV);
                    ocVar2 = null;
                } else {
                    this.E.add(0, ocVarV);
                    int i2 = a.a[v01Var2.h().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        ocVar2 = ocVarV;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < q41Var.m(); i++) {
            oc ocVar3 = (oc) q41Var.e(q41Var.i(i));
            if (ocVar3 != null && (ocVar = (oc) q41Var.e(ocVar3.z().j())) != null) {
                ocVar3.L(ocVar);
            }
        }
    }

    @Override // defpackage.oc
    public void I(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            ((oc) this.E.get(i2)).h(wz0Var, i, list, wz0Var2);
        }
    }

    @Override // defpackage.oc
    public void K(boolean z) {
        super.K(z);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((oc) it.next()).K(z);
        }
    }

    @Override // defpackage.oc
    public void M(float f) {
        p01.b("CompositionLayer#setProgress");
        this.I = f;
        super.M(f);
        if (this.D != null) {
            f = ((((Float) this.D.h()).floatValue() * this.q.b().i()) - this.q.b().p()) / (this.p.G().e() + 0.01f);
        }
        if (this.D == null) {
            f -= this.q.r();
        }
        if (this.q.v() != 0.0f && !"__container".equals(this.q.i())) {
            f /= this.q.v();
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            ((oc) this.E.get(size)).M(f);
        }
        p01.c("CompositionLayer#setProgress");
    }

    public float P() {
        return this.I;
    }

    public void Q(boolean z) {
        this.J = z;
    }

    @Override // defpackage.oc, defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        for (int size = this.E.size() - 1; size >= 0; size--) {
            this.F.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((oc) this.E.get(size)).e(this.F, this.o, true);
            rectF.union(this.F);
        }
    }

    @Override // defpackage.oc, defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        super.g(obj, m61Var);
        if (obj == f61.E) {
            if (m61Var == null) {
                mc mcVar = this.D;
                if (mcVar != null) {
                    mcVar.n(null);
                    return;
                }
                return;
            }
            jk2 jk2Var = new jk2(m61Var);
            this.D = jk2Var;
            jk2Var.a(this);
            j(this.D);
        }
    }

    @Override // defpackage.oc
    public void u(Canvas canvas, Matrix matrix, int i) {
        p01.b("CompositionLayer#draw");
        this.G.set(0.0f, 0.0f, this.q.l(), this.q.k());
        matrix.mapRect(this.G);
        boolean z = this.p.b0() && this.E.size() > 1 && i != 255;
        if (z) {
            this.H.setAlpha(i);
            gk2.m(canvas, this.G, this.H);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            if ((!this.J && "__container".equals(this.q.i())) || this.G.isEmpty() || canvas.clipRect(this.G)) {
                ((oc) this.E.get(size)).i(canvas, matrix, i);
            }
        }
        canvas.restore();
        p01.c("CompositionLayer#draw");
    }
}
