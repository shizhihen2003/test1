package com.cofbro.qian.options;

import android.app.AlertDialog;
import android.app.Application;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityOptionsBoxBinding;
import com.cofbro.qian.options.OptionsBoxActivity;
import com.google.android.material.chip.Chip;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.hyphenate.chat.EMClient;
import defpackage.a42;
import defpackage.a82;
import defpackage.af2;
import defpackage.bb0;
import defpackage.e60;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.g70;
import defpackage.hh;
import defpackage.ik2;
import defpackage.ji0;
import defpackage.ki0;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.pr1;
import defpackage.q40;
import defpackage.qi1;
import defpackage.rt0;
import defpackage.su0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.z72;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class OptionsBoxActivity extends BaseActivity<OptionsBoxViewModel, ActivityOptionsBoxBinding> {
    public long b;
    public AlertDialog e;
    public AlertDialog f;
    public boolean g;
    public final ArrayList a = new ArrayList();
    public String c = "";
    public String d = "";

    public static final class a extends u01 implements Function1 {

        /* renamed from: com.cofbro.qian.options.OptionsBoxActivity$a$a, reason: collision with other inner class name */
        public static final class C0066a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ OptionsBoxActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0066a(BaseResponse baseResponse, OptionsBoxActivity optionsBoxActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = optionsBoxActivity;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C0066a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C0066a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ResponseBody responseBodyBody;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("dTKy9giMTvcxIbvpXZVE8DYxu/xHikT3MTqw7EeTRPA2JLfuQNhCuGQ8q+5BlkQ=\n", "FlPemij4Idc=\n"));
                }
                oy1.b(obj);
                Response response = (Response) this.b.getData();
                String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                if (strString == null || !a82.G(strString, n72.a("G2RT7PMpsw==\n", "aBEwj5ZawIo=\n"), false, 2, null)) {
                    af2.g(n72.a("BBIJ2DNvNnNSVwOY\n", "47+3Pbvf09c=\n"));
                } else {
                    af2.g(n72.a("o4lUuRoS0UXUwWDD\n", "RCTqXJKiN80=\n"));
                    this.c.q0();
                }
                return pi2.a;
            }
        }

        public a() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(OptionsBoxActivity.this), q40.b(), null, new C0066a(baseResponse, OptionsBoxActivity.this, null), 2, null);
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
            public final /* synthetic */ OptionsBoxActivity b;
            public final /* synthetic */ BaseResponse c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionsBoxActivity optionsBoxActivity, BaseResponse baseResponse, fx fxVar) {
                super(2, fxVar);
                this.b = optionsBoxActivity;
                this.c = baseResponse;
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
                su0 su0VarI;
                ResponseBody responseBodyBody;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("Na2OuNOBY9txvoenhphp3Hauh7Kch2nbcaWMopyeadx2u4ugm9VvlCSjl6Cam2k=\n", "Vszi1PP1DPs=\n"));
                }
                oy1.b(obj);
                this.b.d = "";
                Response response = (Response) this.c.getData();
                String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                String strG = (strString == null || (su0VarI = bb0.i(strString)) == null) ? null : bb0.g(su0VarI, n72.a("7fXwdn5pCAr+8fZDOWUD\n", "iZSEF1AIZnk=\n"), null, 2, null);
                boolean z = true;
                if (strString == null || !a82.G(strString, n72.a("6aV0a1o/\n", "Dy3kjtCgBeY=\n"), false, 2, null)) {
                    if (strString != null && a82.G(strString, n72.a("UL49/i0Fho0D\n", "tT6vFoOkYBo=\n"), false, 2, null)) {
                        af2.g(n72.a("Wo983pR+ySQJ61abFPEBVASoCY2XOaURWKJ6\n", "vw/uNjrfL7M=\n"));
                        OptionsBoxActivity.Q(this.b).quickAnswer(this.b.c, 100L);
                    }
                    z = false;
                } else {
                    this.b.c0();
                    af2.g(n72.a("JMSi2ujOLbZSq4qiZbJLqSTZtg==\n", "wk4APUVayz4=\n") + strG);
                }
                this.b.o0(z);
                return pi2.a;
            }
        }

        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(OptionsBoxActivity.this), q40.b(), null, new a(OptionsBoxActivity.this, baseResponse, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class c extends fa2 implements Function2 {
        public int a;

        public static final class a extends u01 implements Function0 {
            public final /* synthetic */ OptionsBoxActivity a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionsBoxActivity optionsBoxActivity) {
                super(0);
                this.a = optionsBoxActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m26invoke();
                return pi2.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m26invoke() {
                af2.g(n72.a("85vl/pZ/bEmE59SE\n", "FAJeGyvqisE=\n"));
                this.a.p0();
                hh.a.d().put(n72.a("liqZTRN4BpyLFK5DCWMQ\n", "/0faIn0WY/8=\n"), n72.a("Cn2ZpA==\n", "fg/swQ5DKEw=\n"));
                this.a.Y(true);
            }
        }

        public static final class b extends u01 implements Function0 {
            public final /* synthetic */ OptionsBoxActivity a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OptionsBoxActivity optionsBoxActivity) {
                super(0);
                this.a = optionsBoxActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m27invoke();
                return pi2.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m27invoke() {
                if (rt0.a(hh.a.d().get(n72.a("vOs7QWlnPyuh1QxPc3wp\n", "1YZ4LgcJWkg=\n")), n72.a("lUHXcw==\n", "4TOiFkQfMH4=\n"))) {
                    this.a.p0();
                    this.a.Y(true);
                } else {
                    af2.g(n72.a("pfh2WSfe2yrziXkZ\n", "QmHNvJpLPo4=\n"));
                    this.a.Y(false);
                }
            }
        }

        public c(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return OptionsBoxActivity.this.new c(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((c) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("ZFa0afcIVgcgRb12ohFcACdVvWO4DlwHIF62c7gXXAAnQLFxv1xaSHVYrXG+Elw=\n", "BzfYBdd8OSc=\n"));
            }
            oy1.b(obj);
            g70.a.b(new a(OptionsBoxActivity.this), new b(OptionsBoxActivity.this));
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {
        public d() {
            super(1);
        }

        public final void a(su0 su0Var) {
            OptionsBoxActivity.this.e0(su0Var);
            n72.a("TYX4\n", "Lu2BOFPuSvI=\n");
            StringBuilder sb = new StringBuilder();
            sb.append(n72.a("CzOLwq0eTcRlQbyIH44=\n", "7ac9JyWuq3I=\n"));
            sb.append(su0Var != null ? su0Var.e() : null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((su0) obj);
            return pi2.a;
        }
    }

    public static final class e implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public e(Function1 function1) {
            rt0.f(function1, n72.a("h/T1BkDVRXY=\n", "4YGbZTS8Khg=\n"));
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

    public static final class f extends u01 implements Function1 {
        public f() {
            super(1);
        }

        public final void a(View view) {
            rt0.f(view, n72.a("tJk=\n", "3e3+RSYNXdc=\n"));
            OptionsBoxActivity.this.c0();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class g extends u01 implements Function2 {
        public g() {
            super(2);
        }

        public final void a(Chip chip, long j) {
            rt0.f(chip, n72.a("Nf3uRXVEgxd876Baek+PFWzo5Vg7DdA=\n", "CZyAKhs97ng=\n"));
            OptionsBoxActivity.this.b = j;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Chip) obj, ((Number) obj2).longValue());
            return pi2.a;
        }
    }

    public static final class h extends u01 implements Function1 {
        public h() {
            super(1);
        }

        public final void a(View view) {
            rt0.f(view, n72.a("cPI=\n", "GYYA023yTrE=\n"));
            OptionsBoxActivity.this.d0();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final /* synthetic */ OptionsBoxViewModel Q(OptionsBoxActivity optionsBoxActivity) {
        return optionsBoxActivity.getViewModel();
    }

    public static final void Z(OptionsBoxActivity optionsBoxActivity, boolean z) throws Resources.NotFoundException {
        TextView textView;
        View view;
        TextView textView2;
        View view2;
        TextView textView3;
        rt0.f(optionsBoxActivity, n72.a("8mPqsMVo\n", "hguDw+FYMBo=\n"));
        ActivityOptionsBoxBinding binding = optionsBoxActivity.getBinding();
        TextView textView4 = binding != null ? binding.tvImConnectStatus : null;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        ActivityOptionsBoxBinding binding2 = optionsBoxActivity.getBinding();
        View view3 = binding2 != null ? binding2.tvImLine : null;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        if (!z) {
            ActivityOptionsBoxBinding binding3 = optionsBoxActivity.getBinding();
            textView = binding3 != null ? binding3.tvImConnectStatus : null;
            if (textView != null) {
                textView.setText(optionsBoxActivity.getResources().getString(R.string.im_connect_status_failure));
            }
            ActivityOptionsBoxBinding binding4 = optionsBoxActivity.getBinding();
            if (binding4 != null && (textView2 = binding4.tvImConnectStatus) != null) {
                textView2.setTextColor(R.color.red);
            }
            ActivityOptionsBoxBinding binding5 = optionsBoxActivity.getBinding();
            if (binding5 == null || (view = binding5.tvImLine) == null) {
                return;
            }
            view.setBackgroundColor(R.color.red);
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(optionsBoxActivity, R.anim.im_connect_status_fade_animation);
        ActivityOptionsBoxBinding binding6 = optionsBoxActivity.getBinding();
        textView = binding6 != null ? binding6.tvImConnectStatus : null;
        if (textView != null) {
            textView.setText(optionsBoxActivity.getResources().getString(R.string.im_connect_status_success));
        }
        ActivityOptionsBoxBinding binding7 = optionsBoxActivity.getBinding();
        if (binding7 != null && (textView3 = binding7.tvImConnectStatus) != null) {
            textView3.startAnimation(animationLoadAnimation);
        }
        ActivityOptionsBoxBinding binding8 = optionsBoxActivity.getBinding();
        if (binding8 == null || (view2 = binding8.tvImLine) == null) {
            return;
        }
        view2.startAnimation(animationLoadAnimation);
    }

    private final void a0() {
        ConstraintLayout root;
        String str = (String) hh.a.d().get(n72.a("C6BVNi8OKWgbh0QrJwsf\n", "ac8hQkBjawk=\n"));
        int i = str != null ? Integer.parseInt(str) : 0;
        if (i > 80) {
            ActivityOptionsBoxBinding binding = getBinding();
            ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i;
            }
            ActivityOptionsBoxBinding binding2 = getBinding();
            ConstraintLayout root2 = binding2 != null ? binding2.getRoot() : null;
            if (root2 == null) {
                return;
            }
            root2.setLayoutParams(marginLayoutParams);
        }
    }

    private final void f0() {
        a42.a.c(this);
        String bySp = UtilsKt.getBySp(this, n72.a("+BmYOWqq5j/+CYMedJnpOOADnw==\n", "iWzxWgHriEw=\n"));
        this.b = (bySp == null || bySp.length() == 0) ? 4400L : Long.parseLong(bySp);
    }

    private final void g0() {
        FloatingActionButton floatingActionButton;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ActivityOptionsBoxBinding binding = getBinding();
        if (binding != null && (constraintLayout2 = binding.groupChatSign) != null) {
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: li1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws InterruptedException {
                    OptionsBoxActivity.h0(this.a, view);
                }
            });
        }
        ActivityOptionsBoxBinding binding2 = getBinding();
        if (binding2 != null && (constraintLayout = binding2.quickAnswer) != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: mi1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OptionsBoxActivity.i0(this.a, view);
                }
            });
        }
        ActivityOptionsBoxBinding binding3 = getBinding();
        if (binding3 == null || (floatingActionButton = binding3.optionsBoxSetting) == null) {
            return;
        }
        floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: ni1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OptionsBoxActivity.j0(this.a, view);
            }
        });
    }

    public static final void h0(OptionsBoxActivity optionsBoxActivity, View view) throws InterruptedException {
        rt0.f(optionsBoxActivity, n72.a("xD+Wfzz/\n", "sFf/DBjPdNc=\n"));
        optionsBoxActivity.b0();
    }

    public static final void i0(OptionsBoxActivity optionsBoxActivity, View view) {
        rt0.f(optionsBoxActivity, n72.a("yYJyJmvG\n", "veobVU/2bEE=\n"));
        optionsBoxActivity.r0();
    }

    public static final void j0(OptionsBoxActivity optionsBoxActivity, View view) {
        rt0.f(optionsBoxActivity, n72.a("tYBzWpEO\n", "wegaKbU+cpU=\n"));
        optionsBoxActivity.s0();
    }

    private final void k0() {
        getViewModel().getSignLiveData().observe(this, new e(new a()));
        getViewModel().getQuickAnswer().observe(this, new e(new b()));
    }

    private final void l0() {
        a0();
        X();
    }

    private final void m0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new c(null), 2, null);
    }

    public final void X() {
        ConstraintLayout constraintLayout;
        ActivityOptionsBoxBinding binding = getBinding();
        if (binding == null || (constraintLayout = binding.groupChatSign) == null) {
            return;
        }
        int iA = ik2.a(this) + e60.a(this, 16);
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = iA;
        }
        constraintLayout.setLayoutParams(marginLayoutParams);
    }

    public final void Y(final boolean z) {
        ConstraintLayout root;
        ActivityOptionsBoxBinding binding = getBinding();
        if (binding == null || (root = binding.getRoot()) == null) {
            return;
        }
        root.post(new Runnable() { // from class: ki1
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                OptionsBoxActivity.Z(this.a, z);
            }
        });
    }

    public final void b0() throws InterruptedException {
        if (this.a.isEmpty()) {
            af2.g(n72.a("jtLPGrOhNrTJtvt764d07unagF+y3Fi2jOvcF4aY\n", "aFBn8gw50AY=\n"));
            return;
        }
        for (String str : this.a) {
            getViewModel().preSign(str);
            Thread.sleep(100L);
            getViewModel().sign(str);
        }
    }

    public final void c0() {
        this.g = false;
        AlertDialog alertDialog = this.e;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.e = null;
    }

    public final void d0() {
        AlertDialog alertDialog = this.f;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.f = null;
    }

    public final void e0(su0 su0Var) {
        String strG;
        Integer numValueOf = (su0Var == null || (strG = bb0.g(su0Var, n72.a("UiN6eLE=\n", "M1cDCNTmrmE=\n"), null, 2, null)) == null) ? null : Integer.valueOf(Integer.parseInt(strG));
        String strG2 = su0Var != null ? bb0.g(su0Var, n72.a("ejUu\n", "G1xK5xecSaE=\n"), null, 2, null) : null;
        if (strG2 == null || rt0.a(this.d, strG2)) {
            return;
        }
        this.d = strG2;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            this.a.add(strG2);
        }
        if (numValueOf != null && numValueOf.intValue() == 4 && this.g) {
            this.c = z72.x(a82.x0(bb0.g(su0Var, n72.a("Ltdi\n", "W6UO2/7PFoE=\n"), null, 2, null), n72.a("6w==\n", "1GOv/fKn4JI=\n"), null, 2, null), n72.a("oBGQV4Q9VDOoH4VMixFg\n", "wXLkPvJYBEE=\n"), n72.a("8hYhaORUIEY=\n", "k3VVAZIxaSI=\n"), false, 4, null);
            getViewModel().quickAnswer(this.c, this.b);
        }
    }

    public final void n0() throws IOException {
        String bySp = UtilsKt.getBySp(this, n72.a("W1v1vHjofqRAXf2SZP9YtFs=\n", "KT6W0wqML9E=\n"));
        if (bySp == null) {
            bySp = "";
        }
        if (rt0.a(bySp, n72.a("YQ==\n", "UKLzjBbvPn8=\n"))) {
            a42.a.g(this);
        }
    }

    public final void o0(boolean z) throws IOException {
        String str;
        String str2;
        String str3 = (String) hh.a.d().get(n72.a("lm/B\n", "4walY4o7m4o=\n"));
        if (str3 != null) {
            if (z) {
                str = "j1OfPA0R\n";
                str2 = "adsP2YeOYZU=\n";
            } else {
                str = "flJ/fIin\n";
                str2 = "m/bOlDwCNKw=\n";
            }
            a42.a.f(this, str3, n72.a("3Qrd00Nm\n", "O4B/NO7ypLA=\n"), n72.a(str, str2));
        }
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        g70 g70Var = g70.a;
        Application application = getApplication();
        rt0.e(application, n72.a("WjJbudeI5HJeNluRyJagNRN5Bg==\n", "PVcv+Kf4iBs=\n"));
        g70Var.a(application);
        EMClient.getInstance().setDebugMode(true);
        m0();
        f0();
        l0();
        k0();
        g0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        g70.a.f();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws IOException {
        n0();
        super.onStop();
    }

    public final void p0() {
        g70.a.c(new d());
    }

    public final void q0() {
        if (!this.a.isEmpty()) {
            this.a.remove(0);
        }
    }

    public final void r0() {
        pr1 pr1Var = new pr1(this);
        pr1Var.c(new f());
        pr1Var.setCancelable(false);
        pr1Var.show();
        this.e = pr1Var;
        this.g = true;
    }

    public final void s0() {
        qi1 qi1Var = new qi1(this);
        qi1Var.k(new g());
        qi1Var.l(new h());
        qi1Var.show();
        this.f = qi1Var;
    }
}
