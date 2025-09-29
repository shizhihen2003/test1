package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class tm2 {
    public Interpolator c;
    public um2 d;
    public boolean e;
    public long b = -1;
    public final vm2 f = new a();
    public final ArrayList a = new ArrayList();

    public class a extends vm2 {
        public boolean a = false;
        public int b = 0;

        public a() {
        }

        @Override // defpackage.um2
        public void b(View view) {
            int i = this.b + 1;
            this.b = i;
            if (i == tm2.this.a.size()) {
                um2 um2Var = tm2.this.d;
                if (um2Var != null) {
                    um2Var.b(null);
                }
                d();
            }
        }

        @Override // defpackage.vm2, defpackage.um2
        public void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            um2 um2Var = tm2.this.d;
            if (um2Var != null) {
                um2Var.c(null);
            }
        }

        public void d() {
            this.b = 0;
            this.a = false;
            tm2.this.b();
        }
    }

    public void a() {
        if (this.e) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((sm2) it.next()).c();
            }
            this.e = false;
        }
    }

    public void b() {
        this.e = false;
    }

    public tm2 c(sm2 sm2Var) {
        if (!this.e) {
            this.a.add(sm2Var);
        }
        return this;
    }

    public tm2 d(sm2 sm2Var, sm2 sm2Var2) {
        this.a.add(sm2Var);
        sm2Var2.j(sm2Var.d());
        this.a.add(sm2Var2);
        return this;
    }

    public tm2 e(long j) {
        if (!this.e) {
            this.b = j;
        }
        return this;
    }

    public tm2 f(Interpolator interpolator) {
        if (!this.e) {
            this.c = interpolator;
        }
        return this;
    }

    public tm2 g(um2 um2Var) {
        if (!this.e) {
            this.d = um2Var;
        }
        return this;
    }

    public void h() {
        if (this.e) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            sm2 sm2Var = (sm2) it.next();
            long j = this.b;
            if (j >= 0) {
                sm2Var.f(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                sm2Var.g(interpolator);
            }
            if (this.d != null) {
                sm2Var.h(this.f);
            }
            sm2Var.l();
        }
        this.e = true;
    }
}
