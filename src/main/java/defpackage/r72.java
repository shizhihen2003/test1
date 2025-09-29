package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class r72 {
    public static void a(Appendable appendable, Object obj, Function1 function1) {
        rt0.f(appendable, "<this>");
        if (function1 != null) {
            appendable.append((CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null || (obj instanceof CharSequence)) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(String.valueOf(obj));
        }
    }
}
