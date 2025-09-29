package defpackage;

import android.os.Looper;
import java.util.List;

/* loaded from: classes2.dex */
public final class d4 implements b71 {
    @Override // defpackage.b71
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // defpackage.b71
    public a71 b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new xk0(zk0.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // defpackage.b71
    public int c() {
        return 1073741823;
    }
}
