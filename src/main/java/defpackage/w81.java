package defpackage;

/* loaded from: classes2.dex */
public class w81 {
    public final b91 a;
    public final s9 b;
    public final ya2 c;
    public final d21 d;
    public final xp0 e;
    public final xq0 f;
    public final z81 g;

    public static class b {
        public b91 a;
        public s9 b;
        public ya2 c;
        public d21 d;
        public xp0 e;
        public xq0 f;
        public z81 g;

        public w81 h(b91 b91Var, z81 z81Var) {
            this.a = b91Var;
            this.g = z81Var;
            if (this.b == null) {
                this.b = s9.a();
            }
            if (this.c == null) {
                this.c = new za2();
            }
            if (this.d == null) {
                this.d = new e21();
            }
            if (this.e == null) {
                this.e = xp0.a();
            }
            if (this.f == null) {
                this.f = new yq0();
            }
            return new w81(this);
        }
    }

    public xp0 a() {
        return this.e;
    }

    public d21 b() {
        return this.d;
    }

    public z81 c() {
        return this.g;
    }

    public ya2 d() {
        return this.c;
    }

    public b91 e() {
        return this.a;
    }

    public w81(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
    }
}
