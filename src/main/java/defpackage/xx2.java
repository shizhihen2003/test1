package defpackage;

/* loaded from: classes.dex */
public final class xx2 extends ay2 {
    public StringBuilder c;
    public boolean d;

    public xx2(ay2 ay2Var) {
        super(ay2Var);
        this.c = new StringBuilder();
        this.d = true;
    }

    @Override // defpackage.ay2
    public final byte[] b(byte[] bArr) {
        byte[] bArrO = mv2.o(this.c.toString());
        this.b = bArrO;
        this.d = true;
        StringBuilder sb = this.c;
        sb.delete(0, sb.length());
        return bArrO;
    }

    @Override // defpackage.ay2
    public final void c(byte[] bArr) {
        String strG = mv2.g(bArr);
        if (this.d) {
            this.d = false;
        } else {
            this.c.append(",");
        }
        StringBuilder sb = this.c;
        sb.append("{\"log\":\"");
        sb.append(strG);
        sb.append("\"}");
    }
}
