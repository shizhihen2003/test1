package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class hr extends fr {
    public static final a e = new a(null);
    public static final hr f = new hr(1, 0);

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public hr(char c, char c2) {
        super(c, c2, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof hr) {
            if (!isEmpty() || !((hr) obj).isEmpty()) {
                hr hrVar = (hr) obj;
                if (d() != hrVar.d() || e() != hrVar.e()) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (d() * 31) + e();
    }

    public boolean isEmpty() {
        return rt0.h(d(), e()) > 0;
    }

    public String toString() {
        return d() + ".." + e();
    }
}
