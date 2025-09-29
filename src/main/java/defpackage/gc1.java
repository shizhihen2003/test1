package defpackage;

import defpackage.jz;
import defpackage.rb1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class gc1 implements rb1 {
    public final List a;
    public final ym1 b;

    public static class a implements jz, jz.a {
        public final List a;
        public final ym1 b;
        public int c;
        public po1 d;
        public jz.a e;
        public List f;
        public boolean g;

        public a(List list, ym1 ym1Var) {
            this.b = ym1Var;
            qn1.c(list);
            this.a = list;
            this.c = 0;
        }

        @Override // defpackage.jz
        public Class a() {
            return ((jz) this.a.get(0)).a();
        }

        @Override // defpackage.jz
        public void b() {
            List list = this.f;
            if (list != null) {
                this.b.release(list);
            }
            this.f = null;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((jz) it.next()).b();
            }
        }

        @Override // defpackage.jz
        public void c(po1 po1Var, jz.a aVar) {
            this.d = po1Var;
            this.e = aVar;
            this.f = (List) this.b.acquire();
            ((jz) this.a.get(this.c)).c(po1Var, this);
            if (this.g) {
                cancel();
            }
        }

        @Override // defpackage.jz
        public void cancel() {
            this.g = true;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((jz) it.next()).cancel();
            }
        }

        @Override // jz.a
        public void d(Exception exc) {
            ((List) qn1.d(this.f)).add(exc);
            g();
        }

        @Override // defpackage.jz
        public mz e() {
            return ((jz) this.a.get(0)).e();
        }

        @Override // jz.a
        public void f(Object obj) {
            if (obj != null) {
                this.e.f(obj);
            } else {
                g();
            }
        }

        public final void g() {
            if (this.g) {
                return;
            }
            if (this.c < this.a.size() - 1) {
                this.c++;
                c(this.d, this.e);
            } else {
                qn1.d(this.f);
                this.e.d(new rj0("Fetch failed", new ArrayList(this.f)));
            }
        }
    }

    public gc1(List list, ym1 ym1Var) {
        this.a = list;
        this.b = ym1Var;
    }

    @Override // defpackage.rb1
    public boolean a(Object obj) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((rb1) it.next()).a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rb1
    public rb1.a b(Object obj, int i, int i2, ji1 ji1Var) {
        rb1.a aVarB;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        oz0 oz0Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            rb1 rb1Var = (rb1) this.a.get(i3);
            if (rb1Var.a(obj) && (aVarB = rb1Var.b(obj, i, i2, ji1Var)) != null) {
                oz0Var = aVarB.a;
                arrayList.add(aVarB.c);
            }
        }
        if (arrayList.isEmpty() || oz0Var == null) {
            return null;
        }
        return new rb1.a(oz0Var, new a(arrayList, this.b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }
}
