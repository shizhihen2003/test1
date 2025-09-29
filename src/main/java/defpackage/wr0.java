package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class wr0 extends l {
    public final vr0 a = new vr0();
    public final List b = new ArrayList();

    public static class a extends m {
        @Override // defpackage.ve
        public af a(xj1 xj1Var, i91 i91Var) {
            return (xj1Var.c() < yj1.a || xj1Var.b() || (xj1Var.e().g() instanceof oj1)) ? af.c() : af.d(new wr0()).a(xj1Var.getColumn() + yj1.a);
        }
    }

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        return xj1Var.c() >= yj1.a ? re.a(xj1Var.getColumn() + yj1.a) : xj1Var.b() ? re.b(xj1Var.d()) : re.d();
    }

    @Override // defpackage.l, defpackage.ue
    public void c() {
        int size = this.b.size() - 1;
        while (size >= 0 && yj1.f((CharSequence) this.b.get(size))) {
            size--;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size + 1; i++) {
            sb.append((CharSequence) this.b.get(i));
            sb.append('\n');
        }
        this.a.o(sb.toString());
    }

    @Override // defpackage.ue
    public pe g() {
        return this.a;
    }

    @Override // defpackage.l, defpackage.ue
    public void h(CharSequence charSequence) {
        this.b.add(charSequence);
    }
}
