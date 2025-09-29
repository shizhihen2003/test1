package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class o4 implements oz0 {
    public final int b;
    public final oz0 c;

    public o4(int i, oz0 oz0Var) {
        this.b = i;
        this.c = oz0Var;
    }

    public static oz0 c(Context context) {
        return new o4(context.getResources().getConfiguration().uiMode & 48, d8.c(context));
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        this.c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return this.b == o4Var.b && this.c.equals(o4Var.c);
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return ck2.p(this.c, this.b);
    }
}
