package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ow1 implements nw1 {
    public final Map a = new HashMap(3);

    @Override // defpackage.nw1
    public Object a(pq1 pq1Var) {
        return this.a.get(pq1Var);
    }

    @Override // defpackage.nw1
    public void b(pq1 pq1Var, Object obj) {
        if (obj == null) {
            this.a.remove(pq1Var);
        } else {
            this.a.put(pq1Var, obj);
        }
    }
}
