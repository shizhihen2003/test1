package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import defpackage.my1;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public abstract class zk0 {
    public static final yk0 a;
    private static volatile Choreographer choreographer;

    static {
        Object objA;
        try {
            my1.a aVar = my1.a;
            objA = my1.a(new xk0(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            my1.a aVar2 = my1.a;
            objA = my1.a(oy1.a(th));
        }
        a = (yk0) (my1.c(objA) ? null : objA);
    }

    public static final Handler a(Looper looper, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!z) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        if (objInvoke != null) {
            return (Handler) objInvoke;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
    }
}
