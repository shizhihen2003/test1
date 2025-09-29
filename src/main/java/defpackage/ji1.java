package defpackage;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class ji1 implements oz0 {
    public final q8 b = new ih();

    public static void f(hi1 hi1Var, Object obj, MessageDigest messageDigest) {
        hi1Var.g(obj, messageDigest);
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        for (int i = 0; i < this.b.size(); i++) {
            f((hi1) this.b.i(i), this.b.m(i), messageDigest);
        }
    }

    public Object c(hi1 hi1Var) {
        return this.b.containsKey(hi1Var) ? this.b.get(hi1Var) : hi1Var.c();
    }

    public void d(ji1 ji1Var) {
        this.b.j(ji1Var.b);
    }

    public ji1 e(hi1 hi1Var, Object obj) {
        this.b.put(hi1Var, obj);
        return this;
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (obj instanceof ji1) {
            return this.b.equals(((ji1) obj).b);
        }
        return false;
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.b + '}';
    }
}
