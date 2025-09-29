package defpackage;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class pe0 extends he {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(oz0.a);

    @Override // defpackage.oz0
    public void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.he
    public Bitmap c(ee eeVar, Bitmap bitmap, int i, int i2) {
        return bg2.e(eeVar, bitmap, i, i2);
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        return obj instanceof pe0;
    }

    @Override // defpackage.oz0
    public int hashCode() {
        return 1572326941;
    }
}
