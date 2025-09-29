package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class su {
    public final Object a;
    public final Function1 b;

    public su(Object obj, Function1 function1) {
        this.a = obj;
        this.b = function1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su)) {
            return false;
        }
        su suVar = (su) obj;
        return rt0.a(this.a, suVar.a) && rt0.a(this.b, suVar.b);
    }

    public int hashCode() {
        Object obj = this.a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.a + ", onCancellation=" + this.b + ')';
    }
}
