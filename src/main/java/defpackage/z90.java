package defpackage;

import java.util.Queue;

/* loaded from: classes3.dex */
public class z90 implements a41 {
    public String a;
    public k82 b;
    public Queue c;

    public z90(k82 k82Var, Queue queue) {
        this.b = k82Var;
        this.a = k82Var.getName();
        this.c = queue;
    }

    @Override // defpackage.a41
    public void a(String str, Throwable th) {
        i(l11.ERROR, str, null, th);
    }

    @Override // defpackage.a41
    public void b(String str) {
        i(l11.ERROR, str, null, null);
    }

    @Override // defpackage.a41
    public void c(String str, Object obj) {
        i(l11.TRACE, str, new Object[]{obj}, null);
    }

    @Override // defpackage.a41
    public void d(String str, Object obj, Object obj2) {
        i(l11.TRACE, str, new Object[]{obj, obj2}, null);
    }

    @Override // defpackage.a41
    public boolean e() {
        return true;
    }

    @Override // defpackage.a41
    public void f(String str, Throwable th) {
        i(l11.TRACE, str, null, th);
    }

    @Override // defpackage.a41
    public void g(String str) {
        i(l11.TRACE, str, null, null);
    }

    @Override // defpackage.a41
    public String getName() {
        return this.a;
    }

    public final void h(l11 l11Var, r81 r81Var, String str, Object[] objArr, Throwable th) {
        m82 m82Var = new m82();
        m82Var.j(System.currentTimeMillis());
        m82Var.c(l11Var);
        m82Var.d(this.b);
        m82Var.e(this.a);
        m82Var.f(r81Var);
        m82Var.g(str);
        m82Var.b(objArr);
        m82Var.i(th);
        m82Var.h(Thread.currentThread().getName());
        this.c.add(m82Var);
    }

    public final void i(l11 l11Var, String str, Object[] objArr, Throwable th) {
        h(l11Var, null, str, objArr, th);
    }
}
