package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class cs0 implements a11, Serializable {
    public final Object a;

    public cs0(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.a11
    public Object getValue() {
        return this.a;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
