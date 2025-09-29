package defpackage;

import defpackage.c40;
import java.io.File;

/* loaded from: classes.dex */
public class iz implements c40.b {
    public final y80 a;
    public final Object b;
    public final ji1 c;

    public iz(y80 y80Var, Object obj, ji1 ji1Var) {
        this.a = y80Var;
        this.b = obj;
        this.c = ji1Var;
    }

    @Override // c40.b
    public boolean a(File file) {
        return this.a.a(this.b, file, this.c);
    }
}
