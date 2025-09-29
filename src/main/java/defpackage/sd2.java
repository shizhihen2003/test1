package defpackage;

import defpackage.ov;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface sd2 extends bv1 {
    public static final ov.a q = ov.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    default Executor G(Executor executor) {
        return (Executor) c(q, executor);
    }
}
