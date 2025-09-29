package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes2.dex */
public abstract class ie0 extends he0 {
    public static byte[] a(File file) throws IOException {
        rt0.f(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrD = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrD, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrD = Arrays.copyOf(bArrD, i3);
                rt0.e(bArrD, "copyOf(...)");
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    ya0 ya0Var = new ya0(8193);
                    ya0Var.write(i5);
                    dh.b(fileInputStream, ya0Var, 0, 2, null);
                    int size = ya0Var.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrA = ya0Var.a();
                    byte[] bArrCopyOf = Arrays.copyOf(bArrD, size);
                    rt0.e(bArrCopyOf, "copyOf(...)");
                    bArrD = b9.d(bArrA, bArrCopyOf, i, 0, ya0Var.size());
                }
            }
            ss.a(fileInputStream, null);
            return bArrD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ss.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static void b(File file, byte[] bArr) throws IOException {
        rt0.f(file, "<this>");
        rt0.f(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            pi2 pi2Var = pi2.a;
            ss.a(fileOutputStream, null);
        } finally {
        }
    }
}
