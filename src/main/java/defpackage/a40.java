package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class a40 implements Executor {
    public static volatile a40 a;

    public static Executor a() {
        if (a != null) {
            return a;
        }
        synchronized (a40.class) {
            try {
                if (a == null) {
                    a = new a40();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
