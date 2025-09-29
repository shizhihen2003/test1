package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class xk0 extends yk0 {
    private volatile xk0 _immediate;
    public final Handler a;
    public final String b;
    public final boolean c;
    public final xk0 d;

    public static final class a implements Runnable {
        public final /* synthetic */ mo a;
        public final /* synthetic */ xk0 b;

        public a(mo moVar, xk0 xk0Var) {
            this.a = moVar;
            this.b = xk0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.i(this.b, pi2.a);
        }
    }

    public static final class b extends u01 implements Function1 {
        public final /* synthetic */ Runnable b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable) {
            super(1);
            this.b = runnable;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return pi2.a;
        }

        public final void invoke(Throwable th) {
            xk0.this.a.removeCallbacks(this.b);
        }
    }

    public xk0(Handler handler, String str, boolean z) {
        super(null);
        this.a = handler;
        this.b = str;
        this.c = z;
        this._immediate = z ? this : null;
        xk0 xk0Var = this._immediate;
        if (xk0Var == null) {
            xk0Var = new xk0(handler, str, true);
            this._immediate = xk0Var;
        }
        this.d = xk0Var;
    }

    @Override // defpackage.x10
    public void d(long j, mo moVar) {
        a aVar = new a(moVar, this);
        if (this.a.postDelayed(aVar, xr1.f(j, 4611686018427387903L))) {
            moVar.j(new b(aVar));
        } else {
            l(moVar.getContext(), aVar);
        }
    }

    @Override // defpackage.yx
    public void dispatch(wx wxVar, Runnable runnable) {
        if (this.a.post(runnable)) {
            return;
        }
        l(wxVar, runnable);
    }

    public boolean equals(Object obj) {
        return (obj instanceof xk0) && ((xk0) obj).a == this.a;
    }

    public int hashCode() {
        return System.identityHashCode(this.a);
    }

    @Override // defpackage.yx
    public boolean isDispatchNeeded(wx wxVar) {
        return (this.c && rt0.a(Looper.myLooper(), this.a.getLooper())) ? false : true;
    }

    public final void l(wx wxVar, Runnable runnable) {
        ly0.a(wxVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        q40.b().dispatch(wxVar, runnable);
    }

    @Override // defpackage.a71
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public xk0 g() {
        return this.d;
    }

    @Override // defpackage.yx
    public String toString() {
        String strI = i();
        if (strI != null) {
            return strI;
        }
        String string = this.b;
        if (string == null) {
            string = this.a.toString();
        }
        if (!this.c) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ xk0(Handler handler, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public xk0(Handler handler, String str) {
        this(handler, str, false);
    }
}
