package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class kh implements ez0, Serializable {
    public static final Object g = a.a;
    public transient ez0 a;
    public final Object b;
    public final Class c;
    public final String d;
    public final String e;
    public final boolean f;

    public static class a implements Serializable {
        public static final a a = new a();

        private Object readResolve() throws ObjectStreamException {
            return a;
        }
    }

    public kh(Object obj, Class cls, String str, String str2, boolean z) {
        this.b = obj;
        this.c = cls;
        this.d = str;
        this.e = str2;
        this.f = z;
    }

    public ez0 d() {
        ez0 ez0Var = this.a;
        if (ez0Var != null) {
            return ez0Var;
        }
        ez0 ez0VarE = e();
        this.a = ez0VarE;
        return ez0VarE;
    }

    public abstract ez0 e();

    public Object f() {
        return this.b;
    }

    public String g() {
        return this.d;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        return i().getAnnotations();
    }

    public hz0 h() {
        Class cls = this.c;
        if (cls == null) {
            return null;
        }
        return this.f ? vv1.c(cls) : vv1.b(cls);
    }

    public ez0 i() {
        ez0 ez0VarD = d();
        if (ez0VarD != this) {
            return ez0VarD;
        }
        throw new n01();
    }

    public String j() {
        return this.e;
    }
}
