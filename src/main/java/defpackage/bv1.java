package defpackage;

import defpackage.ov;
import java.util.Set;

/* loaded from: classes.dex */
public interface bv1 extends ov {
    @Override // defpackage.ov
    default Object a(ov.a aVar, ov.c cVar) {
        return n().a(aVar, cVar);
    }

    @Override // defpackage.ov
    default Set b(ov.a aVar) {
        return n().b(aVar);
    }

    @Override // defpackage.ov
    default Object c(ov.a aVar, Object obj) {
        return n().c(aVar, obj);
    }

    @Override // defpackage.ov
    default Set d() {
        return n().d();
    }

    @Override // defpackage.ov
    default void e(String str, ov.b bVar) {
        n().e(str, bVar);
    }

    @Override // defpackage.ov
    default Object f(ov.a aVar) {
        return n().f(aVar);
    }

    @Override // defpackage.ov
    default boolean g(ov.a aVar) {
        return n().g(aVar);
    }

    @Override // defpackage.ov
    default ov.c h(ov.a aVar) {
        return n().h(aVar);
    }

    ov n();
}
