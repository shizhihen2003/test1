package defpackage;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i12 {
    public static volatile i12 b;
    public final LinkedList a = new LinkedList();

    public static i12 c() {
        if (b == null) {
            synchronized (i12.class) {
                try {
                    if (b == null) {
                        b = new i12();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(h12 h12Var) {
        this.a.add(h12Var);
    }

    public void b() {
        h12 h12VarD = d();
        if (h12VarD != null) {
            h12VarD.e();
            this.a.remove(h12VarD);
        }
    }

    public h12 d() {
        return this.a.size() > 0 ? (h12) this.a.getLast() : new h12();
    }
}
