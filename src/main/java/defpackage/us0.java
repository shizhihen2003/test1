package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public abstract class us0 implements ws0 {
    @Override // defpackage.ws0
    public InputStream c() {
        return d();
    }

    @Override // defpackage.ws0
    public void close() throws IOException {
        s8.d().a();
    }

    public abstract InputStream d();
}
