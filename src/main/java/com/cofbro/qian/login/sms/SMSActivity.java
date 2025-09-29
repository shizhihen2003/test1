package com.cofbro.qian.login.sms;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.qian.databinding.ActivitySmsBinding;
import com.cofbro.qian.login.sms.SMSActivity;
import com.cofbro.qian.main.MainActivity;
import com.cofbro.qian.view.VerifyCodeView;
import defpackage.af2;
import defpackage.bb0;
import defpackage.di2;
import defpackage.e60;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fw1;
import defpackage.fx;
import defpackage.hh;
import defpackage.ik2;
import defpackage.ji0;
import defpackage.ki0;
import defpackage.n72;
import defpackage.nt;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.rv1;
import defpackage.su0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.vk1;
import defpackage.vt;
import defpackage.w50;
import defpackage.z72;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class SMSActivity extends BaseActivity<SMSViewModel, ActivitySmsBinding> {
    public String a = "";
    public Timer b;

    public static final class a extends u01 implements Function1 {

        /* renamed from: com.cofbro.qian.login.sms.SMSActivity$a$a, reason: collision with other inner class name */
        public static final class C0060a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ SMSActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0060a(BaseResponse baseResponse, SMSActivity sMSActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = sMSActivity;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C0060a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C0060a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                su0 su0Var;
                ResponseBody responseBodyBody;
                String strString;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("EjqEW6uyBhNWKY1E/qsMFFE5jVHktAwTVjKGQeStDBRRLIFD4+YKXAM0nUPiqAw=\n", "cVvoN4vGaTM=\n"));
                }
                oy1.b(obj);
                Response response = (Response) this.b.getData();
                if (response == null || (responseBodyBody = response.body()) == null || (strString = responseBodyBody.string()) == null || (su0Var = bb0.i(strString)) == null) {
                    su0Var = new su0();
                }
                if (rt0.a(bb0.g(su0Var, n72.a("dwadx1W9\n", "BHL8syDOakI=\n"), null, 2, null), n72.a("ntO/Hg==\n", "6qHKe5b1QvA=\n"))) {
                    this.c.b0();
                }
                return pi2.a;
            }
        }

        public a() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(SMSActivity.this), q40.b(), null, new C0060a(baseResponse, SMSActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ Response b;
            public final /* synthetic */ SMSActivity c;

            /* renamed from: com.cofbro.qian.login.sms.SMSActivity$b$a$a, reason: collision with other inner class name */
            public static final class C0061a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ SMSActivity b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0061a(SMSActivity sMSActivity, fx fxVar) {
                    super(2, fxVar);
                    this.b = sMSActivity;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0061a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0061a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("2ISIvVFWlTOcl4GiBE+fNJuHgbceUJ8znIyKpx5JnzSbko2lGQKZfMmKkaUYTJ8=\n", "u+Xk0XEi+hM=\n"));
                    }
                    oy1.b(obj);
                    this.b.f0();
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Response response, SMSActivity sMSActivity, fx fxVar) {
                super(2, fxVar);
                this.b = response;
                this.c = sMSActivity;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                su0 su0Var;
                String strSubstring;
                String strSubstring2;
                List listG;
                String strString;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("ctgg/CcMlI02yynjchWeijHbKfZoCp6NNtAi5mgTnooxziXkb1iYwmPWOeRuFp4=\n", "EblMkAd4+60=\n"));
                }
                oy1.b(obj);
                ResponseBody responseBodyBody = this.b.body();
                if (responseBodyBody == null || (strString = responseBodyBody.string()) == null || (su0Var = bb0.i(strString)) == null) {
                    su0Var = new su0();
                }
                if (rt0.a(bb0.g(su0Var, n72.a("n+WhqS4f\n", "7JHA3VtsxuE=\n"), null, 2, null), n72.a("9PxdlA==\n", "gI4o8XfbwUo=\n"))) {
                    List<String> listValues = this.b.headers().values(n72.a("StVXy5oEYXBw1Q==\n", "GbAj5tlrDhs=\n"));
                    StringBuilder sb = new StringBuilder();
                    if (!listValues.isEmpty()) {
                        int size = listValues.size();
                        strSubstring = null;
                        strSubstring2 = null;
                        for (int i = 0; i < size; i++) {
                            List listC = new fw1(n72.a("ww==\n", "+Cv9OYMwous=\n")).c(listValues.get(i), 0);
                            if (listC.isEmpty()) {
                                listG = nt.g();
                            } else {
                                ListIterator listIterator = listC.listIterator(listC.size());
                                while (listIterator.hasPrevious()) {
                                    if (((String) listIterator.previous()).length() != 0) {
                                        listG = vt.P(listC, listIterator.nextIndex() + 1);
                                        break;
                                    }
                                }
                                listG = nt.g();
                            }
                            String str = ((String[]) listG.toArray(new String[0]))[0];
                            sb.append(str);
                            sb.append(n72.a("tw==\n", "jEcALZ8YdjQ=\n"));
                            if (z72.B(str, n72.a("ne9q\n", "yKYuN8KMSTA=\n"), false, 2, null)) {
                                strSubstring = str.substring(4);
                                rt0.e(strSubstring, n72.a("ts3y2Pu8OMSikL6Foec=\n", "xbiQq4/OUao=\n"));
                            }
                            if (z72.B(str, n72.a("8+oR\n", "lYN1H0WM4gU=\n"), false, 2, null)) {
                                strSubstring2 = str.substring(4);
                                rt0.e(strSubstring2, n72.a("V0+s1SZy4GBDEuCIfCk=\n", "JDrOplIAiQ4=\n"));
                            }
                        }
                    } else {
                        af2.g(n72.a("91mQYsrVP+06gRqGNVXotFyCWig=\n", "tDb/CaOwTAU=\n"));
                        strSubstring = null;
                        strSubstring2 = null;
                    }
                    SMSActivity sMSActivity = this.c;
                    String string = sb.toString();
                    rt0.e(string, n72.a("4iBZspZpxdi+YSTozQ==\n", "lk8KxuQAq78=\n"));
                    sMSActivity.a0(string);
                    hh hhVar = hh.a;
                    HashMap mapD = hhVar.d();
                    String strA = n72.a("S0pq\n", "PiMO4x5HUxk=\n");
                    if (strSubstring == null) {
                        strSubstring = "";
                    }
                    mapD.put(strA, strSubstring);
                    HashMap mapD2 = hhVar.d();
                    String strA2 = n72.a("DRT9Gzg2kw==\n", "bnuScFFT4MM=\n");
                    String string2 = sb.toString();
                    rt0.e(string2, n72.a("uS2Jn0I6jB7lbPTFGQ==\n", "zULa6zBT4nk=\n"));
                    mapD2.put(strA2, string2);
                    HashMap mapD3 = hhVar.d();
                    String strA3 = n72.a("Qw+O\n", "JWbq4VE0XjA=\n");
                    if (strSubstring2 == null) {
                        strSubstring2 = "";
                    }
                    mapD3.put(strA3, strSubstring2);
                    eg.b(LifecycleOwnerKt.getLifecycleScope(this.c), q40.c(), null, new C0061a(this.c, null), 2, null);
                }
                return pi2.a;
            }
        }

        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            Response response = (Response) baseResponse.getData();
            if (response == null) {
                return;
            }
            eg.b(LifecycleOwnerKt.getLifecycleScope(SMSActivity.this), q40.b(), null, new a(response, SMSActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {
        public c() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("Puo=\n", "V54PF6PbvjA=\n"));
            SMSActivity.this.Z(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class d implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public d(Function1 function1) {
            rt0.f(function1, n72.a("wIJ7M+gFKDc=\n", "pvcVUJxsR1k=\n"));
            this.a = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof ki0)) {
                return rt0.a(getFunctionDelegate(), ((ki0) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // defpackage.ki0
        public final ji0 getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public static final class e extends TimerTask {
        public final /* synthetic */ rv1 b;

        public e(rv1 rv1Var) {
            this.b = rv1Var;
        }

        public static final void b(rv1 rv1Var, SMSActivity sMSActivity) {
            rt0.f(rv1Var, n72.a("cT8nVw0CPAE=\n", "VUxCNGJsWHI=\n"));
            rt0.f(sMSActivity, n72.a("dj8cu+Lf\n", "Ald1yMbv9Do=\n"));
            int i = rv1Var.a - 1;
            rv1Var.a = i;
            sMSActivity.d0(i);
            if (rv1Var.a <= 0) {
                sMSActivity.P();
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            final SMSActivity sMSActivity = SMSActivity.this;
            final rv1 rv1Var = this.b;
            sMSActivity.runOnUiThread(new Runnable() { // from class: lz1
                @Override // java.lang.Runnable
                public final void run() {
                    SMSActivity.e.b(rv1Var, sMSActivity);
                }
            });
        }
    }

    private final void Q() {
        c0();
    }

    private final void R() {
        String stringExtra = getIntent().getStringExtra(n72.a("INphTaCXs74y13w=\n", "ULIOI8XZxtM=\n"));
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.a = stringExtra;
    }

    private final void S() {
        TextView textView;
        ActivitySmsBinding binding = getBinding();
        if (binding == null || (textView = binding.tvCodeResend) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: kz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SMSActivity.T(this.a, view);
            }
        });
    }

    public static final void T(SMSActivity sMSActivity, View view) {
        rt0.f(sMSActivity, n72.a("T2taexBr\n", "OwMzCDRbL0o=\n"));
        sMSActivity.c0();
    }

    private final void U() {
        getViewModel().getSmsSendLiveData().observe(this, new d(new a()));
        getViewModel().getLoginLiveData().observe(this, new d(new b()));
    }

    private final void Y() {
        W();
        V();
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(String str) throws IOException {
        w50.a.e(this, n72.a("bg/UoA3B7JRhBQ==\n", "DWC7y2Skqv0=\n"), str);
    }

    public final void P() {
        Timer timer = this.b;
        if (timer != null) {
            timer.cancel();
            this.b = null;
        }
    }

    public final void V() {
        ActivitySmsBinding binding = getBinding();
        TextView textView = binding != null ? binding.tvPhoneNumber : null;
        if (textView == null) {
            return;
        }
        textView.setText(this.a);
    }

    public final void W() {
        ImageView imageView;
        int iA = ik2.a(this) + e60.a(this, 5);
        ActivitySmsBinding binding = getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (imageView = binding.ivBack) == null) ? null : imageView.getLayoutParams();
        rt0.d(layoutParams, n72.a("asFLrrhlpBZq21Pi+mPlG2XHU+LsaeUWa9oKrO1qqVhwzVenuGerHHbbTqa2cKwdc5pxq/1xggpr\nwVfs1We3H23aa6PhabAMVNVVo/V1\n", "BLQnwpgGxXg=\n"));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = iA;
        ActivitySmsBinding binding2 = getBinding();
        ImageView imageView2 = binding2 != null ? binding2.ivBack : null;
        if (imageView2 == null) {
            return;
        }
        imageView2.setLayoutParams(marginLayoutParams);
    }

    public final void X() {
        VerifyCodeView verifyCodeView;
        ActivitySmsBinding binding = getBinding();
        if (binding == null || (verifyCodeView = binding.verifyCodeView) == null) {
            return;
        }
        verifyCodeView.setCodeCallback(new c());
    }

    public final void Z(String str) {
        vk1 vk1Var = vk1.a;
        String strB = vk1.b(vk1Var, null, this.a, str, 1, null);
        if (strB == null) {
            strB = "";
        }
        getViewModel().login(di2.a.q(), vk1Var.c(strB, true));
    }

    public final void b0() {
        af2.g(n72.a("ZriKDEESQvYO94l1BxMksAeC425xfBnX\n", "jxIG5O6TpVY=\n"));
        e0();
    }

    public final void c0() {
        if (this.a.length() > 0) {
            getViewModel().sendSMS(di2.a.t(), vk1.a.d(this.a));
        }
    }

    public final void d0(int i) {
        TextView textView;
        if (i <= 0) {
            ActivitySmsBinding binding = getBinding();
            TextView textView2 = binding != null ? binding.tvCodeResend : null;
            if (textView2 != null) {
                textView2.setText(n72.a("ahUf1liinfESexKx\n", "g5KSMM4SeH4=\n"));
            }
            ActivitySmsBinding binding2 = getBinding();
            textView = binding2 != null ? binding2.tvCodeResend : null;
            if (textView == null) {
                return;
            }
            textView.setClickable(true);
            return;
        }
        ActivitySmsBinding binding3 = getBinding();
        TextView textView3 = binding3 != null ? binding3.tvCodeResend : null;
        if (textView3 != null) {
            textView3.setText(i + n72.a("cJNkwOjfr9cQuROq6bglsn+bd8LY0A==\n", "lzT2JXhRjz4=\n"));
        }
        ActivitySmsBinding binding4 = getBinding();
        textView = binding4 != null ? binding4.tvCodeResend : null;
        if (textView == null) {
            return;
        }
        textView.setClickable(false);
    }

    public final void e0() {
        rv1 rv1Var = new rv1();
        rv1Var.a = 60;
        Timer timer = new Timer();
        this.b = timer;
        timer.schedule(new e(rv1Var), 0L, 1000L);
    }

    public final void f0() {
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        Activity activity = (Activity) hh.a.a().get(n72.a("8fOoVuMdLlnU6qZL9A==\n", "vZzPP41cTS0=\n"));
        if (activity != null) {
            activity.finish();
        }
        finish();
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        R();
        U();
        Y();
        S();
        Q();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        P();
        super.onDestroy();
    }
}
