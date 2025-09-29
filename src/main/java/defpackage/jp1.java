package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.i;
import androidx.camera.core.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class jp1 {
    public final i.n a;
    public final Rect b;
    public final int c;
    public final int d;
    public final Matrix e;
    public final ib2 f;
    public final String g;
    public final List h = new ArrayList();

    public jp1(wo woVar, i.n nVar, Rect rect, int i, int i2, Matrix matrix, ib2 ib2Var) {
        this.a = nVar;
        this.d = i2;
        this.c = i;
        this.b = rect;
        this.e = matrix;
        this.f = ib2Var;
        this.g = String.valueOf(woVar.hashCode());
        List listA = woVar.a();
        Objects.requireNonNull(listA);
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            this.h.add(Integer.valueOf(((bq) it.next()).getId()));
        }
    }

    public Rect a() {
        return this.b;
    }

    public int b() {
        return this.d;
    }

    public i.n c() {
        return this.a;
    }

    public int d() {
        return this.c;
    }

    public Matrix e() {
        return this.e;
    }

    public List f() {
        return this.h;
    }

    public String g() {
        return this.g;
    }

    public boolean h() {
        return this.f.a();
    }

    public boolean i() {
        return c() == null;
    }

    public void j(i.o oVar) {
        this.f.d(oVar);
    }

    public void k(j jVar) {
        this.f.e(jVar);
    }

    public void l() {
        this.f.c();
    }

    public void m(mp0 mp0Var) {
        this.f.f(mp0Var);
    }
}
