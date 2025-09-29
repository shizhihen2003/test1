package defpackage;

/* loaded from: classes.dex */
public abstract class ay2 {
    public ay2 a;
    public byte[] b = null;

    public ay2() {
    }

    public final byte[] a() {
        byte[] bArrB = b(this.b);
        ay2 ay2Var = this.a;
        if (ay2Var == null) {
            return bArrB;
        }
        ay2Var.b = bArrB;
        return ay2Var.a();
    }

    public abstract byte[] b(byte[] bArr);

    public void c(byte[] bArr) {
    }

    public ay2(ay2 ay2Var) {
        this.a = ay2Var;
    }
}
