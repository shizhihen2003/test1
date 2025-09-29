package defpackage;

import androidx.camera.core.j;
import defpackage.ip;
import defpackage.ip1;
import java.util.Objects;

/* loaded from: classes.dex */
public class o42 {
    public jp1 a;
    public ip1.a b;

    public final void c(j jVar) {
        zd2.a();
        rn1.i(this.a != null);
        Object objC = jVar.getImageInfo().b().c(this.a.g());
        Objects.requireNonNull(objC);
        rn1.i(((Integer) objC).intValue() == ((Integer) this.a.f().get(0)).intValue());
        this.b.a().accept(ip1.b.c(this.a, jVar));
        this.a = null;
    }

    public void d() {
    }

    public final void e(jp1 jp1Var) {
        zd2.a();
        rn1.j(jp1Var.f().size() == 1, "Cannot handle multi-image capture.");
        rn1.j(this.a == null, "Already has an existing request.");
        this.a = jp1Var;
    }

    public ip1.a f(ip.b bVar) {
        bVar.b().a(new dw() { // from class: m42
            @Override // defpackage.dw
            public final void accept(Object obj) {
                this.a.c((j) obj);
            }
        });
        bVar.c().a(new dw() { // from class: n42
            @Override // defpackage.dw
            public final void accept(Object obj) {
                this.a.e((jp1) obj);
            }
        });
        ip1.a aVarC = ip1.a.c(bVar.a());
        this.b = aVarC;
        return aVarC;
    }
}
