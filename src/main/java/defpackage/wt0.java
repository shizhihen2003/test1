package defpackage;

import java.io.UnsupportedEncodingException;

/* loaded from: classes2.dex */
public class wt0 extends RuntimeException {
    public final UnsupportedEncodingException a;

    public wt0(UnsupportedEncodingException unsupportedEncodingException) {
        if (unsupportedEncodingException == null) {
            throw new IllegalArgumentException();
        }
        this.a = unsupportedEncodingException;
    }
}
