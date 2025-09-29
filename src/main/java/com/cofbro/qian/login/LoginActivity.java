package com.cofbro.qian.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.databinding.ActivityLoginBinding;
import com.cofbro.qian.login.LoginActivity;
import com.cofbro.qian.login.sms.SMSActivity;
import com.cofbro.qian.main.MainActivity;
import com.cofbro.qian.view.InputView;
import defpackage.af2;
import defpackage.bb0;
import defpackage.di2;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fw1;
import defpackage.fx;
import defpackage.hh;
import defpackage.ji0;
import defpackage.ki0;
import defpackage.n72;
import defpackage.nt;
import defpackage.of;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.su0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.vt;
import defpackage.w50;
import defpackage.z72;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class LoginActivity extends BaseActivity<LoginViewModel, ActivityLoginBinding> {
    public String a;
    public String b;

    public static final class a extends u01 implements Function1 {

        /* renamed from: com.cofbro.qian.login.LoginActivity$a$a, reason: collision with other inner class name */
        public static final class C0058a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ Response b;
            public final /* synthetic */ LoginActivity c;

            /* renamed from: com.cofbro.qian.login.LoginActivity$a$a$a, reason: collision with other inner class name */
            public static final class C0059a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ LoginActivity b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0059a(LoginActivity loginActivity, fx fxVar) {
                    super(2, fxVar);
                    this.b = loginActivity;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0059a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0059a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("+Q9EF5t6fWu9HE0IzmN3bLoMTR3UfHdrvQdGDdRld2y6GUEP0y5xJOgBXQ/SYHc=\n", "mm4oe7sOEks=\n"));
                    }
                    oy1.b(obj);
                    af2.g(n72.a("UHw7+Bw3pRonAAqCTh7C\n", "t+WAHaGiQ5I=\n"));
                    this.b.startActivity(new Intent(this.b, (Class<?>) MainActivity.class));
                    this.b.finish();
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0058a(Response response, LoginActivity loginActivity, fx fxVar) {
                super(2, fxVar);
                this.b = response;
                this.c = loginActivity;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C0058a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C0058a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                String strSubstring;
                String strSubstring2;
                List listG;
                String strString;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("IzBEV8Y0cIBnI01Iky16h2AzTV2JMnqAZzhGTYkreodgJkFPjmB8zzI+XU+PLno=\n", "QFEoO+ZAH6A=\n"));
                }
                oy1.b(obj);
                ResponseBody responseBodyBody = this.b.body();
                su0 su0VarI = (responseBodyBody == null || (strString = responseBodyBody.string()) == null) ? null : bb0.i(strString);
                Headers headers = this.b.headers();
                if (su0VarI == null || !rt0.a(su0VarI.y(n72.a("WQqzjdZS\n", "Kn7S+aMh5xo=\n")), of.a(true))) {
                    af2.g(n72.a("s1kU5SkG82DNCB2GQRGUAc90Wq8JkA==\n", "W+2yAKaxFeg=\n"));
                } else {
                    List<String> listValues = headers.values(n72.a("1pxg/tT2j7rsnA==\n", "hfkU05eZ4NE=\n"));
                    StringBuilder sb = new StringBuilder();
                    if (!listValues.isEmpty()) {
                        int size = listValues.size();
                        strSubstring = null;
                        strSubstring2 = null;
                        for (int i = 0; i < size; i++) {
                            List listC = new fw1(n72.a("Ew==\n", "KMLtJ27O/s8=\n")).c(listValues.get(i), 0);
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
                            sb.append(n72.a("sw==\n", "iCTm/y0pKog=\n"));
                            if (z72.B(str, n72.a("WdW7\n", "DJz/nQJNv9M=\n"), false, 2, null)) {
                                strSubstring = str.substring(4);
                                rt0.e(strSubstring, n72.a("2GKbb9DNOgDMP9cyipY=\n", "qxf5HKS/U24=\n"));
                            }
                            if (z72.B(str, n72.a("aGe0\n", "Dg7Qc0Vnf18=\n"), false, 2, null)) {
                                strSubstring2 = str.substring(4);
                                rt0.e(strSubstring2, n72.a("+Ec64I8rxa/sGna91XA=\n", "izJYk/tZrME=\n"));
                            }
                        }
                    } else {
                        af2.g(n72.a("3Md4rIxPwRsRH/JIc88WQnccsuY=\n", "n6gXx+UqsvM=\n"));
                        strSubstring = null;
                        strSubstring2 = null;
                    }
                    LoginActivity loginActivity = this.c;
                    String string = sb.toString();
                    rt0.e(string, n72.a("FYz4RRoP2ANJzYUfQQ==\n", "YeOrMWhmtmQ=\n"));
                    loginActivity.W(string);
                    hh hhVar = hh.a;
                    HashMap mapD = hhVar.d();
                    String strA = n72.a("tWvn\n", "wAKDyvikeLY=\n");
                    if (strSubstring == null) {
                        strSubstring = "";
                    }
                    mapD.put(strA, strSubstring);
                    HashMap mapD2 = hhVar.d();
                    String strA2 = n72.a("ot7mFuSTfg==\n", "wbGJfY32Df0=\n");
                    String string2 = sb.toString();
                    rt0.e(string2, n72.a("LbDMZOL9v21x8bE+uQ==\n", "Wd+fEJCU0Qo=\n"));
                    mapD2.put(strA2, string2);
                    HashMap mapD3 = hhVar.d();
                    String strA3 = n72.a("+Vr0\n", "nzOQzy0OuNM=\n");
                    if (strSubstring2 == null) {
                        strSubstring2 = "";
                    }
                    mapD3.put(strA3, strSubstring2);
                    eg.b(LifecycleOwnerKt.getLifecycleScope(this.c), q40.c(), null, new C0059a(this.c, null), 2, null);
                }
                return pi2.a;
            }
        }

        public a() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            Response response = (Response) baseResponse.getData();
            if (response == null) {
                return;
            }
            eg.b(LifecycleOwnerKt.getLifecycleScope(LoginActivity.this), q40.b(), null, new C0058a(response, LoginActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class b extends fa2 implements Function2 {
        public int a;

        public b(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return LoginActivity.this.new b(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((b) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("3wskzoXoAkGbGC3R0PEIRpwILcTK7ghBmwMm1Mr3CEacHSHWzbwODs4FPdbM8gg=\n", "vGpIoqWcbWE=\n"));
            }
            oy1.b(obj);
            LoginActivity.this.X();
            return pi2.a;
        }
    }

    public static final class c implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public c(Function1 function1) {
            rt0.f(function1, n72.a("hmcnxBAFh0E=\n", "4BJJp2Rs6C8=\n"));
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

    public static final void O(View view) {
        view.clearFocus();
    }

    private final void P() {
        N();
        R();
        U();
    }

    private final void Q() {
        getViewModel().getLoginLiveData().observe(this, new c(new a()));
    }

    private final void R() {
        TextView textView;
        ActivityLoginBinding binding = getBinding();
        if (binding == null || (textView = binding.tvLogin) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: g41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginActivity.S(this.a, view);
            }
        });
    }

    public static final void S(LoginActivity loginActivity, View view) {
        String str;
        InputView inputView;
        InputView inputView2;
        rt0.f(loginActivity, n72.a("JQ+A3KAU\n", "UWfpr4QkaM0=\n"));
        ActivityLoginBinding binding = loginActivity.getBinding();
        String textString = null;
        loginActivity.a = (binding == null || (inputView2 = binding.ipUsername) == null) ? null : inputView2.getTextString();
        ActivityLoginBinding binding2 = loginActivity.getBinding();
        if (binding2 != null && (inputView = binding2.ipPassword) != null) {
            textString = inputView.getTextString();
        }
        loginActivity.b = textString;
        String str2 = loginActivity.a;
        if (str2 == null || str2.length() == 0 || (str = loginActivity.b) == null || str.length() == 0) {
            return;
        }
        LoginViewModel viewModel = loginActivity.getViewModel();
        di2 di2Var = di2.a;
        String str3 = loginActivity.a;
        rt0.c(str3);
        String str4 = loginActivity.b;
        rt0.c(str4);
        viewModel.login(di2Var.p(str3, str4));
    }

    public static final void V(LoginActivity loginActivity, View view) {
        rt0.f(loginActivity, n72.a("pyZ5GOqD\n", "004Qa86zXcs=\n"));
        eg.b(LifecycleOwnerKt.getLifecycleScope(loginActivity), q40.b(), null, loginActivity.new b(null), 2, null);
    }

    public final void N() {
        ActivityLoginBinding binding = getBinding();
        ConstraintLayout root = binding != null ? binding.getRoot() : null;
        rt0.c(root);
        root.setOnClickListener(new View.OnClickListener() { // from class: f41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginActivity.O(view);
            }
        });
    }

    public final void T(String str) throws IOException {
        w50.a.e(this, n72.a("mgR+Ynw7ommVDg==\n", "+WsRCRVe5AA=\n"), str);
    }

    public final void U() {
        TextView textView;
        ActivityLoginBinding binding = getBinding();
        if (binding == null || (textView = binding.tvPhoneLogin) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: e41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginActivity.V(this.a, view);
            }
        });
    }

    public final void W(String str) throws IOException {
        String str2;
        String str3 = this.a;
        if (str3 != null && str3.length() != 0 && (str2 = this.b) != null && str2.length() != 0) {
            String strA = n72.a("quwjbmLSYck=\n", "359GHAyzDKw=\n");
            String str4 = this.a;
            rt0.c(str4);
            UtilsKt.saveUsedSp(this, strA, str4);
            String strA2 = n72.a("e4FnuIINEjQ=\n", "C+AUy/ViYFA=\n");
            String str5 = this.b;
            rt0.c(str5);
            UtilsKt.saveUsedSp(this, strA2, str5);
        }
        T(str);
    }

    public final void X() {
        String textString;
        InputView inputView;
        ActivityLoginBinding binding = getBinding();
        if (binding == null || (inputView = binding.ipUsername) == null || (textString = inputView.getTextString()) == null) {
            textString = "";
        }
        if (textString.length() != 11) {
            af2.g(n72.a("/GbBZyBJJYqxL9sseXtu6I5NkAYVPFy18UbB\n", "FMl2j57awA8=\n"));
            return;
        }
        Intent intent = new Intent(this, (Class<?>) SMSActivity.class);
        intent.putExtra(n72.a("EH6N0mNeNCoCc5A=\n", "YBbivAYQQUc=\n"), textString);
        hh.a.a().put(n72.a("X5s/Kj7LD156gjE3KQ==\n", "E/RYQ1CKbCo=\n"), this);
        startActivity(intent);
    }

    public final void Y() {
        String bySp = UtilsKt.getBySp(this, n72.a("m+DsV6oaA9Q=\n", "7pOJJcR7brE=\n"));
        String bySp2 = UtilsKt.getBySp(this, n72.a("MUEFxdulGpk=\n", "QSB2tqzKaP0=\n"));
        if (bySp == null || bySp.length() == 0 || bySp2 == null || bySp2.length() == 0) {
            return;
        }
        getViewModel().login(di2.a.p(bySp, bySp2));
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        Y();
        Q();
        P();
        N();
        R();
    }
}
