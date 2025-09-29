package defpackage;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Size;
import androidx.camera.core.j;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* loaded from: classes.dex */
public final class fo0 implements ei1 {

    public static abstract class a {
        public static a c(ij1 ij1Var, int i) {
            return new bb(ij1Var, i);
        }

        public abstract int a();

        public abstract ij1 b();
    }

    public static byte[] b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        byte[] bArr = new byte[iPosition];
        byteBuffer.rewind();
        byteBuffer.get(bArr, 0, iPosition);
        return bArr;
    }

    public static la0 c(byte[] bArr) throws mp0 {
        try {
            return la0.k(new ByteArrayInputStream(bArr));
        } catch (IOException e) {
            throw new mp0(0, "Failed to extract Exif from YUV-generated JPEG", e);
        }
    }

    @Override // defpackage.ei1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ij1 apply(a aVar) {
        ij1 ij1VarE;
        try {
            int iE = aVar.b().e();
            if (iE == 35) {
                ij1VarE = e(aVar);
            } else {
                if (iE != 256) {
                    throw new IllegalArgumentException("Unexpected format: " + iE);
                }
                ij1VarE = d(aVar);
            }
            return ij1VarE;
        } finally {
            ((j) aVar.b().c()).close();
        }
    }

    public final ij1 d(a aVar) {
        ij1 ij1VarB = aVar.b();
        byte[] bArrI = br0.i((j) ij1VarB.c());
        la0 la0VarD = ij1VarB.d();
        Objects.requireNonNull(la0VarD);
        return ij1.l(bArrI, la0VarD, 256, ij1VarB.h(), ij1VarB.b(), ij1VarB.f(), ij1VarB.g(), ij1VarB.a());
    }

    public final ij1 e(a aVar) {
        ij1 ij1VarB = aVar.b();
        j jVar = (j) ij1VarB.c();
        Rect rectB = ij1VarB.b();
        YuvImage yuvImage = new YuvImage(br0.q(jVar), 17, jVar.getWidth(), jVar.getHeight(), null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(rectB.width() * rectB.height() * 2);
        yuvImage.compressToJpeg(rectB, aVar.a(), new ta0(new yg(byteBufferAllocateDirect), na0.b(jVar, ij1VarB.f())));
        byte[] bArrB = b(byteBufferAllocateDirect);
        return ij1.l(bArrB, c(bArrB), 256, new Size(rectB.width(), rectB.height()), new Rect(0, 0, rectB.width(), rectB.height()), ij1VarB.f(), zf2.o(ij1VarB.g(), rectB), ij1VarB.a());
    }
}
