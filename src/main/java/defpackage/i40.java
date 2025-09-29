package defpackage;

import defpackage.c40;
import java.io.File;

/* loaded from: classes.dex */
public abstract class i40 implements c40.a {
    public final long a;
    public final a b;

    public interface a {
        File a();
    }

    public i40(a aVar, long j) {
        this.a = j;
        this.b = aVar;
    }

    @Override // c40.a
    public c40 build() {
        File fileA = this.b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return j40.c(fileA, this.a);
        }
        return null;
    }
}
