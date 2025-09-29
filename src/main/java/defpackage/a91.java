package defpackage;

import defpackage.z81;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class a91 implements z81 {
    public final Map a;

    public static class a implements z81.a {
        public final Map a = new HashMap(3);

        @Override // z81.a
        public z81.a a(Class cls, t52 t52Var) {
            if (t52Var == null) {
                this.a.remove(cls);
            } else {
                this.a.put(cls, t52Var);
            }
            return this;
        }

        @Override // z81.a
        public z81 build() {
            return new a91(Collections.unmodifiableMap(this.a));
        }
    }

    public a91(Map map) {
        this.a = map;
    }

    @Override // defpackage.z81
    public t52 a(Class cls) {
        return (t52) this.a.get(cls);
    }
}
