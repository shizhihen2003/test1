package defpackage;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class pd implements dy1 {
    public final Bitmap.CompressFormat a;
    public final int b;

    public pd() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // defpackage.dy1
    public px1 a(px1 px1Var, ji1 ji1Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) px1Var.get()).compress(this.a, this.b, byteArrayOutputStream);
        px1Var.recycle();
        return new fh(byteArrayOutputStream.toByteArray());
    }

    public pd(Bitmap.CompressFormat compressFormat, int i) {
        this.a = compressFormat;
        this.b = i;
    }
}
