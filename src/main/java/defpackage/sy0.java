package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class sy0 implements ei1 {
    @Override // defpackage.ei1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ij1 apply(ij1 ij1Var) throws IOException, mp0 {
        Rect rectB = ij1Var.b();
        Bitmap bitmapB = b((byte[]) ij1Var.c(), rectB);
        la0 la0VarD = ij1Var.d();
        Objects.requireNonNull(la0VarD);
        return ij1.j(bitmapB, la0VarD, new Rect(0, 0, bitmapB.getWidth(), bitmapB.getHeight()), ij1Var.f(), zf2.o(ij1Var.g(), rectB), ij1Var.a());
    }

    public final Bitmap b(byte[] bArr, Rect rect) throws IOException, mp0 {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e) {
            throw new mp0(1, "Failed to decode JPEG.", e);
        }
    }
}
