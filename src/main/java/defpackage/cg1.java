package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface cg1 {

    public interface a {
        void a(Object obj);

        void onError(Throwable th);
    }

    void a(Executor executor, a aVar);

    void b(a aVar);
}
