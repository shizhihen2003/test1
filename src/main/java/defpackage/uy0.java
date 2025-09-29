package defpackage;

import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.j;
import androidx.camera.core.o;
import java.util.Objects;

/* loaded from: classes.dex */
public class uy0 implements ei1 {
    @Override // defpackage.ei1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ij1 apply(ij1 ij1Var) {
        o oVar = new o(tq0.a(ij1Var.h().getWidth(), ij1Var.h().getHeight(), 256, 2));
        j jVarE = ImageProcessingUtil.e(oVar, (byte[]) ij1Var.c());
        oVar.m();
        Objects.requireNonNull(jVarE);
        la0 la0VarD = ij1Var.d();
        Objects.requireNonNull(la0VarD);
        return ij1.k(jVarE, la0VarD, ij1Var.b(), ij1Var.f(), ij1Var.g(), ij1Var.a());
    }
}
