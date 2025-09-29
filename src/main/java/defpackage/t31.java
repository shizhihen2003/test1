package defpackage;

import defpackage.qb0;

/* loaded from: classes.dex */
public final class t31 implements px1, qb0.f {
    public static final ym1 e = qb0.d(20, new a());
    public final w62 a = w62.a();
    public px1 b;
    public boolean c;
    public boolean d;

    public class a implements qb0.d {
        @Override // qb0.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public t31 create() {
            return new t31();
        }
    }

    public static t31 c(px1 px1Var) {
        t31 t31Var = (t31) qn1.d((t31) e.acquire());
        t31Var.b(px1Var);
        return t31Var;
    }

    private void d() {
        this.b = null;
        e.release(this);
    }

    @Override // defpackage.px1
    public Class a() {
        return this.b.a();
    }

    public final void b(px1 px1Var) {
        this.d = false;
        this.c = true;
        this.b = px1Var;
    }

    @Override // qb0.f
    public w62 e() {
        return this.a;
    }

    public synchronized void f() {
        this.a.c();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            recycle();
        }
    }

    @Override // defpackage.px1
    public Object get() {
        return this.b.get();
    }

    @Override // defpackage.px1
    public int getSize() {
        return this.b.getSize();
    }

    @Override // defpackage.px1
    public synchronized void recycle() {
        this.a.c();
        this.d = true;
        if (!this.c) {
            this.b.recycle();
            d();
        }
    }
}
