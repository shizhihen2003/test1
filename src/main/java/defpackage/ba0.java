package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public abstract class ba0 {
    public static final String b(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String string = sb.toString();
        rt0.e(string, "toString(...)");
        return string;
    }
}
