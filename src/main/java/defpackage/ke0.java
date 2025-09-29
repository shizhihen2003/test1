package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public abstract class ke0 extends je0 {
    public static boolean e(File file) {
        rt0.f(file, "<this>");
        while (true) {
            boolean z = true;
            for (File file2 : je0.d(file)) {
                if (!file2.delete() && file2.exists()) {
                    z = false;
                } else {
                    if (z) {
                        break;
                    }
                    z = false;
                }
            }
            return z;
        }
    }
}
