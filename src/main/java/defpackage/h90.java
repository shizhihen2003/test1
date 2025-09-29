package defpackage;

/* loaded from: classes.dex */
public class h90 implements px1 {
    public final boolean a;
    public final boolean b;
    public final px1 c;
    public final a d;
    public final oz0 e;
    public int f;
    public boolean g;

    public interface a {
        void a(oz0 oz0Var, h90 h90Var);
    }

    public h90(px1 px1Var, boolean z, boolean z2, oz0 oz0Var, a aVar) {
        this.c = (px1) qn1.d(px1Var);
        this.a = z;
        this.b = z2;
        this.e = oz0Var;
        this.d = (a) qn1.d(aVar);
    }

    @Override // defpackage.px1
    public Class a() {
        return this.c.a();
    }

    public synchronized void b() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    public px1 c() {
        return this.c;
    }

    public boolean d() {
        return this.a;
    }

    public void e() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.a(this.e, this);
        }
    }

    @Override // defpackage.px1
    public Object get() {
        return this.c.get();
    }

    @Override // defpackage.px1
    public int getSize() {
        return this.c.getSize();
    }

    @Override // defpackage.px1
    public synchronized void recycle() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.b) {
            this.c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
