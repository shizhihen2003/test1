package androidx.camera.core;

import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.e;
import androidx.camera.core.j;
import defpackage.b41;
import defpackage.gr0;
import defpackage.p42;
import defpackage.rn1;
import defpackage.rq0;
import java.nio.ByteBuffer;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    public enum a {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static boolean c(j jVar) {
        if (!i(jVar)) {
            b41.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (d(jVar) != a.ERROR_CONVERSION) {
            return true;
        }
        b41.c("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    public static a d(j jVar) {
        int width = jVar.getWidth();
        int height = jVar.getHeight();
        int iA = jVar.c()[0].a();
        int iA2 = jVar.c()[1].a();
        int iA3 = jVar.c()[2].a();
        int iB = jVar.c()[0].b();
        int iB2 = jVar.c()[1].b();
        return nativeShiftPixel(jVar.c()[0].getBuffer(), iA, jVar.c()[1].getBuffer(), iA2, jVar.c()[2].getBuffer(), iA3, iB, iB2, width, height, iB, iB2, iB2) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static j e(rq0 rq0Var, byte[] bArr) {
        rn1.a(rq0Var.d() == 256);
        rn1.g(bArr);
        Surface surfaceA = rq0Var.a();
        rn1.g(surfaceA);
        if (nativeWriteJpegToSurface(bArr, surfaceA) != 0) {
            b41.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        j jVarC = rq0Var.c();
        if (jVarC == null) {
            b41.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return jVarC;
    }

    public static j f(final j jVar, rq0 rq0Var, ByteBuffer byteBuffer, int i, boolean z) {
        if (!i(jVar)) {
            b41.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!h(i)) {
            b41.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (g(jVar, rq0Var.a(), byteBuffer, i, z) == a.ERROR_CONVERSION) {
            b41.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            b41.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(a)));
            a++;
        }
        final j jVarC = rq0Var.c();
        if (jVarC == null) {
            b41.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        p42 p42Var = new p42(jVarC);
        p42Var.addOnImageCloseListener(new e.a() { // from class: mq0
            @Override // androidx.camera.core.e.a
            public final void b(j jVar2) {
                ImageProcessingUtil.j(jVarC, jVar, jVar2);
            }
        });
        return p42Var;
    }

    public static a g(j jVar, Surface surface, ByteBuffer byteBuffer, int i, boolean z) {
        int width = jVar.getWidth();
        int height = jVar.getHeight();
        int iA = jVar.c()[0].a();
        int iA2 = jVar.c()[1].a();
        int iA3 = jVar.c()[2].a();
        int iB = jVar.c()[0].b();
        int iB2 = jVar.c()[1].b();
        return nativeConvertAndroid420ToABGR(jVar.c()[0].getBuffer(), iA, jVar.c()[1].getBuffer(), iA2, jVar.c()[2].getBuffer(), iA3, iB, iB2, surface, byteBuffer, width, height, z ? iB : 0, z ? iB2 : 0, z ? iB2 : 0, i) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static boolean h(int i) {
        return i == 0 || i == 90 || i == 180 || i == 270;
    }

    public static boolean i(j jVar) {
        return jVar.S() == 35 && jVar.c().length == 3;
    }

    public static /* synthetic */ void j(j jVar, j jVar2, j jVar3) {
        if (jVar == null || jVar2 == null) {
            return;
        }
        jVar2.close();
    }

    public static /* synthetic */ void k(j jVar, j jVar2, j jVar3) {
        if (jVar == null || jVar2 == null) {
            return;
        }
        jVar2.close();
    }

    public static j l(final j jVar, rq0 rq0Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (!i(jVar)) {
            b41.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!h(i)) {
            b41.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        a aVar = a.ERROR_CONVERSION;
        if ((i > 0 ? m(jVar, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i) : aVar) == aVar) {
            b41.c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final j jVarC = rq0Var.c();
        if (jVarC == null) {
            b41.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        p42 p42Var = new p42(jVarC);
        p42Var.addOnImageCloseListener(new e.a() { // from class: nq0
            @Override // androidx.camera.core.e.a
            public final void b(j jVar2) {
                ImageProcessingUtil.k(jVarC, jVar, jVar2);
            }
        });
        return p42Var;
    }

    public static a m(j jVar, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        int width = jVar.getWidth();
        int height = jVar.getHeight();
        int iA = jVar.c()[0].a();
        int iA2 = jVar.c()[1].a();
        int iA3 = jVar.c()[2].a();
        int iB = jVar.c()[1].b();
        Image imageB = gr0.b(imageWriter);
        if (imageB == null) {
            return a.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(jVar.c()[0].getBuffer(), iA, jVar.c()[1].getBuffer(), iA2, jVar.c()[2].getBuffer(), iA3, iB, imageB.getPlanes()[0].getBuffer(), imageB.getPlanes()[0].getRowStride(), imageB.getPlanes()[0].getPixelStride(), imageB.getPlanes()[1].getBuffer(), imageB.getPlanes()[1].getRowStride(), imageB.getPlanes()[1].getPixelStride(), imageB.getPlanes()[2].getBuffer(), imageB.getPlanes()[2].getRowStride(), imageB.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i) != 0) {
            return a.ERROR_CONVERSION;
        }
        gr0.e(imageWriter, imageB);
        return a.SUCCESS;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, ByteBuffer byteBuffer4, int i5, int i6, ByteBuffer byteBuffer5, int i7, int i8, ByteBuffer byteBuffer6, int i9, int i10, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i11, int i12, int i13);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
