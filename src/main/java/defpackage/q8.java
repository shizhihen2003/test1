package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class q8 extends e42 implements Map {
    public e81 i;

    public class a extends e81 {
        public a() {
        }

        @Override // defpackage.e81
        public void a() {
            q8.this.clear();
        }

        @Override // defpackage.e81
        public Object b(int i, int i2) {
            return q8.this.b[(i << 1) + i2];
        }

        @Override // defpackage.e81
        public Map c() {
            return q8.this;
        }

        @Override // defpackage.e81
        public int d() {
            return q8.this.c;
        }

        @Override // defpackage.e81
        public int e(Object obj) {
            return q8.this.f(obj);
        }

        @Override // defpackage.e81
        public int f(Object obj) {
            return q8.this.h(obj);
        }

        @Override // defpackage.e81
        public void g(Object obj, Object obj2) {
            q8.this.put(obj, obj2);
        }

        @Override // defpackage.e81
        public void h(int i) {
            q8.this.k(i);
        }

        @Override // defpackage.e81
        public Object i(int i, Object obj) {
            return q8.this.l(i, obj);
        }
    }

    public q8() {
    }

    @Override // java.util.Map
    public Set entrySet() {
        return n().l();
    }

    @Override // java.util.Map
    public Set keySet() {
        return n().m();
    }

    public final e81 n() {
        if (this.i == null) {
            this.i = new a();
        }
        return this.i;
    }

    public boolean o(Collection collection) {
        return e81.p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        c(this.c + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection values() {
        return n().n();
    }

    public q8(int i) {
        super(i);
    }

    public q8(e42 e42Var) {
        super(e42Var);
    }
}
