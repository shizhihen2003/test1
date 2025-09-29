package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public class dl1 implements rm0 {
    public static dl1 b;
    public rm0 a;

    public static dl1 c() {
        if (b == null) {
            synchronized (dl1.class) {
                try {
                    if (b == null) {
                        b = new dl1();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    @Override // defpackage.rm0
    public ul1 a() {
        rm0 rm0Var = this.a;
        if (rm0Var == null) {
            return null;
        }
        rm0Var.a();
        return null;
    }

    @Override // defpackage.rm0
    public Context b() {
        rm0 rm0Var = this.a;
        if (rm0Var == null) {
            return null;
        }
        return rm0Var.b();
    }
}
