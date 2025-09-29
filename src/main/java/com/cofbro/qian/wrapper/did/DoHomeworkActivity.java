package com.cofbro.qian.wrapper.did;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.qian.databinding.ActivityDoHomeworkBinding;
import com.cofbro.qian.wrapper.did.DoHomeworkActivity;
import defpackage.a71;
import defpackage.a82;
import defpackage.af2;
import defpackage.bb0;
import defpackage.cg;
import defpackage.e60;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.gn0;
import defpackage.hh;
import defpackage.ii0;
import defpackage.ik2;
import defpackage.ji0;
import defpackage.ki0;
import defpackage.mm0;
import defpackage.n72;
import defpackage.nr;
import defpackage.of;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rg2;
import defpackage.rt0;
import defpackage.su0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.vt;
import defpackage.w50;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class DoHomeworkActivity extends BaseActivity<DoHomeworkViewModel, ActivityDoHomeworkBinding> {
    public File g;
    public boolean q;
    public ii0 r;
    public String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public final int f = 100;
    public String i = "";
    public String j = "";
    public String m = "";
    public String n = "";
    public String p = "";

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ Uri c;

        /* renamed from: com.cofbro.qian.wrapper.did.DoHomeworkActivity$a$a, reason: collision with other inner class name */
        public static final class C0075a extends u01 implements Function2 {
            public final /* synthetic */ DoHomeworkActivity a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0075a(DoHomeworkActivity doHomeworkActivity) {
                super(2);
                this.a = doHomeworkActivity;
            }

            public final void a(boolean z, String str) {
                rt0.f(str, n72.a("LKYgb4A4sXg=\n", "Ss9MCvBZxRA=\n"));
                if (z) {
                    this.a.g = new File(str);
                    DoHomeworkViewModel doHomeworkViewModelR = DoHomeworkActivity.R(this.a);
                    String str2 = this.a.c;
                    File file = this.a.g;
                    rt0.c(file);
                    doHomeworkViewModelR.attachFile(str2, file);
                    this.a.q = true;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Boolean) obj).booleanValue(), (String) obj2);
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Uri uri, fx fxVar) {
            super(2, fxVar);
            this.c = uri;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return DoHomeworkActivity.this.new a(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("TuuEshmFA6AK+I2tTJwJpw3ojbhWgwmgCuOGqFaaCacN/YGqUdEP71/lnapQnwk=\n", "LYro3jnxbIA=\n"));
            }
            oy1.b(obj);
            w50 w50Var = w50.a;
            DoHomeworkActivity doHomeworkActivity = DoHomeworkActivity.this;
            w50Var.d(doHomeworkActivity, this.c, new C0075a(doHomeworkActivity));
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ DoHomeworkActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, DoHomeworkActivity doHomeworkActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = doHomeworkActivity;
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
                ResponseBody responseBodyBody;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("hHaR7p1ZSd7AZZjxyEBD2cd1mOTSX0PewH6T9NJGQ9nHYJT21Q1FkZV4iPbUQ0M=\n", "5xf9gr0tJv4=\n"));
                }
                oy1.b(obj);
                Response response = (Response) this.b.getData();
                String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                this.c.o0(strString != null ? bb0.i(strString) : null);
                File file = this.c.g;
                if (file != null) {
                    of.a(file.delete());
                }
                return pi2.a;
            }
        }

        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(DoHomeworkActivity.this), q40.b(), null, new a(baseResponse, DoHomeworkActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ DoHomeworkActivity c;

            /* renamed from: com.cofbro.qian.wrapper.did.DoHomeworkActivity$c$a$a, reason: collision with other inner class name */
            public static final class C0076a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ DoHomeworkActivity b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0076a(DoHomeworkActivity doHomeworkActivity, fx fxVar) {
                    super(2, fxVar);
                    this.b = doHomeworkActivity;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0076a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0076a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("g+CM4sO4W/7H84X9lqFR+cDjheiMvlH+x+iO+IynUfnA9on6i+xXsZLulfqKolE=\n", "4IHgjuPMNN4=\n"));
                    }
                    oy1.b(obj);
                    this.b.m0();
                    this.b.c0();
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, DoHomeworkActivity doHomeworkActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = doHomeworkActivity;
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
                String strString;
                ResponseBody responseBodyBody;
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    Response response = (Response) this.b.getData();
                    if (response == null || (responseBodyBody = response.body()) == null || (strString = responseBodyBody.string()) == null) {
                        strString = "";
                    }
                    this.c.e = bb0.g(bb0.i(strString), n72.a("+/eut9FNrKc=\n", "lJXE0rI5xcM=\n"), null, 2, null);
                    a71 a71VarC = q40.c();
                    C0076a c0076a = new C0076a(this.c, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0076a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("UpWg3OJ0HTwWhqnDt20XOxGWqdatchc8Fp2ixq1rFzsRg6XEqiARc0ObucSrbhc=\n", "MfTMsMIAchw=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public c() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(DoHomeworkActivity.this), q40.b(), null, new a(baseResponse, DoHomeworkActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ DoHomeworkActivity c;

            /* renamed from: com.cofbro.qian.wrapper.did.DoHomeworkActivity$d$a$a, reason: collision with other inner class name */
            public static final class C0077a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ DoHomeworkActivity b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0077a(DoHomeworkActivity doHomeworkActivity, fx fxVar) {
                    super(2, fxVar);
                    this.b = doHomeworkActivity;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0077a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0077a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("TtiFrt4vAxIKy4yxizYJFQ3bjKSRKQkSCtCHtJEwCRUNzoC2lnsPXV/WnLaXNQk=\n", "Lbnpwv5bbDI=\n"));
                    }
                    oy1.b(obj);
                    this.b.c0();
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, DoHomeworkActivity doHomeworkActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = doHomeworkActivity;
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
                String strString;
                ResponseBody responseBodyBody;
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    Response response = (Response) this.b.getData();
                    if (response == null || (responseBodyBody = response.body()) == null || (strString = responseBodyBody.string()) == null) {
                        strString = "";
                    }
                    this.c.a = mm0.a.b(strString);
                    DoHomeworkActivity doHomeworkActivity = this.c;
                    doHomeworkActivity.Z(doHomeworkActivity.a);
                    a71 a71VarC = q40.c();
                    C0077a c0077a = new C0077a(this.c, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0077a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("JgshqIakeH9iGCi3071yeGUIKKLJonJ/YgMjssm7cnhlHSSwzvB0MDcFOLDPvnI=\n", "RWpNxKbQF18=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public d() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(DoHomeworkActivity.this), q40.b(), null, new a(baseResponse, DoHomeworkActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class e extends fa2 implements Function2 {
        public int a;

        public e(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return DoHomeworkActivity.this.new e(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((e) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                DoHomeworkViewModel doHomeworkViewModelR = DoHomeworkActivity.R(DoHomeworkActivity.this);
                String str = DoHomeworkActivity.this.e;
                this.a = 1;
                if (doHomeworkViewModelR.requestForDownloadUrl(str, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("OajfrBq1d/x9u9azT6x9+3qr1qZVs338faDdtlWqfft6vtq0UuF7syimxrRTr30=\n", "WsmzwDrBGNw=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class f implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public f(Function1 function1) {
            rt0.f(function1, n72.a("OuNhTlqmfSg=\n", "XJYPLS7PEkY=\n"));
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

    public static final /* synthetic */ DoHomeworkViewModel R(DoHomeworkActivity doHomeworkActivity) {
        return doHomeworkActivity.getViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0() {
        ii0 ii0Var = this.r;
        if (ii0Var != null) {
            ii0Var.dismiss();
        }
        this.r = null;
    }

    public static final void e0(DoHomeworkActivity doHomeworkActivity, View view) {
        rt0.f(doHomeworkActivity, n72.a("fD8bjLDU\n", "CFdy/5TkrW0=\n"));
        doHomeworkActivity.finish();
    }

    public static final void f0(DoHomeworkActivity doHomeworkActivity, View view) {
        rt0.f(doHomeworkActivity, n72.a("nmojiDWM\n", "6gJK+xG8lpE=\n"));
        Intent intent = new Intent(n72.a("oHBcZaSmV6iocExypbsd56JqUXil4XTDlUF7WIWbdsiV\n", "wR44F8vPM4Y=\n"));
        intent.setType(n72.a("nSjb\n", "twfx86ESWr8=\n"));
        doHomeworkActivity.startActivityForResult(intent, doHomeworkActivity.f);
    }

    public static final void g0(DoHomeworkActivity doHomeworkActivity, View view) {
        EditText editText;
        rt0.f(doHomeworkActivity, n72.a("DGUqd3mm\n", "eA1DBF2WyvY=\n"));
        text = null;
        Editable text = null;
        if (!doHomeworkActivity.q) {
            ActivityDoHomeworkBinding binding = doHomeworkActivity.getBinding();
            if (binding != null && (editText = binding.tvDoHomework) != null) {
                text = editText.getText();
            }
            doHomeworkActivity.q0(doHomeworkActivity.i, doHomeworkActivity.j + n72.a("CLriksW1rA==\n", "LYmh4uCG6Xg=\n") + URLEncoder.encode(String.valueOf(text), n72.a("SSFKTtE=\n", "HHUMY+ngzxM=\n")) + n72.a("nYDiz9yhvouL9g==\n", "uLOh6u7nzq4=\n"));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(doHomeworkActivity.j);
        String str = doHomeworkActivity.e;
        File file = doHomeworkActivity.g;
        String name = file != null ? file.getName() : null;
        if (name == null) {
            name = "";
        }
        w50 w50Var = w50.a;
        File file2 = doHomeworkActivity.g;
        String name2 = file2 != null ? file2.getName() : null;
        sb.append(doHomeworkActivity.b0(str, name, w50Var.i(name2 != null ? name2 : "")));
        doHomeworkActivity.q0(doHomeworkActivity.i, sb.toString());
    }

    private final void h0() {
        String stringExtra = getIntent().getStringExtra(n72.a("7ma6\n", "mxTWxfS9nl8=\n"));
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.i = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(n72.a("7LlZarwH5ofvv2l+uQ==\n", "nMs8DNV/tug=\n"));
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.j = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra(n72.a("k0wB29v9gk+eRhw=\n", "9ylyuKmU8js=\n"));
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.m = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra(n72.a("5bWJanXpfb0=\n", "ktr7ASGQDdg=\n"));
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.n = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra(n72.a("S7stM9Y=\n", "P9JZX7PmrfM=\n"));
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.p = stringExtra5;
        String stringExtra6 = getIntent().getStringExtra(n72.a("6EYnAVqh\n", "mzNBZzPZj+Y=\n"));
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.d = stringExtra6;
        String stringExtra7 = getIntent().getStringExtra(n72.a("Mdj9IAbzZB42yuA5\n", "UKyJQWWbN2s=\n"));
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.c = stringExtra7;
        String stringExtra8 = getIntent().getStringExtra(n72.a("uma41Dfy1bs=\n", "1QTSsVSGvN8=\n"));
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        this.e = stringExtra8;
        String stringExtra9 = getIntent().getStringExtra(n72.a("ipIa12D6cLI=\n", "7Pt2si6bHdc=\n"));
        this.b = stringExtra9 != null ? stringExtra9 : "";
    }

    private final void i0() {
        ImageView imageView;
        ActivityDoHomeworkBinding binding = getBinding();
        if (binding == null || (imageView = binding.ivHomeworkShare) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: x40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DoHomeworkActivity.j0(this.a, view);
            }
        });
    }

    public static final void j0(DoHomeworkActivity doHomeworkActivity, View view) {
        rt0.f(doHomeworkActivity, n72.a("DdFk+JPg\n", "ebkNi7fQnm4=\n"));
        if (gn0.a.h() == null) {
            af2.g(n72.a("mB5+AvtzFXvYVGxam3R7AdgQLHrpH0hKmA5SD993F37LVHRyAA==\n", "cLHJ53778Oc=\n"));
        } else {
            doHomeworkActivity.l0();
            doHomeworkActivity.p0();
        }
    }

    private final void k0() {
        getViewModel().getSubmitHomeworkLiveData().observe(this, new f(new b()));
        getViewModel().getAttachFileLiveData().observe(this, new f(new c()));
        getViewModel().getRequireDownloadUrl().observe(this, new f(new d()));
    }

    private final void n0() {
        if (this.r == null) {
            this.r = new ii0(this);
        }
        ii0 ii0Var = this.r;
        if (ii0Var != null) {
            ii0Var.setCancelable(false);
        }
        ii0 ii0Var2 = this.r;
        if (ii0Var2 != null) {
            ii0Var2.show();
        }
    }

    public final void Z(String str) {
        if (str.length() > 0) {
            hh hhVar = hh.a;
            hhVar.d().put(n72.a("ufMm+fOBL12I7j0=\n", "3ZxRl5/uTjk=\n"), str);
            hhVar.d().put(n72.a("0BINx44C2/E=\n", "tnthouBjtpQ=\n"), this.b);
        }
    }

    public final void a0(Uri uri) {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new a(uri, null), 2, null);
    }

    public final String b0(String str, String str2, String str3) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(str2, n72.a("59dQIhg=\n", "soMWDyCSbWg=\n"));
        String strEncode2 = URLEncoder.encode(n72.a("k0pAiXc2rAiBDA3RPw==\n", "6Ggv6x1Tz3w=\n") + str + n72.a("Gnpo49WZfM8CdA==\n", "OFZKjbT0Ge0=\n") + str2 + n72.a("5nSsdR0zZKX+eg==\n", "xFiOAWRDAYc=\n") + str3 + n72.a("i8YDyyy4kLKTyAPF\n", "qeohuEXC9ZA=\n"), n72.a("i4CN+eU=\n", "3tTL1N202n0=\n"));
        rt0.c(strEncode2);
        Charset charset = nr.b;
        byte[] bytes = strEncode2.getBytes(charset);
        rt0.e(bytes, n72.a("iHzS1zfYpq/HN4i7Zw==\n", "7xmmlU6sw9w=\n"));
        byte[] bArrEncode = Base64.encode(bytes, 2);
        rt0.e(bArrEncode, n72.a("98joXeIaNsu8iKI=\n", "kqaLMoZ/HuU=\n"));
        String str4 = new String(bArrEncode, charset);
        String str5 = (String) vt.D(a82.o0(str4, new String[]{n72.a("Pw==\n", "Am/4A8mJbMU=\n")}, false, 0, 6, null), 0);
        if (str5 != null) {
            str4 = str5;
        }
        return n72.a("8BRW8qwgW+HmZHfwrCFY4eZiMLHKNiyCpQImx6wgXaC8UT7h5XJtt/AUUae7IXugvFN68KR6eLa0\nSnCnuyE1p7pJYefnZ3ugvFN04OV2O/eRAiew73Jyt7ACJ7CsIFvh5mR85Ptyc6H+QWfj5HZ8q6dD\ncPCsIFrh5xUlp7shNbe2VXru5Xpwo/AUUae7IXCr8BUnqfphfeHmYzCwuzYsgrRJdOzoYDv2k0R6\n7+R8cOm4SHH35XZt4edhdPb9cn2suEJ79qwhWK27VHDw/VByq6BDO+r9fnLh5xU+4eVybbfwFFGn\nuyF/sKFGduqkeni2tEpwp7shNam6Q2Du7DYtgPAVJ+vnYHu2oWZh9uhwduHnFT7t63l7p6FOcae6\nVzv25w==\n", "1ScVgokTHsQ=\n") + str + n72.a("bjHoAq3CiNolYrdM7pigmnkx\n", "SwPaKcur5L8=\n") + strEncode + n72.a("JqL2m3xKf7t36bTVPxBX+zGi\n", "A5DEsBojE94=\n") + str3 + n72.a("iN4dqW620zPehVXnLez7c5/eCrA69NE3wIkKsUz6jWQ=\n", "rewvggjfv1Y=\n") + str4 + n72.a("awI9EVbvbGMrFTx+AKknaydDf1ZE4jA8DxttVkr4fip9ciRXROM4eCdUe1IAqFQkeAI/Sl2+Jk1l\nR2ZeUfMwPA8bPgoVvic6awNNEU3+fGgmRCoJZLAiOz5IKglnvic9awNKHxbYMD0IWWlIRPZwKn11\nKglmvidJKll5HxbeMDwNQCoJYL4mTCxCKghjviZKawNMHxfdZSp9dSoJZuswPAsVPHlH6TA9CBU8\nfwCoVip8dn8fFt4=\n", "TjAPOiWbFQ8=\n");
    }

    public final void d0() {
        TextView textView;
        ConstraintLayout constraintLayout;
        ImageView imageView;
        ConstraintLayout constraintLayout2;
        ActivityDoHomeworkBinding binding = getBinding();
        if (binding != null && (constraintLayout2 = binding.appToolBar) != null) {
            int iA = ik2.a(this) + e60.a(this, 50);
            ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
            layoutParams.height = iA;
            constraintLayout2.setLayoutParams(layoutParams);
        }
        ActivityDoHomeworkBinding binding2 = getBinding();
        if (binding2 != null && (imageView = binding2.ivBack) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: y40
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DoHomeworkActivity.e0(this.a, view);
                }
            });
        }
        ActivityDoHomeworkBinding binding3 = getBinding();
        if (binding3 != null && (constraintLayout = binding3.csAddFile) != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: z40
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DoHomeworkActivity.f0(this.a, view);
                }
            });
        }
        ActivityDoHomeworkBinding binding4 = getBinding();
        if (binding4 != null && (textView = binding4.btSubmit) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: a50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DoHomeworkActivity.g0(this.a, view);
                }
            });
        }
        ActivityDoHomeworkBinding binding5 = getBinding();
        TextView textView2 = binding5 != null ? binding5.tvWorkTitle : null;
        if (textView2 != null) {
            textView2.setText(this.p);
        }
        ActivityDoHomeworkBinding binding6 = getBinding();
        TextView textView3 = binding6 != null ? binding6.tvHomeworkType : null;
        if (textView3 != null) {
            textView3.setText(this.n);
        }
        ActivityDoHomeworkBinding binding7 = getBinding();
        TextView textView4 = binding7 != null ? binding7.tvDescription : null;
        if (textView4 == null) {
            return;
        }
        textView4.setText(this.m);
    }

    public final void l0() {
        if (this.a.length() > 0) {
            return;
        }
        n0();
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new e(null), 2, null);
    }

    public final void m0() {
        String name;
        ActivityDoHomeworkBinding binding = getBinding();
        ConstraintLayout constraintLayout = binding != null ? binding.csAttachedFile : null;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ActivityDoHomeworkBinding binding2 = getBinding();
        TextView textView = binding2 != null ? binding2.tvFileTitle : null;
        if (textView == null) {
            return;
        }
        File file = this.g;
        if (file == null || (name = file.getName()) == null) {
            name = "";
        }
        textView.setText(name);
    }

    public final void o0(su0 su0Var) {
        String strG;
        if (su0Var == null || (strG = bb0.g(su0Var, n72.a("lv0w\n", "+45XF39uIj4=\n"), null, 2, null)) == null) {
            strG = "";
        }
        if (a82.G(strG, n72.a("p14osBx8OA==\n", "1CtL03kPS1E=\n"), false, 2, null)) {
            af2.g(n72.a("10bhIAVh9cKhLPtbng==\n", "MclxxL/FE0o=\n"));
        } else {
            af2.g(n72.a("r6I8HRY6QbP4xRhcjQ==\n", "SS2s+ayepBc=\n"));
        }
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        h0();
        d0();
        k0();
        i0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        super.onActivityResult(i, i2, intent);
        if (i != this.f || i2 != -1 || intent == null || (data = intent.getData()) == null) {
            return;
        }
        n0();
        a0(data);
    }

    public final void p0() {
        new rg2().show(getSupportFragmentManager(), n72.a("3Y5YA5a1ldDvjlgKiL2S0A==\n", "qfw5beXY/KQ=\n"));
    }

    public final void q0(String str, String str2) {
        getViewModel().submitHomework(str, str2);
    }
}
