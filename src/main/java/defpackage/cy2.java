package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class cy2 extends gy2 {
    public int b;
    public String c;

    public cy2(String str, gy2 gy2Var) {
        super(gy2Var);
        this.b = 30;
        this.c = str;
    }

    public static int f(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            mw2.o(th, "fus", "gfn");
            return 0;
        }
    }

    @Override // defpackage.gy2
    public final boolean c() {
        return f(this.c) >= this.b;
    }
}
