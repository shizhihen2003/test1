package defpackage;

import android.content.Context;
import android.text.TextUtils;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.websocket.OKWebSocketClient;
import com.alibaba.idst.nui.Constants;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class sx2 {
    public static boolean a = false;
    public static int b = 20;
    public static int c = 20;
    public static WeakReference d;
    public static int e;

    public static class a extends my2 {
        public static int f = 1;
        public static int g = 2;
        public static int i = 3;
        public Context b;
        public rx2 c;
        public int d;
        public List e;

        public a(Context context, int i2) {
            this.b = context;
            this.d = i2;
        }

        @Override // defpackage.my2
        public final void a() {
            rx2 rx2Var;
            Throwable th;
            ByteArrayOutputStream byteArrayOutputStream;
            int i2 = this.d;
            if (i2 == 1) {
                try {
                    if (this.b != null && this.c != null) {
                        synchronized (sx2.class) {
                            try {
                                Context context = this.b;
                                if (context != null && (rx2Var = this.c) != null) {
                                    sx2.c(context, rx2Var.b());
                                    return;
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    mw2.o(th2, "stm", "as");
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    try {
                        if (this.b == null) {
                            return;
                        }
                        nx2 nx2VarA = tx2.a(sx2.d);
                        tx2.e(this.b, nx2VarA, kw2.e, OKWebSocketClient.CODE.NORMAL_CLOSE, 307200, Constants.ModeFullLocal);
                        if (nx2VarA.g == null) {
                            nx2VarA.g = new ux2(new yx2(this.b, new vx2(new zx2(new by2()))));
                        }
                        nx2VarA.h = Conversation.DEFAULT_CONVERSATION_EXPIRE_TIME_IN_MILLS;
                        if (TextUtils.isEmpty(nx2VarA.i)) {
                            nx2VarA.i = "cKey";
                        }
                        if (nx2VarA.f == null) {
                            Context context2 = this.b;
                            nx2VarA.f = new fy2(context2, nx2VarA.h, nx2VarA.i, new cy2(nx2VarA.a, new dy2(context2, sx2.a, sx2.c * 1024, sx2.b * 1024, "staticUpdate", sx2.e * 1024)));
                        }
                        ox2.a(nx2VarA);
                        return;
                    } catch (Throwable th3) {
                        mw2.o(th3, "stm", "usd");
                        return;
                    }
                }
                return;
            }
            try {
                synchronized (sx2.class) {
                    if (this.e != null && this.b != null) {
                        byte[] byteArray = new byte[0];
                        ByteArrayOutputStream byteArrayOutputStream2 = null;
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        try {
                            for (rx2 rx2Var2 : this.e) {
                                if (rx2Var2 != null) {
                                    byteArrayOutputStream.write(rx2Var2.b());
                                }
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                        } catch (Throwable th5) {
                            th = th5;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            try {
                                mw2.o(th, "stm", "aStB");
                                if (byteArrayOutputStream2 != null) {
                                    try {
                                        byteArrayOutputStream2.close();
                                    } catch (Throwable th6) {
                                        th = th6;
                                        th.printStackTrace();
                                        sx2.c(this.b, byteArray);
                                    }
                                }
                                sx2.c(this.b, byteArray);
                            } finally {
                            }
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th7) {
                            th = th7;
                            th.printStackTrace();
                            sx2.c(this.b, byteArray);
                        }
                        sx2.c(this.b, byteArray);
                    }
                }
            } catch (Throwable th8) {
                mw2.o(th8, "stm", "apb");
            }
        }

        public a(Context context, int i2, List list) {
            this(context, i2);
            this.e = list;
        }

        public a(Context context, int i2, rx2 rx2Var) {
            this(context, i2);
            this.c = rx2Var;
        }
    }

    public static void b(Context context) {
        ly2.f().d(new a(context, a.i));
    }

    public static /* synthetic */ void c(Context context, byte[] bArr) {
        nx2 nx2VarA = tx2.a(d);
        tx2.e(context, nx2VarA, kw2.e, OKWebSocketClient.CODE.NORMAL_CLOSE, 307200, Constants.ModeFullLocal);
        if (nx2VarA.e == null) {
            nx2VarA.e = new uw2();
        }
        try {
            ox2.c(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, nx2VarA);
        } catch (Throwable th) {
            mw2.o(th, "stm", "wts");
        }
    }

    public static synchronized void d(rx2 rx2Var, Context context) {
        ly2.f().d(new a(context, a.f, rx2Var));
    }

    public static synchronized void e(List list, Context context) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    ly2.f().d(new a(context, a.g, list));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void f(boolean z, int i) {
        a = z;
        e = Math.max(0, i);
    }

    public static synchronized void h(List list, Context context) {
        try {
            List listQ = gx2.q();
            if (listQ != null && listQ.size() > 0) {
                list.addAll(listQ);
            }
        } catch (Throwable unused) {
        }
        e(list, context);
    }
}
