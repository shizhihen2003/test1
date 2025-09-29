package defpackage;

import java.util.LinkedHashSet;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class l31 {
    public static i31 a(i31 i31Var, i31 i31Var2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (i < i31Var.f() + i31Var2.f()) {
            Locale localeC = i < i31Var.f() ? i31Var.c(i) : i31Var2.c(i - i31Var.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i++;
        }
        return i31.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    public static i31 b(i31 i31Var, i31 i31Var2) {
        return (i31Var == null || i31Var.e()) ? i31.d() : a(i31Var, i31Var2);
    }
}
