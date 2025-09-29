package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes.dex */
public final class zd implements vx1 {
    public final ee a = new fe();

    @Override // defpackage.vx1
    public /* bridge */ /* synthetic */ boolean a(Object obj, ji1 ji1Var) {
        return d(xd.a(obj), ji1Var);
    }

    @Override // defpackage.vx1
    public /* bridge */ /* synthetic */ px1 b(Object obj, int i, int i2, ji1 ji1Var) {
        return c(xd.a(obj), i, i2, ji1Var);
    }

    public px1 c(ImageDecoder.Source source, int i, int i2, ji1 ji1Var) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new h10(i, i2, ji1Var));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Decoded [");
            sb.append(bitmapDecodeBitmap.getWidth());
            sb.append("x");
            sb.append(bitmapDecodeBitmap.getHeight());
            sb.append("] for [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("]");
        }
        return new ge(bitmapDecodeBitmap, this.a);
    }

    public boolean d(ImageDecoder.Source source, ji1 ji1Var) {
        return true;
    }
}
