package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.leancloud.command.ConversationControlPacket;
import defpackage.ct0;
import defpackage.om1;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class fu2 extends Handler {
    public static fu2 a;

    public static class a {
        public nm1 a;
        public om1.a b;
    }

    public fu2() {
    }

    public static synchronized fu2 a() {
        try {
            if (a == null) {
                if (Looper.myLooper() == null || Looper.myLooper() != Looper.getMainLooper()) {
                    a = new fu2(Looper.getMainLooper());
                } else {
                    a = new fu2();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static void b(Message message) {
        int i = message.arg2;
        df2.a(message.obj);
        message.getData().getString("shareurlkey");
    }

    public static void c(Message message) {
        List list = (List) message.obj;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            df2.a(it.next());
            throw null;
        }
    }

    public static void d(Message message) {
        df2.a(message.obj);
    }

    public static void e(Message message) {
        List list = (List) message.obj;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            df2.a(it.next());
            throw null;
        }
    }

    public static void f(Message message) {
        df2.a(message.obj);
    }

    public static void g(Message message) {
        int i = message.what;
        if (i == 600) {
            df2.a(message.obj);
        } else if (i == 602) {
            df2.a(message.obj);
        }
    }

    public static void h(Message message) {
        om1.a aVar;
        Bundle data;
        int i = message.what;
        if (i != 603) {
            if (i == 604) {
                df2.a(message.obj);
            }
        } else {
            a aVar2 = (a) message.obj;
            if (aVar2 == null || (aVar = aVar2.b) == null || (data = message.getData()) == null) {
                return;
            }
            aVar.i(aVar2.a, data.getInt("errorCode"));
        }
    }

    public static void i(Message message) {
        if (message.what == 600) {
            df2.a(message.obj);
        }
    }

    public static void j(Message message) {
        ct0.a aVar = (ct0.a) message.obj;
        if (aVar == null) {
            return;
        }
        aVar.a(message.what == 1000 ? message.getData().getParcelableArrayList(ConversationControlPacket.ConversationControlOp.MEMBER_COUNT_QUERY_RESULT) : null, message.what);
    }

    public static void k(Message message) {
        int i = message.what;
        if (i == 201) {
            df2.a(message.obj);
        } else if (i == 200) {
            df2.a(message.obj);
        }
    }

    public static void l(Message message) {
        df2.a(message.obj);
    }

    public static void m(Message message) {
        df2.a(message.obj);
    }

    public static void n(Message message) {
        df2.a(message.obj);
    }

    public static void o(Message message) {
        df2.a(message.obj);
    }

    public static void p(Message message) {
        df2.a(message.obj);
    }

    public static void q(Message message) {
        df2.a(message.obj);
    }

    public static void r(Message message) {
        int i = message.what;
        if (i == 700) {
            df2.a(message.obj);
        } else if (i == 701) {
            df2.a(message.obj);
        }
    }

    public static void s(Message message) {
        int i = message.what;
        if (i == 1301) {
            df2.a(message.obj);
        } else if (i == 1302) {
            df2.a(message.obj);
        }
    }

    public static void t(Message message) {
        df2.a(message.obj);
    }

    public static void u(Message message) {
        df2.a(message.obj);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            int i = message.arg1;
            if (i == 101) {
                o(message);
                return;
            }
            switch (i) {
                case 1:
                    n(message);
                    break;
                case 2:
                    k(message);
                    break;
                case 3:
                    m(message);
                    break;
                case 4:
                    l(message);
                    break;
                case 5:
                    j(message);
                    break;
                case 6:
                    g(message);
                    break;
                case 7:
                    f(message);
                    break;
                case 8:
                    e(message);
                    break;
                case 9:
                    d(message);
                    break;
                case 10:
                    c(message);
                    break;
                case 11:
                    b(message);
                    break;
                case 12:
                    r(message);
                    break;
                case 13:
                    s(message);
                    break;
                case 14:
                    t(message);
                    break;
                default:
                    switch (i) {
                        case 16:
                            u(message);
                            break;
                        case 17:
                            p(message);
                            break;
                        case 18:
                            q(message);
                            break;
                        case 19:
                            h(message);
                            break;
                        case 20:
                            i(message);
                            break;
                    }
            }
        } catch (Throwable th) {
            au2.d(th, "MessageHandler", "handleMessage");
        }
    }

    public fu2(Looper looper) {
        super(looper);
    }
}
