package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;

/* loaded from: classes.dex */
public final class v23 extends Handler {
    public t23 a;

    public v23(Looper looper, t23 t23Var) {
        super(looper);
        this.a = t23Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        try {
            t23 t23Var = this.a;
            if (t23Var != null) {
                t23Var.k((Inner_3dMap_location) message.obj);
            }
        } catch (Throwable th) {
            k33.b(th, "ClientResultHandler", "RESULT_LOCATION_FINISH");
        }
    }

    public v23(t23 t23Var) {
        this.a = t23Var;
    }
}
