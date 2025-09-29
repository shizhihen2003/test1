package defpackage;

import android.graphics.Path;
import defpackage.oa1;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public class pa1 implements bk1, lk0 {
    public final String d;
    public final oa1 f;
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final List e = new ArrayList();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[oa1.a.values().length];
            a = iArr;
            try {
                iArr[oa1.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[oa1.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[oa1.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[oa1.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[oa1.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public pa1(oa1 oa1Var) {
        this.d = oa1Var.c();
        this.f = oa1Var;
    }

    public final void a() {
        for (int i = 0; i < this.e.size(); i++) {
            this.c.addPath(((bk1) this.e.get(i)).b());
        }
    }

    @Override // defpackage.bk1
    public Path b() {
        this.c.reset();
        if (this.f.d()) {
            return this.c;
        }
        int i = a.a[this.f.b().ordinal()];
        if (i == 1) {
            a();
        } else if (i == 2) {
            g(Path.Op.UNION);
        } else if (i == 3) {
            g(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            g(Path.Op.INTERSECT);
        } else if (i == 5) {
            g(Path.Op.XOR);
        }
        return this.c;
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
        for (int i = 0; i < this.e.size(); i++) {
            ((bk1) this.e.get(i)).c(list, list2);
        }
    }

    @Override // defpackage.lk0
    public void f(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            fw fwVar = (fw) listIterator.previous();
            if (fwVar instanceof bk1) {
                this.e.add((bk1) fwVar);
                listIterator.remove();
            }
        }
    }

    public final void g(Path.Op op) {
        this.b.reset();
        this.a.reset();
        for (int size = this.e.size() - 1; size >= 1; size--) {
            bk1 bk1Var = (bk1) this.e.get(size);
            if (bk1Var instanceof gw) {
                gw gwVar = (gw) bk1Var;
                List listL = gwVar.l();
                for (int size2 = listL.size() - 1; size2 >= 0; size2--) {
                    Path pathB = ((bk1) listL.get(size2)).b();
                    pathB.transform(gwVar.m());
                    this.b.addPath(pathB);
                }
            } else {
                this.b.addPath(bk1Var.b());
            }
        }
        bk1 bk1Var2 = (bk1) this.e.get(0);
        if (bk1Var2 instanceof gw) {
            gw gwVar2 = (gw) bk1Var2;
            List listL2 = gwVar2.l();
            for (int i = 0; i < listL2.size(); i++) {
                Path pathB2 = ((bk1) listL2.get(i)).b();
                pathB2.transform(gwVar2.m());
                this.a.addPath(pathB2);
            }
        } else {
            this.a.set(bk1Var2.b());
        }
        this.c.op(this.a, this.b, op);
    }
}
