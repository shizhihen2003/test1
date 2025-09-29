package defpackage;

import defpackage.wx;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public interface dy0 extends wx.b {
    public static final b o = b.a;

    public static final class a {
        public static /* synthetic */ void a(dy0 dy0Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            dy0Var.b(cancellationException);
        }

        public static Object b(dy0 dy0Var, Object obj, Function2 function2) {
            return wx.b.a.a(dy0Var, obj, function2);
        }

        public static wx.b c(dy0 dy0Var, wx.c cVar) {
            return wx.b.a.b(dy0Var, cVar);
        }

        public static /* synthetic */ u40 d(dy0 dy0Var, boolean z, boolean z2, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return dy0Var.f(z, z2, function1);
        }

        public static wx e(dy0 dy0Var, wx.c cVar) {
            return wx.b.a.c(dy0Var, cVar);
        }

        public static wx f(dy0 dy0Var, wx wxVar) {
            return wx.b.a.d(dy0Var, wxVar);
        }
    }

    public static final class b implements wx.c {
        public static final /* synthetic */ b a = new b();
    }

    boolean a();

    void b(CancellationException cancellationException);

    u40 f(boolean z, boolean z2, Function1 function1);

    CancellationException h();

    zr q(bs bsVar);

    boolean start();
}
