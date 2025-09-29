package defpackage;

/* loaded from: classes.dex */
public abstract class xw2 {
    public xw2 a;

    public xw2() {
    }

    public abstract byte[] a(byte[] bArr);

    public final byte[] b(byte[] bArr) {
        xw2 xw2Var = this.a;
        if (xw2Var != null) {
            bArr = xw2Var.b(bArr);
        }
        return a(bArr);
    }

    public xw2(xw2 xw2Var) {
        this.a = xw2Var;
    }
}
