package defpackage;

import defpackage.mn;

/* loaded from: classes.dex */
public final class va extends mn.a {
    public final int a;
    public final Throwable b;

    public va(int i, Throwable th) {
        this.a = i;
        this.b = th;
    }

    @Override // mn.a
    public Throwable c() {
        return this.b;
    }

    @Override // mn.a
    public int d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mn.a)) {
            return false;
        }
        mn.a aVar = (mn.a) obj;
        if (this.a == aVar.d()) {
            Throwable th = this.b;
            if (th == null) {
                if (aVar.c() == null) {
                    return true;
                }
            } else if (th.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (this.a ^ 1000003) * 1000003;
        Throwable th = this.b;
        return i ^ (th == null ? 0 : th.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.a + ", cause=" + this.b + "}";
    }
}
