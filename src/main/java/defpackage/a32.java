package defpackage;

import android.graphics.Path;
import defpackage.mc;

/* loaded from: classes.dex */
public class a32 implements bk1, mc.b {
    public final String b;
    public final boolean c;
    public final x51 d;
    public final h32 e;
    public boolean f;
    public final Path a = new Path();
    public final gv g = new gv();

    public a32(x51 x51Var, oc ocVar, k32 k32Var) {
        this.b = k32Var.b();
        this.c = k32Var.d();
        this.d = x51Var;
        h32 h32VarA = k32Var.c().a();
        this.e = h32VarA;
        ocVar.j(h32VarA);
        h32VarA.a(this);
    }

    private void f() {
        this.f = false;
        this.d.invalidateSelf();
    }

    @Override // mc.b
    public void a() {
        f();
    }

    @Override // defpackage.bk1
    public Path b() {
        if (this.f) {
            return this.a;
        }
        this.a.reset();
        if (this.c) {
            this.f = true;
            return this.a;
        }
        Path path = (Path) this.e.h();
        if (path == null) {
            return this.a;
        }
        this.a.set(path);
        this.a.setFillType(Path.FillType.EVEN_ODD);
        this.g.b(this.a);
        this.f = true;
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // defpackage.fw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.util.List r6, java.util.List r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L39
            java.lang.Object r1 = r6.get(r0)
            fw r1 = (defpackage.fw) r1
            boolean r2 = r1 instanceof defpackage.sg2
            if (r2 == 0) goto L26
            r2 = r1
            sg2 r2 = (defpackage.sg2) r2
            o32$a r3 = r2.k()
            o32$a r4 = o32.a.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            gv r1 = r5.g
            r1.a(r2)
            r2.f(r5)
            goto L36
        L26:
            boolean r2 = r1 instanceof defpackage.j32
            if (r2 == 0) goto L36
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            j32 r1 = (defpackage.j32) r1
            r7.add(r1)
        L36:
            int r0 = r0 + 1
            goto L2
        L39:
            h32 r6 = r5.e
            r6.q(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a32.c(java.util.List, java.util.List):void");
    }
}
