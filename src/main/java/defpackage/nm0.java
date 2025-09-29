package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class nm0 extends IOException {
    private static final long serialVersionUID = 1;
    public final int a;

    public nm0(int i) {
        this("Http request failed", i);
    }

    public nm0(String str, int i) {
        this(str, i, null);
    }

    public nm0(String str, int i, Throwable th) {
        super(str + ", status code: " + i, th);
        this.a = i;
    }
}
