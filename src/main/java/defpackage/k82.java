package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;

/* loaded from: classes3.dex */
public class k82 implements a41 {
    public final String a;
    public volatile a41 b;
    public Boolean c;
    public Method d;
    public z90 e;
    public Queue f;
    public final boolean g;

    public k82(String str, Queue queue, boolean z) {
        this.a = str;
        this.f = queue;
        this.g = z;
    }

    @Override // defpackage.a41
    public void a(String str, Throwable th) {
        h().a(str, th);
    }

    @Override // defpackage.a41
    public void b(String str) {
        h().b(str);
    }

    @Override // defpackage.a41
    public void c(String str, Object obj) {
        h().c(str, obj);
    }

    @Override // defpackage.a41
    public void d(String str, Object obj, Object obj2) {
        h().d(str, obj, obj2);
    }

    @Override // defpackage.a41
    public boolean e() {
        return h().e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((k82) obj).a);
    }

    @Override // defpackage.a41
    public void f(String str, Throwable th) {
        h().f(str, th);
    }

    @Override // defpackage.a41
    public void g(String str) {
        h().g(str);
    }

    @Override // defpackage.a41
    public String getName() {
        return this.a;
    }

    public a41 h() {
        return this.b != null ? this.b : this.g ? vc1.a : i();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final a41 i() {
        if (this.e == null) {
            this.e = new z90(this, this.f);
        }
        return this.e;
    }

    public boolean j() {
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.d = this.b.getClass().getMethod("log", d41.class);
            this.c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.c = Boolean.FALSE;
        }
        return this.c.booleanValue();
    }

    public boolean k() {
        return this.b instanceof vc1;
    }

    public boolean l() {
        return this.b == null;
    }

    public void m(d41 d41Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (j()) {
            try {
                this.d.invoke(this.b, d41Var);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public void n(a41 a41Var) {
        this.b = a41Var;
    }
}
