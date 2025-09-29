package defpackage;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

/* loaded from: classes.dex */
public final class jg {
    public static final jg a = new jg();

    public static final void a(Bundle bundle, String str, Size size) {
        rt0.f(bundle, "bundle");
        rt0.f(str, "key");
        bundle.putSize(str, size);
    }

    public static final void b(Bundle bundle, String str, SizeF sizeF) {
        rt0.f(bundle, "bundle");
        rt0.f(str, "key");
        bundle.putSizeF(str, sizeF);
    }
}
