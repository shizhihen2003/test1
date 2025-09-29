package defpackage;

import androidx.camera.core.e;
import androidx.camera.core.j;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class p42 extends e {
    public final AtomicBoolean d;

    public p42(j jVar) {
        super(jVar);
        this.d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.j, java.lang.AutoCloseable
    public void close() {
        if (this.d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
