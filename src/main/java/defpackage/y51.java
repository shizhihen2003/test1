package defpackage;

import java.io.Closeable;
import java.io.InputStream;

/* loaded from: classes.dex */
public interface y51 extends Closeable {
    String contentType();

    String error();

    boolean isSuccessful();

    InputStream w();
}
