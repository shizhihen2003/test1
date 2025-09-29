package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import cn.leancloud.websocket.OKWebSocketClient;
import defpackage.fu2;
import defpackage.gv2;
import defpackage.om1;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class wu2 implements sn0 {
    public static HashMap h;
    public om1.c a;
    public Context b;
    public om1.a c;
    public String d = "zh-CN";
    public om1.c e;
    public int f;
    public Handler g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            fu2.a aVar;
            Message messageObtainMessage = wu2.this.g.obtainMessage();
            messageObtainMessage.arg1 = 19;
            messageObtainMessage.what = 603;
            Bundle bundle = new Bundle();
            nm1 nm1VarK = null;
            try {
                try {
                    nm1VarK = wu2.this.k();
                    bundle.putInt("errorCode", OKWebSocketClient.CODE.NORMAL_CLOSE);
                    aVar = new fu2.a();
                } catch (b e) {
                    bundle.putInt("errorCode", e.b());
                    aVar = new fu2.a();
                }
                aVar.b = wu2.this.c;
                aVar.a = nm1VarK;
                messageObtainMessage.obj = aVar;
                messageObtainMessage.setData(bundle);
                wu2.this.g.sendMessage(messageObtainMessage);
            } catch (Throwable th) {
                fu2.a aVar2 = new fu2.a();
                aVar2.b = wu2.this.c;
                aVar2.a = nm1VarK;
                messageObtainMessage.obj = aVar2;
                messageObtainMessage.setData(bundle);
                wu2.this.g.sendMessage(messageObtainMessage);
                throw th;
            }
        }
    }

    public wu2(Context context, om1.c cVar) throws b {
        this.g = null;
        jv2 jv2VarA = gv2.a(context, zt2.a(false));
        if (jv2VarA.a != gv2.e.SuccessCode) {
            String str = jv2VarA.b;
            throw new b(str, 1, str, jv2VarA.a.a());
        }
        this.b = context.getApplicationContext();
        l(cVar);
        this.g = fu2.a();
    }

    @Override // defpackage.sn0
    public final void a() {
        try {
            su2.a().b(new a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final nm1 b(int i) {
        if (h(i)) {
            return (nm1) h.get(Integer.valueOf(i));
        }
        throw new IllegalArgumentException("page out of range");
    }

    public final void d(nm1 nm1Var) {
        int i;
        h = new HashMap();
        om1.c cVar = this.a;
        if (cVar == null || nm1Var == null || (i = this.f) <= 0 || i <= cVar.i()) {
            return;
        }
        h.put(Integer.valueOf(this.a.i()), nm1Var);
    }

    public final boolean e() {
        om1.c cVar = this.a;
        if (cVar == null) {
            return false;
        }
        return (au2.e(cVar.l()) && au2.e(this.a.d())) ? false : true;
    }

    public final boolean g() {
        j();
        return false;
    }

    public final boolean h(int i) {
        return i <= this.f && i >= 0;
    }

    public final boolean i() {
        j();
        return true;
    }

    public final om1.d j() {
        return null;
    }

    public final nm1 k() throws b {
        try {
            du2.c(this.b);
            if (!g() && !e()) {
                throw new b("无效的参数 - IllegalArgumentException");
            }
            if (!i()) {
                throw new b("无效的参数 - IllegalArgumentException");
            }
            om1.c cVar = this.a;
            if (cVar == null) {
                throw new b("无效的参数 - IllegalArgumentException");
            }
            if (!cVar.p(this.e)) {
                this.f = 0;
                this.e = this.a.clone();
                HashMap map = h;
                if (map != null) {
                    map.clear();
                }
            } else if (!this.a.p(this.e)) {
                throw null;
            }
            pu2.a().c(this.a.l());
            this.a.v(pu2.a().t(this.a.i()));
            this.a.w(pu2.a().u(this.a.j()));
            if (this.f == 0) {
                nm1 nm1Var = (nm1) new ju2(this.b, new ku2(this.a.clone(), null)).N();
                d(nm1Var);
                return nm1Var;
            }
            nm1 nm1VarB = b(this.a.i());
            if (nm1VarB != null) {
                return nm1VarB;
            }
            nm1 nm1Var2 = (nm1) new ju2(this.b, new ku2(this.a.clone(), null)).N();
            h.put(Integer.valueOf(this.a.i()), nm1Var2);
            return nm1Var2;
        } catch (b e) {
            au2.d(e, "PoiSearch", "searchPOI");
            throw new b(e.d());
        }
    }

    public final void l(om1.c cVar) {
        this.a = cVar;
    }

    @Override // defpackage.sn0
    public final void setOnPoiSearchListener(om1.a aVar) {
        this.c = aVar;
    }
}
