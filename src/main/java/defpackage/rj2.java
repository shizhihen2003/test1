package defpackage;

import androidx.camera.core.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class rj2 {
    public final pm2 a;
    public final List b;
    public final List c;

    public static final class a {
        public pm2 a;
        public final List b = new ArrayList();
        public final List c = new ArrayList();

        public a a(r rVar) {
            this.b.add(rVar);
            return this;
        }

        public rj2 b() {
            rn1.b(!this.b.isEmpty(), "UseCase must not be empty.");
            return new rj2(this.a, this.b, this.c);
        }
    }

    public rj2(pm2 pm2Var, List list, List list2) {
        this.a = pm2Var;
        this.b = list;
        this.c = list2;
    }

    public List a() {
        return this.c;
    }

    public List b() {
        return this.b;
    }

    public pm2 c() {
        return this.a;
    }
}
