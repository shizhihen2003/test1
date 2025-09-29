package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import defpackage.qq0;
import defpackage.x50;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* loaded from: classes.dex */
public final class d60 {
    public static final hi1 f = hi1.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", b00.c);
    public static final hi1 g = hi1.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final hi1 h = x50.h;
    public static final hi1 i;
    public static final hi1 j;
    public static final Set k;
    public static final b l;
    public static final Set m;
    public static final Queue n;
    public final ee a;
    public final DisplayMetrics b;
    public final r8 c;
    public final List d;
    public final il0 e = il0.b();

    public class a implements b {
        @Override // d60.b
        public void a() {
        }

        @Override // d60.b
        public void b(ee eeVar, Bitmap bitmap) {
        }
    }

    public interface b {
        void a();

        void b(ee eeVar, Bitmap bitmap);
    }

    static {
        Boolean bool = Boolean.FALSE;
        i = hi1.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        j = hi1.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        l = new a();
        m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        n = ck2.f(0);
    }

    public d60(List list, DisplayMetrics displayMetrics, ee eeVar, r8 r8Var) {
        this.d = list;
        this.b = (DisplayMetrics) qn1.d(displayMetrics);
        this.a = (ee) qn1.d(eeVar);
        this.c = (r8) qn1.d(r8Var);
    }

    public static int a(double d) {
        return x((d / (r1 / r0)) * x(l(d) * d));
    }

