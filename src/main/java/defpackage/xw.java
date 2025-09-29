package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class xw {
    public final Set a = new CopyOnWriteArraySet();
    public volatile Context b;

    public void a() {
        this.b = null;
    }

    public void addOnContextAvailableListener(sg1 sg1Var) {
        if (this.b != null) {
            sg1Var.a(this.b);
        }
        this.a.add(sg1Var);
    }

    public void b(Context context) {
        this.b = context;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((sg1) it.next()).a(context);
        }
    }

    public Context c() {
        return this.b;
    }

    public void removeOnContextAvailableListener(sg1 sg1Var) {
        this.a.remove(sg1Var);
    }
}
