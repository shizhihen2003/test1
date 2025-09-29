package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public abstract class ah2 {
    public static ConcurrentMap b = new ConcurrentHashMap(16, 0.75f, 1);
    public static final Type c = new a().a();
    public final Type a;

    public static class a extends ah2 {
    }

    public ah2() {
        Type type = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        Type type2 = (Type) b.get(type);
        if (type2 == null) {
            b.putIfAbsent(type, type);
            type2 = (Type) b.get(type);
        }
        this.a = type2;
    }

    public static Type b(qj1 qj1Var) {
        Type type = (Type) b.get(qj1Var);
        if (type != null) {
            return type;
        }
        b.putIfAbsent(qj1Var, qj1Var);
        return (Type) b.get(qj1Var);
    }

    public Type a() {
        return this.a;
    }
}