    public static void c(ImageHeaderParser.ImageType imageType, qq0 qq0Var, b bVar, ee eeVar, x50 x50Var, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) {
        int i7;
        int i8;
        int iFloor;
        int iFloor2;
        if (i3 <= 0 || i4 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to determine dimensions for: ");
                sb.append(imageType);
                sb.append(" with target [");
                sb.append(i5);
                sb.append("x");
                sb.append(i6);
                sb.append("]");
                return;
            }
            return;
        }
        if (r(i2)) {
            i8 = i3;
            i7 = i4;
        } else {
            i7 = i3;
            i8 = i4;
        }
        float fB = x50Var.b(i7, i8, i5, i6);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + x50Var + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        }
        x50.g gVarA = x50Var.a(i7, i8, i5, i6);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f2 = i7;
        float f3 = i8;
        int iX = i7 / x(fB * f2);
        int iX2 = i8 / x(fB * f3);
        x50.g gVar = x50.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (gVarA == gVar && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f2 / fMin);
            iFloor2 = (int) Math.ceil(f3 / fMin);
            int i9 = iMax / 8;
            if (i9 > 0) {
                iFloor /= i9;
                iFloor2 /= i9;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f4 = iMax;
            iFloor = (int) Math.floor(f2 / f4);
            iFloor2 = (int) Math.floor(f3 / f4);
        } else if (imageType.isWebp()) {
            float f5 = iMax;
            iFloor = Math.round(f2 / f5);
            iFloor2 = Math.round(f3 / f5);
        } else if (i7 % iMax == 0 && i8 % iMax == 0) {
            iFloor = i7 / iMax;
            iFloor2 = i8 / iMax;
        } else {
            int[] iArrM = m(qq0Var, options, bVar, eeVar);
            iFloor = iArrM[0];
            iFloor2 = iArrM[1];
        }
        double dB = x50Var.b(iFloor, iFloor2, i5, i6);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculate scaling, source: [");
            sb2.append(i3);
            sb2.append("x");
            sb2.append(i4);
            sb2.append("], degreesToRotate: ");
            sb2.append(i2);
            sb2.append(", target: [");
            sb2.append(i5);
            sb2.append("x");
            sb2.append(i6);
            sb2.append("], power of two scaled: [");
            sb2.append(iFloor);
            sb2.append("x");
            sb2.append(iFloor2);
            sb2.append("], exact scale factor: ");
            sb2.append(fB);
            sb2.append(", power of 2 sample size: ");
            sb2.append(iMax);
            sb2.append(", adjusted scale factor: ");
            sb2.append(dB);
            sb2.append(", target density: ");
            sb2.append(options.inTargetDensity);
            sb2.append(", density: ");
            sb2.append(options.inDensity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap i(defpackage.qq0 r4, android.graphics.BitmapFactory.Options r5, d60.b r6, defpackage.ee r7) {
        /*
            boolean r0 = r5.inJustDecodeBounds
            if (r0 != 0) goto La
            r6.a()
            r4.c()
        La:
            int r0 = r5.outWidth
            int r1 = r5.outHeight
            java.lang.String r2 = r5.outMimeType
            java.util.concurrent.locks.Lock r3 = defpackage.bg2.h()
            r3.lock()
            android.graphics.Bitmap r4 = r4.b(r5)     // Catch: java.lang.Throwable -> L23 java.lang.IllegalArgumentException -> L25
            java.util.concurrent.locks.Lock r5 = defpackage.bg2.h()
            r5.unlock()
            return r4
        L23:
            r4 = move-exception
            goto L42
        L25:
            r3 = move-exception
            java.io.IOException r0 = u(r3, r0, r1, r2, r5)     // Catch: java.lang.Throwable -> L23
            android.graphics.Bitmap r1 = r5.inBitmap     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L41
            r7.c(r1)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L40
            r1 = 0
            r5.inBitmap = r1     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L40
            android.graphics.Bitmap r4 = i(r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L40
            java.util.concurrent.locks.Lock r5 = defpackage.bg2.h()
            r5.unlock()
            return r4
        L40:
            throw r0     // Catch: java.lang.Throwable -> L23
        L41:
            throw r0     // Catch: java.lang.Throwable -> L23
        L42:
            java.util.concurrent.locks.Lock r5 = defpackage.bg2.h()
            r5.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d60.i(qq0, android.graphics.BitmapFactory$Options, d60$b, ee):android.graphics.Bitmap");
    }

    public static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options options;
        Queue queue = n;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            w(options);
        }
        return options;
    }

    public static int l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    public static int[] m(qq0 qq0Var, BitmapFactory.Options options, b bVar, ee eeVar) {
        options.inJustDecodeBounds = true;
        i(qq0Var, options, bVar, eeVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    public static boolean r(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public static boolean s(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    public static void t(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoded ");
        sb.append(j(bitmap));
        sb.append(" from [");
        sb.append(i2);
        sb.append("x");
        sb.append(i3);
        sb.append("] ");
        sb.append(str);
        sb.append(" with inBitmap ");
        sb.append(n(options));
        sb.append(" for [");
        sb.append(i4);
        sb.append("x");
        sb.append(i5);
        sb.append("], sample size: ");
        sb.append(options.inSampleSize);
        sb.append(", density: ");
        sb.append(options.inDensity);
        sb.append(", target density: ");
        sb.append(options.inTargetDensity);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        sb.append(", duration: ");
        sb.append(v31.a(j2));
    }

    public static IOException u(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    public static void v(BitmapFactory.Options options) {
        w(options);
        Queue queue = n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int x(double d) {
        return (int) (d + 0.5d);
    }

    public static void y(BitmapFactory.Options options, ee eeVar, int i2, int i3) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = eeVar.e(i2, i3, config);
    }

    public final void b(qq0 qq0Var, b00 b00Var, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        if (this.e.i(i2, i3, options, z, z2)) {
            return;
        }
        if (b00Var == b00.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
        } catch (IOException unused) {
            if (Log.isLoggable("Downsampler", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Cannot determine whether the image has alpha or not from header, format ");
                sb.append(b00Var);
            }
        }
        Bitmap.Config config = qq0Var.d().hasAlpha() ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    public final px1 d(qq0 qq0Var, int i2, int i3, ji1 ji1Var, b bVar) {
        byte[] bArr = (byte[]) this.c.d(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        b00 b00Var = (b00) ji1Var.c(f);
        tn1 tn1Var = (tn1) ji1Var.c(g);
        x50 x50Var = (x50) ji1Var.c(x50.h);
        boolean zBooleanValue = ((Boolean) ji1Var.c(i)).booleanValue();
        hi1 hi1Var = j;
        try {
            return ge.c(h(qq0Var, optionsK, x50Var, b00Var, tn1Var, ji1Var.c(hi1Var) != null && ((Boolean) ji1Var.c(hi1Var)).booleanValue(), i2, i3, zBooleanValue, bVar), this.a);
        } finally {
            v(optionsK);
            this.c.put(bArr);
        }
    }

    public px1 e(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, ji1 ji1Var) {
        return d(new qq0.c(parcelFileDescriptor, this.d, this.c), i2, i3, ji1Var, l);
    }

    public px1 f(InputStream inputStream, int i2, int i3, ji1 ji1Var, b bVar) {
        return d(new qq0.b(inputStream, this.d, this.c), i2, i3, ji1Var, bVar);
    }

    public px1 g(ByteBuffer byteBuffer, int i2, int i3, ji1 ji1Var) {
        return d(new qq0.a(byteBuffer, this.d, this.c), i2, i3, ji1Var, l);
    }

    public final Bitmap h(qq0 qq0Var, BitmapFactory.Options options, x50 x50Var, b00 b00Var, tn1 tn1Var, boolean z, int i2, int i3, boolean z2, b bVar) {
        int i4;
        int i5;
        String str;
        int i6;
        int iRound;
        int i7;
        int i8;
        long jB = v31.b();
        int[] iArrM = m(qq0Var, options, bVar, this.a);
        int i9 = iArrM[0];
        int i10 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z3 = (i9 == -1 || i10 == -1) ? false : z;
        int iA = qq0Var.a();
        int i11 = bg2.i(iA);
        boolean zL = bg2.l(iA);
        if (i2 == Integer.MIN_VALUE) {
            i4 = i3;
            i5 = r(i11) ? i10 : i9;
        } else {
            i4 = i3;
            i5 = i2;
        }
        int i12 = i4 == Integer.MIN_VALUE ? r(i11) ? i9 : i10 : i4;
        ImageHeaderParser.ImageType imageTypeD = qq0Var.d();
        c(imageTypeD, qq0Var, bVar, this.a, x50Var, i11, i9, i10, i5, i12, options);
        b(qq0Var, b00Var, z3, zL, options, i5, i12);
        int i13 = Build.VERSION.SDK_INT;
        if (z(imageTypeD)) {
            if (i9 < 0 || i10 < 0 || !z2) {
                float f2 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i14 = options.inSampleSize;
                float f3 = i14;
                int iCeil = (int) Math.ceil(i9 / f3);
                int iCeil2 = (int) Math.ceil(i10 / f3);
                int iRound2 = Math.round(iCeil * f2);
                iRound = Math.round(iCeil2 * f2);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound2);
                    sb.append("x");
                    sb.append(iRound);
                    i7 = iRound2;
                    sb.append("] for source [");
                    sb.append(i9);
                    sb.append("x");
                    sb.append(i10);
                    sb.append("], sampleSize: ");
                    sb.append(i14);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f2);
                } else {
                    i7 = iRound2;
                }
                i8 = i7;
            } else {
                str = "Downsampler";
                i8 = i5;
                iRound = i12;
            }
            if (i8 > 0 && iRound > 0) {
                y(options, this.a, i8, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (tn1Var != null) {
            if (i13 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((tn1Var == tn1.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i13 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapI = i(qq0Var, options, bVar, this.a);
        bVar.b(this.a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            i6 = iA;
            t(i9, i10, str2, options, bitmapI, i2, i3, jB);
        } else {
            i6 = iA;
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.b.densityDpi);
        Bitmap bitmapM = bg2.m(this.a, bitmapI, i6);
        if (bitmapI.equals(bitmapM)) {
            return bitmapM;
        }
        this.a.c(bitmapI);
        return bitmapM;
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    public final boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }
}
