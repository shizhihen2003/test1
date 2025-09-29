package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class qn {
    public static qn a(Executor executor, Handler handler) {
        return new wa(executor, handler);
    }

    public abstract Executor b();

    public abstract Handler c();
}
