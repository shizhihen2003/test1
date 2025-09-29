package defpackage;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class wf1 implements oz0 {
    public final Object b;

    public wf1(Object obj) {
        this.b = qn1.d(obj);
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(oz0.a));
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (obj instanceof wf1) {
            return this.b.equals(((wf1) obj).b);
        }
        return false;
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
