package defpackage;

import androidx.camera.core.r;
import java.util.Collection;

/* loaded from: classes.dex */
public interface wm extends lk, r.d {

    public enum a {
        PENDING_OPEN(false),
        OPENING(true),
        OPEN(true),
        CLOSING(true),
        CLOSED(false),
        RELEASING(true),
        RELEASED(false);

        public final boolean a;

        a(boolean z) {
            this.a = z;
        }

        public boolean a() {
            return this.a;
        }
    }

    @Override // defpackage.lk
    default am a() {
        return h();
    }

    @Override // defpackage.lk
    default um b() {
        return m();
    }

    void c(vl vlVar);

    cg1 g();

    bm h();

    vl i();

    void j(boolean z);

    void k(Collection collection);

    void l(Collection collection);

    vm m();
}
