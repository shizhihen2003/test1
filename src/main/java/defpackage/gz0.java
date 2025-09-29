package defpackage;

/* loaded from: classes2.dex */
public abstract class gz0 {
    public static final Object a(fz0 fz0Var, Object obj) {
        rt0.f(fz0Var, "<this>");
        if (fz0Var.c(obj)) {
            rt0.d(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return obj;
        }
        throw new ClassCastException("Value cannot be cast to " + fz0Var.a());
    }
}
