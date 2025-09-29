package defpackage;

import androidx.camera.core.g;
import androidx.camera.core.j;

/* loaded from: classes.dex */
public final class mo0 extends g {

    public class a implements ni0 {
        public final /* synthetic */ j a;

        public a(j jVar) {
            this.a = jVar;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            this.a.close();
        }
    }

    @Override // androidx.camera.core.g
    public j d(rq0 rq0Var) {
        return rq0Var.h();
    }

    @Override // androidx.camera.core.g
    public void g() {
    }

    @Override // androidx.camera.core.g
    public void o(j jVar) {
        ri0.b(e(jVar), new a(jVar), go.a());
    }
}
