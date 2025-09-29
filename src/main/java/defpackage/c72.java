package defpackage;

/* loaded from: classes.dex */
public class c72 extends cc1 {
    public d72 a;
    public f62 b;
    public b72 c;

    public c72() {
        d72 d72Var = new d72();
        this.a = d72Var;
        this.c = d72Var;
    }

    @Override // defpackage.cc1
    public float a() {
        return this.c.b();
    }

    public void b(float f, float f2, float f3, float f4, float f5, float f6) {
        d72 d72Var = this.a;
        this.c = d72Var;
        d72Var.d(f, f2, f3, f4, f5, f6);
    }

    public boolean c() {
        return this.c.a();
    }

    public void d(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        if (this.b == null) {
            this.b = new f62();
        }
        f62 f62Var = this.b;
        this.c = f62Var;
        f62Var.d(f, f2, f3, f4, f5, f6, f7, i);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return this.c.getInterpolation(f);
    }
}
