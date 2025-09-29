package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class gv {
    public final List a = new ArrayList();

    public void a(sg2 sg2Var) {
        this.a.add(sg2Var);
    }

    public void b(Path path) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            gk2.b(path, (sg2) this.a.get(size));
        }
    }
}
