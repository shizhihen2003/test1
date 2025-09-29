package defpackage;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Size;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class gk implements nm {
    public final Map a;
    public final sh b;

    public class a implements sh {
        @Override // defpackage.sh
        public CamcorderProfile a(int i, int i2) {
            return CamcorderProfile.get(i, i2);
        }

        @Override // defpackage.sh
        public boolean b(int i, int i2) {
            return CamcorderProfile.hasProfile(i, i2);
        }
    }

    public gk(Context context, Object obj, Set set) {
        this(context, new a(), obj, set);
    }

    @Override // defpackage.nm
    public z82 a(String str, int i, Size size) {
        x82 x82Var = (x82) this.a.get(str);
        if (x82Var != null) {
            return x82Var.A(i, size);
        }
        return null;
    }

    @Override // defpackage.nm
    public Map b(String str, List list, List list2) {
        rn1.b(!list2.isEmpty(), "No new use cases to be bound.");
        x82 x82Var = (x82) this.a.get(str);
        if (x82Var != null) {
            return x82Var.q(list, list2);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }

    public final void c(Context context, bn bnVar, Set set) {
        rn1.g(context);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            this.a.put(str, new x82(context, str, bnVar, this.b));
        }
    }

    public gk(Context context, sh shVar, Object obj, Set set) {
        this.a = new HashMap();
        rn1.g(shVar);
        this.b = shVar;
        c(context, obj instanceof bn ? (bn) obj : bn.a(context), set);
    }
}
