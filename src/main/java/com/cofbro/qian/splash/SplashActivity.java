package com.cofbro.qian.splash;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.qian.databinding.ActivitySplashBinding;
import com.cofbro.qian.main.MainActivity;
import defpackage.a71;
import defpackage.a82;
import defpackage.cg;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.hh;
import defpackage.ji0;
import defpackage.ki0;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.w50;
import defpackage.y10;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;

@SuppressLint({"CustomSplashScreen"})
/* loaded from: classes.dex */
public final class SplashActivity extends BaseActivity<SplashViewModel, ActivitySplashBinding> {
    public String a = "";

    public static final class a extends fa2 implements Function2 {
        public int a;

        public a(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return SplashActivity.this.new a(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("nOtWj/HbpZjY+F+QpMKvn9/oX4W+3a+Y2ONUlb7Er5/f/VOXuY+p143lT5e4wa8=\n", "/4o649Gvyrg=\n"));
            }
            oy1.b(obj);
            SplashActivity splashActivity = SplashActivity.this;
            splashActivity.a = w50.a.a(splashActivity, n72.a("FCUkHa6Ss6AbLw==\n", "d0pLdsf39ck=\n"));
            SplashActivity.J(SplashActivity.this).checkIfCookieValid(SplashActivity.this.a);
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {
        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            Response response = (Response) baseResponse.getData();
            if (response == null || response.code() != 1999) {
                SplashActivity.this.R();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class c implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public c(Function1 function1) {
            rt0.f(function1, n72.a("rQJm0WmIhag=\n", "y3cIsh3h6sY=\n"));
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

    public static final class d extends fa2 implements Function2 {
        public int a;

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ SplashActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SplashActivity splashActivity, fx fxVar) {
                super(2, fxVar);
                this.b = splashActivity;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new a(this.b, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("jX0kKjxsrWLJbi01aXWnZc5+LSBzaqdiyXUmMHNzp2XOayEydDihLZxzPTJ1dqc=\n", "7hxIRhwYwkI=\n"));
                }
                oy1.b(obj);
                this.b.startActivity(new Intent(this.b, (Class<?>) MainActivity.class));
                this.b.finish();
                return pi2.a;
            }
        }

        public d(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return SplashActivity.this.new d(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((d) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                this.a = 1;
                if (y10.a(1800L, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException(n72.a("ikpjN8zUdYvOWWoomc1/jMlJaj2D0n+LzkJhLYPLf4zJXGYvhIB5xJtEei+Fzn8=\n", "6SsPW+ygGqs=\n"));
                    }
                    oy1.b(obj);
                    return pi2.a;
                }
                oy1.b(obj);
            }
            SplashActivity splashActivity = SplashActivity.this;
            splashActivity.Q(splashActivity.a);
            a71 a71VarC = q40.c();
            a aVar = new a(SplashActivity.this, null);
            this.a = 2;
            if (cg.e(a71VarC, aVar, this) == objC) {
                return objC;
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ SplashViewModel J(SplashActivity splashActivity) {
        return splashActivity.getViewModel();
    }

    private final void O() {
        N();
    }

    private final void P() {
        getViewModel().getCookieValidLiveData().observe(this, new c(new b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(String str) {
        hh hhVar = hh.a;
        hhVar.d().put(n72.a("Yfii\n", "FJHG+9GIhx4=\n"), a82.F0(a82.B0(str, n72.a("MzqUyg==\n", "ZnPQ94SyFsM=\n"), null, 2, null), n72.a("Nw==\n", "DLh2ZkV5lQA=\n"), null, 2, null));
        hhVar.d().put(n72.a("q+5gls4RBA==\n", "yIEP/ad0dxs=\n"), str);
        hhVar.d().put(n72.a("qGTt\n", "zg2JKYwSMUo=\n"), a82.F0(a82.x0(str, n72.a("f9skwg==\n", "GbJA/6bnoek=\n"), null, 2, null), n72.a("aQ==\n", "UmFdr87Mdpo=\n"), null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new d(null), 2, null);
    }

    public final void N() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new a(null), 2, null);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        P();
        O();
    }
}
