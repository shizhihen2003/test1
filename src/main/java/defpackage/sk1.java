package defpackage;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class sk1 {
    public static final String c = n72.a("Jfl09YqngHo08mLqjL2XPSv5PsamjaEHF8hWzquLuxgL1FHTrIGq\n", "RJcQh+XO5FQ=\n");
    public static final sk1 a = new sk1();
    public static final String[] b = {n72.a("2yDgMBVFUZHKK/YvE19G1tUgqhA/bXHg/xbQByhidPPlHdANKG1y+g==\n", "uk6EQnosNb8=\n"), n72.a("igrVh1z6i0mbAcOYWuCcDoQKn6Jh2rsitCHpoXbBoSanO+KhfMGuIK4=\n", "62Sx9TOT72c=\n")};

    public static final class a extends u01 implements Function0 {
        public final /* synthetic */ Activity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity) {
            super(0);
            this.a = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m238invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m238invoke() {
            this.a.startActivity(new Intent(n72.a("WtjGYdef3ntI09Zn0ZjdJhX74135sf8KevruTP6/9hBo6eNQ+7PpBmTm50H1v+kGcvns\n", "O7aiE7j2ulU=\n")));
        }
    }

    public static final class b extends u01 implements Function0 {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m239invoke() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m239invoke();
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(qe2 qe2Var) {
            super(1);
            this.a = qe2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("oWo=\n", "yB5yQk2TfDE=\n"));
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(qe2 qe2Var, Activity activity, Function0 function0) {
            super(1);
            this.a = qe2Var;
            this.b = activity;
            this.c = function0;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("wBg=\n", "qWzoBI7uiLc=\n"));
            this.a.dismiss();
            l2.q(this.b, sk1.b, 1);
            this.c.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final void g(AppCompatActivity appCompatActivity, Map map) {
        rt0.f(appCompatActivity, n72.a("M36y2N97abxu\n", "Fx/RrLYNAMg=\n"));
        String str = c;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.getOrDefault(str, bool)).booleanValue() || !((Boolean) map.getOrDefault(n72.a("y3ruQeJnzrnacfhe5H3Z/sV6pHLOTe/E+UvJfMxc+dL1WMVwzFrj2OQ=\n", "qhSKM40Oqpc=\n"), bool)).booleanValue()) {
            return;
        }
        ye2.a.a(appCompatActivity.getApplicationContext(), n72.a("KIJFzK4MJ5VpykCbySRv+n2gFZiA\n", "wC3yJS6FwR4=\n"));
    }

    public static /* synthetic */ void j(sk1 sk1Var, Activity activity, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = b.a;
        }
        sk1Var.i(activity, function0);
    }

    public final void c(AppCompatActivity appCompatActivity) {
        rt0.f(appCompatActivity, n72.a("yd1xrOdmdPc=\n", "qL4FxZEPAI4=\n"));
        Context applicationContext = appCompatActivity.getApplicationContext();
        rt0.e(applicationContext, n72.a("Hn/MmIZPz4Eae8ywmVHghxdu3aGCF43GVzM=\n", "eRq42fY/o+g=\n"));
        if (h(applicationContext, c)) {
            ye2.a.a(appCompatActivity.getApplicationContext(), n72.a("J/E05EgIuGZmuTGzLyDwCXLTZLBm\n", "z16DDciBXu0=\n"));
            f(appCompatActivity);
        }
    }

    public final void d(Activity activity) {
        rt0.f(activity, n72.a("VBHRpgEZ3Yc=\n", "NXKlz3dwqf4=\n"));
        if (Build.VERSION.SDK_INT >= 30) {
            if (!Environment.isExternalStorageManager()) {
                i(activity, new a(activity));
                return;
            } else {
                n72.a("LW4qE15zIP4SZQ0KXmw=\n", "fQtYfjcAU5c=\n");
                n72.a("oxLi9k6cSA3TTWI/hBGUpw3ACmGcZsmkb5kxNsdppct//28dsQ==\n", "4nyGhCH1LC0=\n");
                return;
            }
        }
        if (yw.a(activity, n72.a("KKjoyq9hHUU5o/7VqXsKAiaoou+SQS0uFoPU7IVaNyoFmd/sj1o4LAw=\n", "ScaMuMAIeWs=\n")) != 0) {
            j(this, activity, null, 2, null);
        } else {
            n72.a("SWZ8nmiBVhJ2bVuHaJ4=\n", "GQMO8wHyJXs=\n");
            n72.a("tfZiEg42R4XCtjaE2vrHHX53uuxQbsceUXy+647jr0BJC+Pp7LqUFxIEj4b83Mo8ZA==\n", "9JgGYGFfI6U=\n");
        }
    }

    public final void e(Context context) {
        rt0.f(context, n72.a("b1yHEbc+Lg==\n", "DDPpZdJGWs8=\n"));
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService(n72.a("Jne1yP1+qbc8ca7P\n", "SBjBoZsXytY=\n"));
            rt0.d(systemService, n72.a("SfsX2KoW925J4Q+U6BC2Y0b9D5T+GrZuSOBW2v8Z+iBT9wvRqhT4ZFXhEtCkFOZwCcAUwOMT/2NG\n+hLb5Dj3bkbpHsY=\n", "J457tIp1lgA=\n"));
            if (((NotificationManager) systemService).areNotificationsEnabled()) {
                return;
            }
            Intent intent = new Intent(n72.a("CX9aQw++eBwbdEpFCbl7QUZQbmE/mVNmIVd3ciGDVX0mTm10NINVfC9C\n", "aBE+MWDXHDI=\n"));
            intent.putExtra(n72.a("Zbo6eYkdCt10pjF9jxALgSqxJn+UFUCyVIQBW6c3JbJDkQ==\n", "BNReC+Z0bvM=\n"), context.getPackageName());
            context.startActivity(intent);
        }
    }

    public final void f(final AppCompatActivity appCompatActivity) {
        u2 u2VarRegisterForActivityResult = appCompatActivity.registerForActivityResult(new s2(), new q2() { // from class: rk1
            @Override // defpackage.q2
            public final void a(Object obj) {
                sk1.g(appCompatActivity, (Map) obj);
            }
        });
        rt0.e(u2VarRegisterForActivityResult, n72.a("Kw8cPyidGNEfBQkXOJ0U1TAeAgQ+mgjPLUJVeHXA\n", "WWp7VlvpfaM=\n"));
        u2VarRegisterForActivityResult.a(new String[]{c, n72.a("T99nyoZ+61te1HHVgGT8HEHfLfmqVMomfe5A96hF3DBx/Uz7qEPGOmA=\n", "LrEDuOkXj3U=\n")});
    }

    public final boolean h(Context context, String str) {
        return yw.a(context, str) == -1;
    }

    public final void i(Activity activity, Function0 function0) {
        qe2 qe2Var = new qe2(activity);
        qe2Var.show();
        qe2Var.i(n72.a("0A+GsukKsGyldYbF\n", "NZwAV3ysVuM=\n"));
        qe2Var.f(n72.a("iixGsX+VjtTNZWfTJ67drMw8GMNt8/bHixphu3+ZjtTEZnnNJYLLotEWF/lg8NP8hj5Os1e9jtfk\nZmTyLKnq\n", "YoPxVMMVa0Q=\n"));
        qe2Var.g(new c(qe2Var));
        qe2Var.h(new d(qe2Var, activity, function0));
    }
}
