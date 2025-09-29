package defpackage;

import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class ae0 extends IOException {
    public final File a;
    public final File b;
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae0(File file, File file2, String str) {
        super(ba0.b(file, file2, str));
        rt0.f(file, "file");
        this.a = file;
        this.b = file2;
        this.c = str;
    }
}
