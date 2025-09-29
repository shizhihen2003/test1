package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public abstract class je0 extends ie0 {
    public static final be0 c(File file, fe0 fe0Var) {
        rt0.f(file, "<this>");
        rt0.f(fe0Var, "direction");
        return new be0(file, fe0Var);
    }

    public static final be0 d(File file) {
        rt0.f(file, "<this>");
        return c(file, fe0.b);
    }
}
