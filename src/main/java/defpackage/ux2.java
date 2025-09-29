package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ux2 extends ay2 {
    public ByteArrayOutputStream c;

    public ux2(ay2 ay2Var) {
        super(ay2Var);
        this.c = new ByteArrayOutputStream();
    }

    @Override // defpackage.ay2
    public final byte[] b(byte[] bArr) throws IOException {
        byte[] byteArray = this.c.toByteArray();
        try {
            this.c.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.c = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // defpackage.ay2
    public final void c(byte[] bArr) {
        try {
            this.c.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
