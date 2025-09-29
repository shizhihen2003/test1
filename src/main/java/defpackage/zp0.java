package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.idst.nui.Constants;
import com.facebook.imageutils.JfifUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public class zp0 {
    public static final byte[] b = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    public final b a;

    public static class a {
        public final ByteBuffer a;

        public a(byte[] bArr, int i) {
            this.a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        public short a(int i) {
            return this.a.getShort(i);
        }

        public int b(int i) {
            return this.a.getInt(i);
        }

        public int c() {
            return this.a.remaining();
        }

        public void d(ByteOrder byteOrder) {
            this.a.order(byteOrder);
        }
    }

    public interface b {
        int a();

        int b(byte[] bArr, int i);

        short c();

        long skip(long j);
    }

    public static class c implements b {
        public final InputStream a;

        public c(InputStream inputStream) {
            this.a = inputStream;
        }

        @Override // zp0.b
        public int a() {
            return ((this.a.read() << 8) & 65280) | (this.a.read() & JfifUtil.MARKER_FIRST_BYTE);
        }

        @Override // zp0.b
        public int b(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int i3 = this.a.read(bArr, i - i2, i2);
                if (i3 == -1) {
                    break;
                }
                i2 -= i3;
            }
            return i - i2;
        }

        @Override // zp0.b
        public short c() {
            return (short) (this.a.read() & JfifUtil.MARKER_FIRST_BYTE);
        }

        @Override // zp0.b
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.a.skip(j2);
                if (jSkip <= 0) {
                    if (this.a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }
    }

    public zp0(InputStream inputStream) {
        this.a = new c(inputStream);
    }

    public static int a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    public static void b(pa0 pa0Var, int i, int i2, String str) throws Throwable {
        try {
            f(pa0Var, new pa0(str), i, i2);
        } catch (IOException e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0036 -> B:45:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.content.Context r3, int r4, int r5, android.net.Uri r6, android.net.Uri r7) throws java.lang.Throwable {
        /*
            if (r3 != 0) goto L3
            return
        L3:
            r0 = 0
            android.content.ContentResolver r1 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            java.io.InputStream r6 = r1.openInputStream(r6)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            pa0 r1 = new pa0     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            java.lang.String r2 = "rw"
            android.os.ParcelFileDescriptor r0 = r3.openFileDescriptor(r7, r2)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            pa0 r3 = new pa0     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            java.io.FileDescriptor r7 = r0.getFileDescriptor()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            f(r1, r3, r4, r5)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            if (r6 == 0) goto L31
            r6.close()     // Catch: java.io.IOException -> L2d
            goto L31
        L2d:
            r3 = move-exception
            r3.getMessage()
        L31:
            r0.close()     // Catch: java.io.IOException -> L35
            goto L59
        L35:
            r3 = move-exception
            r3.getMessage()
            goto L59
        L3a:
            r3 = move-exception
            r4 = r0
            r0 = r6
            goto L5b
        L3e:
            r3 = move-exception
            r4 = r0
            r0 = r6
            goto L47
        L42:
            r3 = move-exception
            r4 = r0
            goto L5b
        L45:
            r3 = move-exception
            r4 = r0
        L47:
            r3.getMessage()     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L54
            r0.close()     // Catch: java.io.IOException -> L50
            goto L54
        L50:
            r3 = move-exception
            r3.getMessage()
        L54:
            if (r4 == 0) goto L59
            r4.close()     // Catch: java.io.IOException -> L35
        L59:
            return
        L5a:
            r3 = move-exception
        L5b:
            if (r0 == 0) goto L65
            r0.close()     // Catch: java.io.IOException -> L61
            goto L65
        L61:
            r5 = move-exception
            r5.getMessage()
        L65:
            if (r4 == 0) goto L6f
            r4.close()     // Catch: java.io.IOException -> L6b
            goto L6f
        L6b:
            r4 = move-exception
            r4.getMessage()
        L6f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp0.c(android.content.Context, int, int, android.net.Uri, android.net.Uri):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:24:0x002f). Please report as a decompilation issue!!! */
    public static void d(Context context, int i, int i2, Uri uri, String str) throws IOException {
        if (context == null) {
            return;
        }
        InputStream inputStreamOpenInputStream = null;
        try {
        } catch (IOException e) {
            e.getMessage();
        }
        try {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                f(new pa0(inputStreamOpenInputStream), new pa0(str), i, i2);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
            } catch (IOException e2) {
                e2.getMessage();
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e3) {
                    e3.getMessage();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x001f -> B:23:0x002e). Please report as a decompilation issue!!! */
    public static void e(Context context, pa0 pa0Var, int i, int i2, Uri uri) throws IOException {
        if (context == null) {
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        try {
        } catch (IOException e) {
            e.getMessage();
        }
        try {
            try {
                parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
                f(pa0Var, new pa0(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), i, i2);
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException e2) {
                e2.getMessage();
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
            }
        } catch (Throwable th) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException e3) {
                    e3.getMessage();
                }
            }
            throw th;
        }
    }

    public static void f(pa0 pa0Var, pa0 pa0Var2, int i, int i2) throws Throwable {
        String[] strArr = {"FNumber", "DateTime", "DateTimeDigitized", "ExposureTime", "Flash", "FocalLength", "GPSAltitude", "GPSAltitudeRef", "GPSDateStamp", "GPSLatitude", "GPSLatitudeRef", "GPSLongitude", "GPSLongitudeRef", "GPSProcessingMethod", "GPSTimeStamp", "PhotographicSensitivity", "Make", "Model", "SubSecTime", "SubSecTimeDigitized", "SubSecTimeOriginal", "WhiteBalance"};
        for (int i3 = 0; i3 < 22; i3++) {
            String str = strArr[i3];
            String strG = pa0Var.g(str);
            if (!TextUtils.isEmpty(strG)) {
                pa0Var2.b0(str, strG);
            }
        }
        pa0Var2.b0("ImageWidth", String.valueOf(i));
        pa0Var2.b0("ImageLength", String.valueOf(i2));
        pa0Var2.b0("Orientation", Constants.ModeFullMix);
        pa0Var2.W();
    }

    public static boolean h(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    public static int k(a aVar) {
        ByteOrder byteOrder;
        short sA = aVar.a(6);
        if (sA == 19789) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (sA == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unknown endianness = ");
                sb.append((int) sA);
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        aVar.d(byteOrder);
        int iB = aVar.b(10) + 6;
        short sA2 = aVar.a(iB);
        for (int i = 0; i < sA2; i++) {
            int iA = a(iB, i);
            short sA3 = aVar.a(iA);
            if (sA3 == 274) {
                short sA4 = aVar.a(iA + 2);
                if (sA4 >= 1 && sA4 <= 12) {
                    int iB2 = aVar.b(iA + 4);
                    if (iB2 >= 0) {
                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Got tagIndex=");
                            sb2.append(i);
                            sb2.append(" tagType=");
                            sb2.append((int) sA3);
                            sb2.append(" formatCode=");
                            sb2.append((int) sA4);
                            sb2.append(" componentCount=");
                            sb2.append(iB2);
                        }
                        int i2 = iB2 + c[sA4];
                        if (i2 <= 4) {
                            int i3 = iA + 8;
                            if (i3 >= 0 && i3 <= aVar.c()) {
                                if (i2 >= 0 && i2 + i3 <= aVar.c()) {
                                    return aVar.a(i3);
                                }
                                if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("Illegal number of bytes for TI tag data tagType=");
                                    sb3.append((int) sA3);
                                }
                            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append("Illegal tagValueOffset=");
                                sb4.append(i3);
                                sb4.append(" tagType=");
                                sb4.append((int) sA3);
                            }
                        } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append("Got byte count > 4, not orientation, continuing, formatCode=");
                            sb5.append((int) sA4);
                        }
                    } else {
                        continue;
                    }
                } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("Got invalid format code = ");
                    sb6.append((int) sA4);
                }
            }
        }
        return -1;
    }

    public int g() {
        int iA = this.a.a();
        if (h(iA)) {
            int iJ = j();
            if (iJ == -1) {
                return -1;
            }
            return l(new byte[iJ], iJ);
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Parser doesn't handle magic number: ");
            sb.append(iA);
        }
        return -1;
    }

    public final boolean i(byte[] bArr, int i) {
        boolean z = bArr != null && i > b.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = b;
                if (i2 >= bArr2.length) {
                    break;
                }
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
                i2++;
            }
        }
        return z;
    }

    public final int j() {
        short sC;
        int iA;
        long j;
        long jSkip;
        do {
            short sC2 = this.a.c();
            if (sC2 != 255) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unknown segmentId=");
                    sb.append((int) sC2);
                }
                return -1;
            }
            sC = this.a.c();
            if (sC == 218 || sC == 217) {
                return -1;
            }
            iA = this.a.a() - 2;
            if (sC == 225) {
                return iA;
            }
            j = iA;
            jSkip = this.a.skip(j);
        } while (jSkip == j);
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unable to skip enough data, type: ");
            sb2.append((int) sC);
            sb2.append(", wanted to skip: ");
            sb2.append(iA);
            sb2.append(", but actually skipped: ");
            sb2.append(jSkip);
        }
        return -1;
    }

    public final int l(byte[] bArr, int i) {
        int iB = this.a.b(bArr, i);
        if (iB == i) {
            if (i(bArr, i)) {
                return k(new a(bArr, i));
            }
            return -1;
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unable to read exif segment data, length: ");
            sb.append(i);
            sb.append(", actually read: ");
            sb.append(iB);
        }
        return -1;
    }
}
