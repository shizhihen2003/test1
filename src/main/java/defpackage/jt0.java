package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class jt0 extends ht0 {
    public static final a e = new a(null);
    public static final jt0 f = new jt0(1, 0);

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final jt0 a() {
            return jt0.f;
        }
    }

    public jt0(int i, int i2) {
        super(i, i2, 1);
    }

    public boolean contains(int i) {
        return d() <= i && i <= e();
    }

    @Override // defpackage.ht0
    public boolean equals(Object obj) {
        if (obj instanceof jt0) {
            if (!isEmpty() || !((jt0) obj).isEmpty()) {
                jt0 jt0Var = (jt0) obj;
                if (d() != jt0Var.d() || e() != jt0Var.e()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ht0
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (d() * 31) + e();
    }

    @Override // defpackage.ht0
    public boolean isEmpty() {
        return d() > e();
    }

    public Integer j() {
        return Integer.valueOf(e());
    }

    public Integer k() {
        return Integer.valueOf(d());
    }

    @Override // defpackage.ht0
    public String toString() {
        return d() + ".." + e();
    }
}
