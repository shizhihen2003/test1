package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public class cy1 {
    public boolean a;
    public final Handler b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((px1) message.obj).recycle();
            return true;
        }
    }

    public synchronized void a(px1 px1Var, boolean z) {
        try {
            if (this.a || z) {
                this.b.obtainMessage(1, px1Var).sendToTarget();
            } else {
                this.a = true;
                px1Var.recycle();
                this.a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
