package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes.dex */
public final class u23 extends Handler {
    public t23 a;

    public u23(Looper looper, t23 t23Var) {
        super(looper);
        this.a = t23Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String str;
        switch (message.what) {
            case 1001:
                try {
                    this.a.j((os0) message.obj);
                    return;
                } catch (Throwable th) {
                    th = th;
                    str = "ACTION_SET_OPTION";
                    break;
                }
            case 1002:
                try {
                    this.a.i((ms0) message.obj);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    str = "ACTION_SET_LISTENER";
                    break;
                }
            case 1003:
                try {
                    this.a.m((ms0) message.obj);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    str = "ACTION_REMOVE_LISTENER";
                    break;
                }
            case 1004:
                try {
                    this.a.f();
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    str = "ACTION_START_LOCATION";
                    break;
                }
            case WebSocketProtocol.CLOSE_NO_STATUS_CODE /* 1005 */:
                try {
                    this.a.l();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    str = "ACTION_GET_LOCATION";
                    break;
                }
            case 1006:
                try {
                    this.a.n();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    str = "ACTION_STOP_LOCATION";
                    break;
                }
            case 1007:
                try {
                    this.a.o();
                    return;
                } catch (Throwable th7) {
                    k33.b(th7, "ClientActionHandler", "ACTION_DESTROY");
                    return;
                }
            default:
                return;
        }
        k33.b(th, "ClientActionHandler", str);
    }
}
