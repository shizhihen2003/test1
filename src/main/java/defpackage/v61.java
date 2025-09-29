package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.leancloud.LCStatus;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class v61 implements Handler.Callback {
    public String a;
    public boolean b;
    public boolean c;
    public int d;
    public ah1 e;
    public List f;
    public Handler g;

    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ ws0 b;

        public a(Context context, ws0 ws0Var) {
            this.a = context;
            this.b = ws0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                v61.this.g.sendMessage(v61.this.g.obtainMessage(1));
                File fileD = v61.this.d(this.a, this.b);
                Message messageObtainMessage = v61.this.g.obtainMessage(0);
                messageObtainMessage.arg1 = this.b.a();
                messageObtainMessage.obj = fileD;
                Bundle bundle = new Bundle();
                bundle.putString(LCStatus.ATTR_SOURCE, this.b.b());
                messageObtainMessage.setData(bundle);
                v61.this.g.sendMessage(messageObtainMessage);
            } catch (Exception unused) {
                Message messageObtainMessage2 = v61.this.g.obtainMessage(2);
                messageObtainMessage2.arg1 = this.b.a();
                Bundle bundle2 = new Bundle();
                bundle2.putString(LCStatus.ATTR_SOURCE, this.b.b());
                messageObtainMessage2.setData(bundle2);
                v61.this.g.sendMessage(messageObtainMessage2);
            }
        }
    }

    public static class b {
        public Context a;
        public String b;
        public boolean c;
        public ah1 f;
        public boolean d = true;
        public int e = 100;
        public List g = new ArrayList();

        public class a extends us0 {
            public final /* synthetic */ File a;
            public final /* synthetic */ int b;

            public a(File file, int i) {
                this.a = file;
                this.b = i;
            }

            @Override // defpackage.ws0
            public int a() {
                return this.b;
            }

            @Override // defpackage.ws0
            public String b() {
                return this.a.getAbsolutePath();
            }

            @Override // defpackage.us0
            public InputStream d() {
                return s8.d().f(this.a.getAbsolutePath());
            }
        }

        /* renamed from: v61$b$b, reason: collision with other inner class name */
        public class C0112b extends us0 {
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;

            public C0112b(String str, int i) {
                this.a = str;
                this.b = i;
            }

            @Override // defpackage.ws0
            public int a() {
                return this.b;
            }

            @Override // defpackage.ws0
            public String b() {
                return this.a;
            }

            @Override // defpackage.us0
            public InputStream d() {
                return s8.d().f(this.a);
            }
        }

        public class c extends us0 {
            public final /* synthetic */ Uri a;
            public final /* synthetic */ int b;

            public c(Uri uri, int i) {
                this.a = uri;
                this.b = i;
            }

            @Override // defpackage.ws0
            public int a() {
                return this.b;
            }

            @Override // defpackage.ws0
            public String b() {
                return xr.d(this.a.toString()) ? this.a.toString() : this.a.getPath();
            }

            @Override // defpackage.us0
            public InputStream d() {
                return b.this.d ? s8.d().e(b.this.a.getContentResolver(), this.a) : b.this.a.getContentResolver().openInputStream(this.a);
            }
        }

        public b(Context context) {
            this.a = context;
        }

        public static /* synthetic */ ph1 e(b bVar) {
            bVar.getClass();
            return null;
        }

        public static /* synthetic */ qg1 g(b bVar) {
            bVar.getClass();
            return null;
        }

        public static /* synthetic */ iv j(b bVar) {
            bVar.getClass();
            return null;
        }

        public final v61 k() {
            return new v61(this, null);
        }

        public b l(int i) {
            this.e = i;
            return this;
        }

        public void m() {
            k().i(this.a);
        }

        public final b n(Uri uri, int i) {
            this.g.add(new c(uri, i));
            return this;
        }

        public final b o(File file, int i) {
            this.g.add(new a(file, i));
            return this;
        }

        public final b p(String str, int i) {
            this.g.add(new C0112b(str, i));
            return this;
        }

        public b q(List list) {
            int i = -1;
            for (Object obj : list) {
                i++;
                if (obj instanceof String) {
                    p((String) obj, i);
                } else if (obj instanceof File) {
                    o((File) obj, i);
                } else {
                    if (!(obj instanceof Uri)) {
                        throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                    }
                    n((Uri) obj, i);
                }
            }
            return this;
        }

        public b r(ah1 ah1Var) {
            this.f = ah1Var;
            return this;
        }
    }

    public /* synthetic */ v61(b bVar, a aVar) {
        this(bVar);
    }

    public static File g(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return null;
        }
        File file = new File(externalCacheDir, str);
        if (file.mkdirs() || (file.exists() && file.isDirectory())) {
            return file;
        }
        return null;
    }

    public static b j(Context context) {
        return new b(context);
    }

    public final File d(Context context, ws0 ws0Var) {
        try {
            return e(context, ws0Var);
        } finally {
            ws0Var.close();
        }
    }

    public final File e(Context context, ws0 ws0Var) {
        xr xrVar = xr.SINGLE;
        File fileH = h(context, xrVar.a(ws0Var));
        String strB = xr.d(ws0Var.b()) ? w61.b(context, Uri.parse(ws0Var.b())) : ws0Var.b();
        return xrVar.g(this.d, strB) ? new c90(ws0Var, fileH, this.b).a() : new File(strB);
    }

    public final File f(Context context) {
        return g(context, "luban_disk_cache");
    }

    public final File h(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = f(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        ah1 ah1Var;
        int i = message.what;
        if (i == 0) {
            ah1 ah1Var2 = this.e;
            if (ah1Var2 == null) {
                return false;
            }
            ah1Var2.a(message.getData().getString(LCStatus.ATTR_SOURCE), (File) message.obj);
            return false;
        }
        if (i != 1) {
            if (i != 2 || (ah1Var = this.e) == null) {
                return false;
            }
            ah1Var.onError(message.getData().getString(LCStatus.ATTR_SOURCE), (Throwable) message.obj);
            return false;
        }
        ah1 ah1Var3 = this.e;
        if (ah1Var3 == null) {
            return false;
        }
        ah1Var3.onStart();
        return false;
    }

    public final void i(Context context) {
        List list = this.f;
        if (list == null || list.size() == 0) {
            ah1 ah1Var = this.e;
            if (ah1Var != null) {
                ah1Var.onError("", new NullPointerException("image file cannot be null"));
                return;
            }
            return;
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new a(context, (ws0) it.next()));
            it.remove();
        }
    }

    public v61(b bVar) {
        this.a = bVar.b;
        this.b = bVar.c;
        this.c = bVar.d;
        b.e(bVar);
        this.f = bVar.g;
        b.g(bVar);
        this.e = bVar.f;
        this.d = bVar.e;
        b.j(bVar);
        this.g = new Handler(Looper.getMainLooper(), this);
    }
}
