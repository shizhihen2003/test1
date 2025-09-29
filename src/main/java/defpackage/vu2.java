package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import cn.leancloud.command.ConversationControlPacket;
import cn.leancloud.websocket.OKWebSocketClient;
import defpackage.ct0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vu2 implements fn0 {
    public Context a;
    public ct0.a b;
    public Handler c = fu2.a();
    public dt0 d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = fu2.a().obtainMessage();
            messageObtainMessage.obj = vu2.this.b;
            messageObtainMessage.arg1 = 5;
            try {
                try {
                    vu2 vu2Var = vu2.this;
                    ArrayList<? extends Parcelable> arrayListD = vu2Var.d(vu2Var.d);
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArrayList(ConversationControlPacket.ConversationControlOp.MEMBER_COUNT_QUERY_RESULT, arrayListD);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.what = OKWebSocketClient.CODE.NORMAL_CLOSE;
                } catch (b e) {
                    messageObtainMessage.what = e.b();
                }
            } finally {
                vu2.this.c.sendMessage(messageObtainMessage);
            }
        }
    }

    public vu2(Context context, dt0 dt0Var) {
        this.a = context.getApplicationContext();
        this.d = dt0Var;
    }

    @Override // defpackage.fn0
    public final void a() {
        try {
            su2.a().b(new a());
        } catch (Throwable th) {
            au2.d(th, "Inputtips", "requestInputtipsAsynThrowable");
        }
    }

    @Override // defpackage.fn0
    public final void b(ct0.a aVar) {
        this.b = aVar;
    }

    public final ArrayList d(dt0 dt0Var) throws b {
        try {
            du2.c(this.a);
            if (dt0Var == null) {
                throw new b("无效的参数 - IllegalArgumentException");
            }
            if (dt0Var.c() == null || dt0Var.c().equals("")) {
                throw new b("无效的参数 - IllegalArgumentException");
            }
            return (ArrayList) new bu2(this.a, dt0Var).N();
        } catch (Throwable th) {
            au2.d(th, "Inputtips", "requestInputtips");
            if (th instanceof b) {
                throw th;
            }
            return null;
        }
    }
}
