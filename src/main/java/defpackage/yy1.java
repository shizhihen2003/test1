package defpackage;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class yy1 extends he {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(oz0.a);
    public final int b;

    public yy1(int i) {
        qn1.a(i > 0, "roundingRadius must be greater than 0.");
        this.b = i;
    }

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // defpackage.he
    public Bitmap c(ee eeVar, Bitmap bitmap, int i, int i2) {
        return bg2.n(eeVar, bitmap, this.b);
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        return (obj instanceof yy1) && this.b == ((yy1) obj).b;
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return ck2.o(-569625254, ck2.n(this.b));
    }
}
