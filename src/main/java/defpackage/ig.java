package defpackage;

import android.os.Bundle;
import android.os.IBinder;

/* loaded from: classes.dex */
public final class ig {
    public static final ig a = new ig();

    public static final void a(Bundle bundle, String str, IBinder iBinder) {
        rt0.f(bundle, "bundle");
        rt0.f(str, "key");
        bundle.putBinder(str, iBinder);
    }
}
