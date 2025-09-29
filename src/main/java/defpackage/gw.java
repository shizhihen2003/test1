package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import defpackage.mc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class gw implements w60, bk1, mc.b, xz0 {
    public final Paint a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final List h;
    public final x51 i;
    public List j;
    public yf2 k;

    public gw(x51 x51Var, oc ocVar, f32 f32Var, w41 w41Var) {
        this(x51Var, ocVar, f32Var.c(), f32Var.d(), f(x51Var, w41Var, ocVar, f32Var.b()), j(f32Var.b()));
    }

    public static List f(x51 x51Var, w41 w41Var, oc ocVar, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            fw fwVarA = ((uw) list.get(i)).a(x51Var, w41Var, ocVar);
            if (fwVarA != null) {
                arrayList.add(fwVarA);
            }
        }
        return arrayList;
    }

    public static f5 j(List list) {
        for (int i = 0; i < list.size(); i++) {
            uw uwVar = (uw) list.get(i);
            if (uwVar instanceof f5) {
                return (f5) uwVar;
            }
        }
        return null;
    }

    @Override // mc.b
    public void a() {
        this.i.invalidateSelf();
    }

    @Override // defpackage.bk1
    public Path b() {
        this.c.reset();
        yf2 yf2Var = this.k;
        if (yf2Var != null) {
            this.c.set(yf2Var.f());
        }
        this.d.reset();
        if (this.g) {
            return this.d;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            fw fwVar = (fw) this.h.get(size);
            if (fwVar instanceof bk1) {
                this.d.addPath(((bk1) fwVar).b(), this.c);
            }
        }
        return this.d;
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.h.size());
        arrayList.addAll(list);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            fw fwVar = (fw) this.h.get(size);
            fwVar.c(arrayList, this.h.subList(0, size));
            arrayList.add(fwVar);
        }
    }

    @Override // defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.c.set(matrix);
        yf2 yf2Var = this.k;
        if (yf2Var != null) {
            this.c.preConcat(yf2Var.f());
        }
        this.e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            fw fwVar = (fw) this.h.get(size);
            if (fwVar instanceof w60) {
                ((w60) fwVar).e(this.e, this.c, z);
                rectF.union(this.e);
            }
        }
    }

    @Override // defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        yf2 yf2Var = this.k;
        if (yf2Var != null) {
            yf2Var.c(obj, m61Var);
        }
    }

    @Override // defpackage.fw
    public String getName() {
        return this.f;
    }

    @Override // defpackage.xz0
    public void h(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        if (wz0Var.g(getName(), i) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                wz0Var2 = wz0Var2.a(getName());
                if (wz0Var.c(getName(), i)) {
                    list.add(wz0Var2.i(this));
                }
            }
            if (wz0Var.h(getName(), i)) {
                int iE = i + wz0Var.e(getName(), i);
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    fw fwVar = (fw) this.h.get(i2);
                    if (fwVar instanceof xz0) {
                        ((xz0) fwVar).h(wz0Var, iE, list, wz0Var2);
                    }
                }
            }
        }
    }

    @Override // defpackage.w60
    public void i(Canvas canvas, Matrix matrix, int i) {
        if (this.g) {
            return;
        }
        this.c.set(matrix);
        yf2 yf2Var = this.k;
        if (yf2Var != null) {
            this.c.preConcat(yf2Var.f());
            i = (int) (((((this.k.h() == null ? 100 : ((Integer) this.k.h().h()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.i.b0() && n() && i != 255;
        if (z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            e(this.b, this.c, true);
            this.a.setAlpha(i);
            gk2.m(canvas, this.b, this.a);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            Object obj = this.h.get(size);
            if (obj instanceof w60) {
                ((w60) obj).i(canvas, this.c, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public List k() {
        return this.h;
    }

    public List l() {
        if (this.j == null) {
            this.j = new ArrayList();
            for (int i = 0; i < this.h.size(); i++) {
                fw fwVar = (fw) this.h.get(i);
                if (fwVar instanceof bk1) {
                    this.j.add((bk1) fwVar);
                }
            }
        }
        return this.j;
    }

    public Matrix m() {
        yf2 yf2Var = this.k;
        if (yf2Var != null) {
            return yf2Var.f();
        }
        this.c.reset();
        return this.c;
    }

    public final boolean n() {
        int i = 0;
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if ((this.h.get(i2) instanceof w60) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public gw(x51 x51Var, oc ocVar, String str, boolean z, List list, f5 f5Var) {
        this.a = new q01();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = x51Var;
        this.g = z;
        this.h = list;
        if (f5Var != null) {
            yf2 yf2VarB = f5Var.b();
            this.k = yf2VarB;
            yf2VarB.a(ocVar);
            this.k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            fw fwVar = (fw) list.get(size);
            if (fwVar instanceof lk0) {
                arrayList.add((lk0) fwVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((lk0) arrayList.get(size2)).f(list.listIterator(list.size()));
        }
    }
}
