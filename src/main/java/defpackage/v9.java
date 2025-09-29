package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.imageutils.JfifUtil;
import defpackage.di1;
import java.io.File;
import java.util.StringTokenizer;
import org.opencv.core.Core;

/* loaded from: classes3.dex */
public class v9 {
    public static boolean f = false;
    public static boolean g = false;
    public di1 a;
    public x21 b;
    public String c;
    public Context d;
    public ServiceConnection e = new c();

    public class a implements ft0 {
        public x21 a;
        public final /* synthetic */ x21 b;
        public final /* synthetic */ Context c;

        public a(x21 x21Var, Context context) {
            this.b = x21Var;
            this.c = context;
            this.a = x21Var;
        }

        @Override // defpackage.ft0
        public void a() {
            if (v9.c(this.c)) {
                v9.f = true;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Init finished with status ");
            sb.append(2);
            this.a.a(2);
        }

        @Override // defpackage.ft0
        public void b() {
        }

        @Override // defpackage.ft0
        public String c() {
            return "OpenCV Manager";
        }

        @Override // defpackage.ft0
        public void cancel() {
            StringBuilder sb = new StringBuilder();
            sb.append("Init finished with status ");
            sb.append(3);
            this.a.a(3);
        }
    }

    public class b implements ft0 {
        public x21 a;
        public final /* synthetic */ x21 b;
        public final /* synthetic */ Context c;

        public b(x21 x21Var, Context context) {
            this.b = x21Var;
            this.c = context;
            this.a = x21Var;
        }

        @Override // defpackage.ft0
        public void a() {
        }

        @Override // defpackage.ft0
        public void b() {
            v9.c(this.c);
        }

        @Override // defpackage.ft0
        public String c() {
            return "OpenCV Manager";
        }

        @Override // defpackage.ft0
        public void cancel() {
            v9.f = false;
            StringBuilder sb = new StringBuilder();
            sb.append("Init finished with status ");
            sb.append(3);
            this.a.a(3);
        }
    }

    public class c implements ServiceConnection {

        public class a implements ft0 {
            public a() {
            }

            @Override // defpackage.ft0
            public void a() {
                try {
                    v9 v9Var = v9.this;
                    if (v9Var.a.n(v9Var.c)) {
                        v9.g = true;
                        v9 v9Var2 = v9.this;
                        v9Var2.d.unbindService(v9Var2.e);
                    } else {
                        v9 v9Var3 = v9.this;
                        v9Var3.d.unbindService(v9Var3.e);
                        v9.this.b.a(2);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                    v9 v9Var4 = v9.this;
                    v9Var4.d.unbindService(v9Var4.e);
                    v9.this.b.a(JfifUtil.MARKER_FIRST_BYTE);
                }
            }

            @Override // defpackage.ft0
            public void b() {
            }

            @Override // defpackage.ft0
            public String c() {
                return "OpenCV library";
            }

            @Override // defpackage.ft0
            public void cancel() {
                v9 v9Var = v9.this;
                v9Var.d.unbindService(v9Var.e);
                v9.this.b.a(3);
            }
        }

        public class b implements ft0 {
            public b() {
            }

            @Override // defpackage.ft0
            public void a() {
            }

            @Override // defpackage.ft0
            public void b() {
                try {
                    v9 v9Var = v9.this;
                    if (!v9Var.a.n(v9Var.c)) {
                        v9.this.b.a(2);
                    }
                    v9 v9Var2 = v9.this;
                    v9Var2.d.unbindService(v9Var2.e);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    v9 v9Var3 = v9.this;
                    v9Var3.d.unbindService(v9Var3.e);
                    v9.this.b.a(JfifUtil.MARKER_FIRST_BYTE);
                }
            }

            @Override // defpackage.ft0
            public String c() {
                return "OpenCV library";
            }

            @Override // defpackage.ft0
            public void cancel() {
                v9.g = false;
                v9 v9Var = v9.this;
                v9Var.d.unbindService(v9Var.e);
                v9.this.b.a(3);
            }
        }

        public c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            v9.this.a = di1.a.a(iBinder);
            di1 di1Var = v9.this.a;
            if (di1Var == null) {
                v9 v9Var = v9.this;
                v9.b(v9Var.d, v9Var.b);
                return;
            }
            int i = 0;
            v9.f = false;
            try {
                if (di1Var.h() < 2) {
                    v9 v9Var2 = v9.this;
                    v9Var2.d.unbindService(v9Var2.e);
                    v9.this.b.a(4);
                    return;
                }
                v9 v9Var3 = v9.this;
                String strE = v9Var3.a.e(v9Var3.c);
                if (strE != null && strE.length() != 0) {
                    v9.g = false;
                    v9 v9Var4 = v9.this;
                    String strW = v9Var4.a.w(v9Var4.c);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Library list: \"");
                    sb.append(strW);
                    sb.append("\"");
                    if (v9.this.e(strE, strW)) {
                        for (String str : Core.b().split(System.getProperty("line.separator"))) {
                        }
                    } else {
                        i = 255;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Init finished with status ");
                    sb2.append(i);
                    v9 v9Var5 = v9.this;
                    v9Var5.d.unbindService(v9Var5.e);
                    v9.this.b.a(i);
                    return;
                }
                if (v9.g) {
                    v9.this.b.b(1, new b());
                } else {
                    v9.this.b.b(0, new a());
                }
            } catch (RemoteException e) {
                e.printStackTrace();
                v9 v9Var6 = v9.this;
                v9Var6.d.unbindService(v9Var6.e);
                v9.this.b.a(JfifUtil.MARKER_FIRST_BYTE);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            v9.this.a = null;
        }
    }

    public v9(String str, Context context, x21 x21Var) {
        this.c = str;
        this.b = x21Var;
        this.d = context;
    }

    public static void b(Context context, x21 x21Var) {
        if (f) {
            x21Var.b(1, new b(x21Var, context));
        } else {
            x21Var.b(0, new a(x21Var, context));
        }
    }

    public static boolean c(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=org.opencv.engine"));
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean d(String str, Context context, x21 x21Var) {
        v9 v9Var = new v9(str, context, x21Var);
        Intent intent = new Intent("org.opencv.engine.BIND");
        intent.setPackage("org.opencv.engine");
        if (context.bindService(intent, v9Var.e, 1)) {
            return true;
        }
        context.unbindService(v9Var.e);
        b(context, x21Var);
        return false;
    }

    public final boolean e(String str, String str2) {
        if (str == null || str.length() == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Library path \"");
            sb.append(str);
            sb.append("\" is empty");
            return false;
        }
        if (str2 == null || str2.length() == 0) {
            return f(str + File.separator + "libopencv_java4.so");
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str2, ";");
        boolean zF = true;
        while (stringTokenizer.hasMoreTokens()) {
            zF &= f(str + File.separator + stringTokenizer.nextToken());
        }
        return zF;
    }

    public final boolean f(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Trying to load library ");
        sb.append(str);
        try {
            System.load(str);
            return true;
        } catch (UnsatisfiedLinkError e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot load library \"");
            sb2.append(str);
            sb2.append("\"");
            e.printStackTrace();
            return false;
        }
    }
}
