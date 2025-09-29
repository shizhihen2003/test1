package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import com.cofbro.hymvvmutils.base.UtilsKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class qa {
    public static final a l = new a(null);
    public final Context a;
    public File b;
    public String c;
    public String d;
    public boolean e;
    public Thread f;
    public ProgressBar g;
    public float h;
    public TextView i;
    public b j;
    public final Runnable k;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends Handler {
        public final WeakReference a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(qa qaVar) {
            super(Looper.getMainLooper());
            rt0.f(qaVar, n72.a("BXftEQzidw==\n", "cAeJcHiHBfY=\n"));
            this.a = new WeakReference(qaVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            rt0.f(message, n72.a("1PML\n", "uYBsOMDsTn8=\n"));
            qa qaVar = (qa) this.a.get();
            if (qaVar == null) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                qaVar.s();
                return;
            }
            if (i == 2) {
                af2.g(n72.a("Y++IPJmqRMcLsaxB\n", "h1cD1CQXoWk=\n"));
                qaVar.p();
            } else {
                if (i != 3) {
                    return;
                }
                qaVar.r();
            }
        }
    }

    public static final class c extends u01 implements Function0 {
        public static final c a = new c();

        public c() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m231invoke() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m231invoke();
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function0 {
        public static final d a = new d();

        public d() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m232invoke() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m232invoke();
            return pi2.a;
        }
    }

    public static final class e extends u01 implements Function1 {
        public final /* synthetic */ o50 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(o50 o50Var) {
            super(1);
            this.b = o50Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("7EI=\n", "hTaikdMm1BU=\n"));
            qa.this.e = true;
            this.b.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class f extends u01 implements Function0 {
        public final /* synthetic */ la b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(la laVar) {
            super(0);
            this.b = laVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m233invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m233invoke() {
            qa.this.q();
            this.b.dismiss();
        }
    }

    public static final class g extends u01 implements Function0 {
        public final /* synthetic */ la a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(la laVar) {
            super(0);
            this.a = laVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m234invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m234invoke() {
            this.a.dismiss();
        }
    }

    public qa(Context context) {
        rt0.f(context, n72.a("EIpZDGTpdB0=\n", "fck2YhCMDGk=\n"));
        this.a = context;
        this.b = new File(context.getFilesDir(), n72.a("KOrh0a4J108o6fTRv0LaWiI=\n", "SZqR/Nxsuyo=\n"));
        this.c = n72.a("MAoOMldlJeE8EQgjQTJloHYWGy5CLH2rPQpUIUpw\n", "WH56QiRfCs4=\n");
        this.d = n72.a("WQCv1tv1i4JVG6nHzaLLwx8cusrOvNPIVAD1xcbgy9hFBK7ShaLB2VAQutLJ4c7eXho=\n", "MXTbpqjPpK0=\n");
        this.k = new Runnable() { // from class: na
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                qa.n(this.a);
            }
        };
    }

    public static /* synthetic */ void j(qa qaVar, boolean z, Function0 function0, Function0 function02, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            function0 = c.a;
        }
        if ((i & 4) != 0) {
            function02 = d.a;
        }
        qaVar.i(z, function0, function02);
    }

    public static final void k(qa qaVar, boolean z, final Function0 function0) throws Throwable {
        String strGroup;
        String strGroup2;
        rt0.f(qaVar, n72.a("54K6U8hT\n", "k+rTIOxjqXM=\n"));
        rt0.f(function0, n72.a("hQ2PBh3KJkvOFY85GsQ1S8gDjToS\n", "oWLhVXWlUQ8=\n"));
        n72.a("iw==\n", "uvxUn+gGdOE=\n");
        try {
            String str = qaVar.a.getPackageManager().getPackageInfo(qaVar.a.getPackageName(), 0).versionName;
            rt0.e(str, n72.a("G/uqm1wNqyEM870=\n", "bZ7Y6DVixW8=\n"));
            UtilsKt.saveUsedSp(qaVar.a, n72.a("qJRmY3+J3rG3kmps\n", "xPsFAhPfu8M=\n"), str);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        String strA = n72.a("8A==\n", "wVc42CA9jsc=\n");
        String strM = qaVar.m(qaVar.d);
        String str2 = "";
        if (strM != null && strM.length() != 0 && Build.VERSION.SDK_INT >= 26) {
            Matcher matcher = Pattern.compile(n72.a("MUQOaxzkX4x6Rx49Vs1Y4DEDRCMBr3CUMXZRIEWz\n", "Eyt7H2yRK8o=\n")).matcher(strM);
            if (!matcher.find() || (strGroup = matcher.group(n72.a("KQ==\n", "RBjsQz3+7iY=\n"))) == null) {
                strGroup = "";
            }
            Matcher matcher2 = Pattern.compile(n72.a("gvzZtXjz0BDu69GiKaDjDYqolPg394El/qjh7TSznQ==\n", "oIq8xwuav34=\n")).matcher(strM);
            if (matcher2.find() && ((strGroup2 = matcher2.group(n72.a("mg==\n", "99OPETACTug=\n"))) == null || (strA = z72.x(strGroup2, n72.a("Q3HAZfs=\n", "NUDuVdXndX0=\n"), "", false, 4, null)) == null)) {
                strA = "";
            }
            str2 = strGroup;
        }
        if ((!rt0.a(UtilsKt.getBySp(qaVar.a, n72.a("NV5EFe7xc5Yw\n", "QC4gdJqUJ/8=\n")), n72.a("2A==\n", "6UUzapwx29s=\n")) || z) && qaVar.h(strA)) {
            qaVar.c += str2;
            b bVar = qaVar.j;
            if (bVar != null) {
                bVar.sendEmptyMessage(3);
            }
            Context context = qaVar.a;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: pa
                    @Override // java.lang.Runnable
                    public final void run() {
                        qa.l(function0);
                    }
                });
            }
        }
    }

    public static final void l(Function0 function0) {
        rt0.f(function0, n72.a("UO+NPS4=\n", "dJvgTR6Ynn0=\n"));
        function0.invoke();
    }

    public static final void n(qa qaVar) throws IOException {
        rt0.f(qaVar, n72.a("9qrbMfmJ\n", "gsKyQt25R2I=\n"));
        try {
            URL url = new URL(qaVar.c);
            HttpURLConnection.setFollowRedirects(true);
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            rt0.d(uRLConnectionOpenConnection, n72.a("b4ElZWhsA/9vmz0pKmpC8mCHPSk8YEL/bppkZz1jDrF1jTlsaGUD52DaJ2w8ISrldYQcWwRMDf9v\nkSp9IWAM\n", "AfRJCUgPYpE=\n"));
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.connect();
            int contentLength = httpURLConnection.getContentLength();
            InputStream inputStream = httpURLConnection.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(qaVar.b);
            byte[] bArr = new byte[1024];
            int i = 0;
            while (true) {
                if (qaVar.e) {
                    break;
                }
                int i2 = inputStream.read(bArr);
                i += i2;
                qaVar.h = ((i * 1.0f) / contentLength) * 100.0f;
                b bVar = qaVar.j;
                if (bVar != null) {
                    bVar.sendEmptyMessage(1);
                }
                if (i2 <= 0) {
                    b bVar2 = qaVar.j;
                    if (bVar2 != null) {
                        bVar2.sendEmptyMessage(2);
                    }
                } else {
                    fileOutputStream.write(bArr, 0, i2);
                }
            }
            fileOutputStream.close();
            inputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final boolean h(String str) {
        UtilsKt.saveUsedSp(this.a, n72.a("wULQ/1PYPgjBVNT/SQ==\n", "sye9kCe9aG0=\n"), str);
        long jB = ik2.b(str);
        long jB2 = ik2.b(UtilsKt.getBySp(this.a, n72.a("yE2WabuvYYvXS5pm\n", "pCL1CNf5BPk=\n")));
        if (jB2 == 0 || jB2 < jB) {
            return true;
        }
        if (jB2 == jB) {
            this.b.delete();
        }
        return false;
    }

    public final void i(final boolean z, Function0 function0, final Function0 function02) {
        rt0.f(function0, n72.a("y5MZqANeLCDHlg==\n", "pP1J2mYdREU=\n"));
        rt0.f(function02, n72.a("q8Ix1929BjGzwg7Q064GN6XADdg=\n", "xKxiv7LKQl4=\n"));
        function0.invoke();
        this.j = new b(this);
        new Thread(new Runnable() { // from class: oa
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                qa.k(this.a, z, function02);
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object, java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m(java.lang.String r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa.m(java.lang.String):java.lang.String");
    }

    public final void o() {
        Thread thread = new Thread(this.k);
        this.f = thread;
        thread.start();
    }

    public final void p() {
        try {
            if (this.b.exists()) {
                Intent intent = new Intent(n72.a("IQMdptbjmp4pAw2x1/7Q0SMZELvXpKj5BTo=\n", "QG151LmK/rA=\n"));
                intent.setFlags(268435456);
                intent.addFlags(1);
                intent.setDataAndType(FileProvider.f(this.a, this.a.getApplicationContext().getPackageName() + n72.a("s4YLjbmTyUDriQaErg==\n", "neBi4dzjuy8=\n"), this.b), n72.a("Tn/kGnixyvZGYPpZZ7zPrE5h8AR+u8+sX273HXC1zq9OffceeKTO\n", "Lw+UdhHSq4I=\n"));
                this.a.startActivity(intent);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void q() {
        o50 o50Var = new o50(this.a);
        o50Var.f(new e(o50Var));
        o50Var.setCancelable(false);
        o50Var.show();
        this.g = o50Var.b();
        this.i = o50Var.c();
        o();
    }

    public final void r() {
        la laVar = new la(this.a);
        laVar.show();
        laVar.i(new f(laVar));
        laVar.h(new g(laVar));
    }

    public final void s() {
        m72 m72Var = m72.a;
        String str = String.format(n72.a("xU96xg==\n", "4GFIoEpgJg8=\n"), Arrays.copyOf(new Object[]{Float.valueOf(this.h)}, 1));
        rt0.e(str, n72.a("Ft+brK8FvZ9ensA=\n", "cLDpwc5xlbE=\n"));
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(str + '%');
        }
        ProgressBar progressBar = this.g;
        if (progressBar == null) {
            return;
        }
        progressBar.setProgress((int) this.h);
    }
}
