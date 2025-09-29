package defpackage;

import android.content.Context;
import android.os.Message;
import defpackage.zu2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r33 extends Thread {
    public Context a;
    public tr2 b;

    public r33(Context context, tr2 tr2Var) {
        this.a = context;
        this.b = tr2Var;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (h81.a()) {
                dv2.a().c(this.a);
                lv2 lv2VarF = ut2.f();
                zu2.c cVarB = zu2.b(this.a, lv2VarF, "11K;145");
                if (zu2.a != 1) {
                    Message messageObtainMessage = this.b.o().obtainMessage();
                    messageObtainMessage.what = 2;
                    String str = cVarB.c;
                    if (str != null) {
                        messageObtainMessage.obj = str;
                    }
                    this.b.o().sendMessage(messageObtainMessage);
                }
                if (cVarB != null) {
                    if (cVarB.g != null) {
                        ut2.f().c(cVarB.g.a);
                    }
                    JSONObject jSONObject = cVarB.a;
                    if (jSONObject != null) {
                        int i = z33.q;
                        if (jSONObject.has("t")) {
                            i = jSONObject.getInt("t");
                        }
                        ws2.b();
                        ws2.h("period_day", i);
                        if (jSONObject.has("able")) {
                            boolean zV = zu2.v(jSONObject.getString("able"), false);
                            ws2.b();
                            ws2.f("UpdateDataActiveEnable", zV);
                            h81.d(zV);
                        }
                        if (jSONObject.has("oi")) {
                            z33.c(zu2.v(jSONObject.getString("oi"), false));
                        }
                    }
                }
                z33.p = lv2VarF;
                mw2.g(this.a, lv2VarF);
                interrupt();
            }
        } catch (Throwable th) {
            interrupt();
            mw2.o(th, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th.printStackTrace();
        }
    }
}
