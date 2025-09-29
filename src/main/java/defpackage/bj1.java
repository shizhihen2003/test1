package defpackage;

import android.view.Surface;
import defpackage.wi1;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class bj1 implements wi1.a {
    public final Object a;

    public bj1(Object obj) {
        this.a = obj;
    }

    @Override // wi1.a
    public abstract Surface a();

    @Override // wi1.a
    public void b(long j) {
    }

    @Override // wi1.a
    public void c(Surface surface) {
        rn1.h(surface, "Surface must not be null");
        if (a() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!h()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    public boolean equals(Object obj) {
        if (obj instanceof bj1) {
            return Objects.equals(this.a, ((bj1) obj).a);
        }
        return false;
    }

    public abstract boolean h();

    public int hashCode() {
        return this.a.hashCode();
    }
}
