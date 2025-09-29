package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import defpackage.mc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public class rw1 implements w60, bk1, lk0, mc.b, yz0 {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final x51 c;
    public final oc d;
    public final String e;
    public final boolean f;
    public final mc g;
    public final mc h;
    public final yf2 i;
    public gw j;

    public rw1(x51 x51Var, oc ocVar, qw1 qw1Var) {
        this.c = x51Var;
        this.d = ocVar;
        this.e = qw1Var.c();
        this.f = qw1Var.f();
        mc mcVarA = qw1Var.b().a();
        this.g = mcVarA;
        ocVar.j(mcVarA);
        mcVarA.a(this);
        mc mcVarA2 = qw1Var.d().a();
        this.h = mcVarA2;
        ocVar.j(mcVarA2);
        mcVarA2.a(this);
        yf2 yf2VarB = qw1Var.e().b();
        this.i = yf2VarB;
        yf2VarB.a(ocVar);
        yf2VarB.b(this);
    }

    @Override // mc.b
    public void a() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.bk1
    public Path b() {
        Path pathB = this.j.b();
        this.b.reset();
        float fFloatValue = ((Float) this.g.h()).floatValue();
        float fFloatValue2 = ((Float) this.h.h()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.a.set(this.i.g(i + fFloatValue2));
            this.b.addPath(pathB, this.a);
        }
        return this.b;
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
        this.j.c(list, list2);
    }

    @Override // defpackage.w60
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.j.e(rectF, matrix, z);
    }

    @Override // defpackage.lk0
    public void f(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((fw) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new gw(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // defpackage.xz0
    public void g(Object obj, m61 m61Var) {
        if (this.i.c(obj, m61Var)) {
            return;
        }
        if (obj == f61.u) {
            this.g.n(m61Var);
        } else if (obj == f61.v) {
            this.h.n(m61Var);
        }
    }

    @Override // defpackage.fw
    public String getName() {
        return this.e;
    }

    @Override // defpackage.xz0
    public void h(wz0 wz0Var, int i, List list, wz0 wz0Var2) {
        nb1.k(wz0Var, i, list, wz0Var2, this);
        for (int i2 = 0; i2 < this.j.k().size(); i2++) {
            fw fwVar = (fw) this.j.k().get(i2);
            if (fwVar instanceof yz0) {
                nb1.k(wz0Var, i, list, wz0Var2, (yz0) fwVar);
            }
        }
    }

    @Override // defpackage.w60
    public void i(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = ((Float) this.g.h()).floatValue();
        float fFloatValue2 = ((Float) this.h.h()).floatValue();
        float fFloatValue3 = ((Float) this.i.i().h()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) this.i.e().h()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.g(f + fFloatValue2));
            this.j.i(canvas, this.a, (int) (i * nb1.i(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }
}
