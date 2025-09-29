package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class ct0 {
    public fn0 a;

    public interface a {
        void a(List list, int i);
    }

    public ct0(Context context, dt0 dt0Var) {
        this.a = null;
        try {
            this.a = new vu2(context, dt0Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a() {
        fn0 fn0Var = this.a;
        if (fn0Var != null) {
            fn0Var.a();
        }
    }

    public final void b(a aVar) {
        fn0 fn0Var = this.a;
        if (fn0Var != null) {
            fn0Var.b(aVar);
        }
    }
}
