package defpackage;

import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public class hj0 implements yx1 {
    @Override // defpackage.yx1
    public x80 b(ji1 ji1Var) {
        return x80.SOURCE;
    }

    @Override // defpackage.y80
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(px1 px1Var, File file, ji1 ji1Var) throws Throwable {
        try {
            ah.f(((fj0) px1Var.get()).c(), file);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
