package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes.dex */
public final class xv2 {
    public static final String e = mv2.u("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");
    public static xv2 f;
    public List a;
    public String b;
    public final Context c;
    public final Handler d;

    public class a extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;

        public a(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            String strH = dw2.h(this.a);
            if (TextUtils.isEmpty(strH)) {
                return;
            }
            if ((this.b & 1) > 0) {
                try {
                    if (Settings.System.canWrite(xv2.this.c)) {
                        Settings.System.putString(xv2.this.c.getContentResolver(), xv2.this.b, strH);
                    }
                } catch (Exception unused) {
                }
            }
            if ((this.b & 16) > 0) {
                zv2.b(xv2.this.c, xv2.this.b, strH);
            }
            if ((this.b & 256) > 0) {
                SharedPreferences.Editor editorEdit = xv2.this.c.getSharedPreferences(xv2.e, 0).edit();
                editorEdit.putString(xv2.this.b, strH);
                editorEdit.apply();
            }
        }
    }

    public xv2(Context context) {
        this.c = context.getApplicationContext();
        if (Looper.myLooper() == null) {
            this.d = new b(Looper.getMainLooper(), this);
        } else {
            this.d = new b(this);
        }
    }

    public static xv2 b(Context context) {
        if (f == null) {
            synchronized (xv2.class) {
                try {
                    if (f == null) {
                        f = new xv2(context);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public final void d(String str) {
        this.b = str;
    }

    public final synchronized void e(String str, int i) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new a(str, i).start();
            return;
        }
        String strH = dw2.h(str);
        if (!TextUtils.isEmpty(strH)) {
            if ((i & 1) > 0) {
                try {
                    Settings.System.putString(this.c.getContentResolver(), this.b, strH);
                } catch (Exception unused) {
                }
            }
            if ((i & 16) > 0) {
                zv2.b(this.c, this.b, strH);
            }
            if ((i & 256) > 0) {
                SharedPreferences.Editor editorEdit = this.c.getSharedPreferences(e, 0).edit();
                editorEdit.putString(this.b, strH);
                editorEdit.apply();
            }
        }
    }

    public final void g(String str) {
        List list = this.a;
        if (list != null) {
            list.clear();
            this.a.add(str);
        }
        e(str, 273);
    }

    public static final class b extends Handler {
        public final WeakReference a;

        public b(xv2 xv2Var) {
            this.a = new WeakReference(xv2Var);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            xv2 xv2Var = (xv2) this.a.get();
            if (xv2Var == null || message == null || (obj = message.obj) == null) {
                return;
            }
            xv2Var.e((String) obj, message.what);
        }

        public b(Looper looper, xv2 xv2Var) {
            super(looper);
            this.a = new WeakReference(xv2Var);
        }
    }
}
