package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.hymvvmutils.base.BaseFragment;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.databinding.FragmentTaskBinding;
import com.cofbro.qian.mapsetting.MapActivity;
import com.cofbro.qian.photo.PhotoSignActivity;
import com.cofbro.qian.scan.ScanActivity;
import com.cofbro.qian.wrapper.WrapperActivity;
import com.cofbro.qian.wrapper.task.TaskViewModel;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class fc2 extends BaseFragment<TaskViewModel, FragmentTaskBinding> {
    public boolean a;
    public double b;
    public double c;
    public boolean g;
    public xi0 m;
    public AlertDialog n;
    public su0 q;
    public boolean s;
    public WrapperActivity u;
    public ac2 v;
    public Dialog w;
    public String d = "";
    public String e = "";
    public String f = "";
    public String i = "";
    public String j = "";
    public String p = "";
    public String r = "";
    public final int t = 1;

    public static final class a extends u01 implements Function1 {

        /* renamed from: fc2$a$a, reason: collision with other inner class name */
        public static final class C0094a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ fc2 b;
            public final /* synthetic */ BaseResponse c;

            /* renamed from: fc2$a$a$a, reason: collision with other inner class name */
            public static final class C0095a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ fc2 b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0095a(fc2 fc2Var, fx fxVar) {
                    super(2, fxVar);
                    this.b = fc2Var;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0095a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0095a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("Ybf5AwAvqMAlpPAcVTaixyK08AlPKaLAJb/7GU8wosciofwbSHukj3C54BtJNaI=\n", "AtaVbyBbx+A=\n"));
                    }
                    oy1.b(obj);
                    this.b.h0();
                    return pi2.a;
                }
            }

            /* renamed from: fc2$a$a$b */
            public static final class b extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ fc2 c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(String str, fc2 fc2Var, fx fxVar) {
                    super(2, fxVar);
                    this.b = str;
                    this.c = fc2Var;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new b(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((b) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    su0 su0VarI;
                    ac2 ac2Var;
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("H3qFK3o3z5lbaYw0Ly7Fnlx5jCE1McWZW3KHMTUoxZ5cbIAzMmPD1g50nDMzLcU=\n", "fBvpR1pDoLk=\n"));
                    }
                    oy1.b(obj);
                    String str = this.b;
                    if (str != null && (su0VarI = bb0.i(str)) != null && (ac2Var = this.c.v) != null) {
                        ac2Var.f(su0VarI);
                    }
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0094a(fc2 fc2Var, BaseResponse baseResponse, fx fxVar) {
                super(2, fxVar);
                this.b = fc2Var;
                this.c = baseResponse;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C0094a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C0094a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                SmartRefreshLayout smartRefreshLayout;
                ResponseBody responseBodyBody;
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    if (this.b.s) {
                        this.b.s = false;
                        FragmentTaskBinding fragmentTaskBindingQ = fc2.q(this.b);
                        if (fragmentTaskBindingQ != null && (smartRefreshLayout = fragmentTaskBindingQ.rflSignTask) != null) {
                            smartRefreshLayout.o();
                        }
                    }
                    if (this.c.getData() == null) {
                        a71 a71VarC = q40.c();
                        C0095a c0095a = new C0095a(this.b, null);
                        this.a = 1;
                        if (cg.e(a71VarC, c0095a, this) == objC) {
                            return objC;
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException(n72.a("6djSyQKbEZKty9vWV4Iblarb28NNnRuSrdDQ002EG5WqztfRSs8d3fjWy9FLgRs=\n", "irm+pSLvfrI=\n"));
                        }
                        oy1.b(obj);
                        return pi2.a;
                    }
                    oy1.b(obj);
                }
                Response response = (Response) this.c.getData();
                String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                a71 a71VarC2 = q40.c();
                b bVar = new b(strString, this.b, null);
                this.a = 2;
                if (cg.e(a71VarC2, bVar, this) == objC) {
                    return objC;
                }
                return pi2.a;
            }
        }

        public a() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(fc2.this), q40.b(), null, new C0094a(fc2.this, baseResponse, null), 2, null);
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
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ fc2 c;

            /* renamed from: fc2$b$a$a, reason: collision with other inner class name */
            public static final class C0096a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ fc2 b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0096a(fc2 fc2Var, fx fxVar) {
                    super(2, fxVar);
                    this.b = fc2Var;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0096a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0096a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("3BIcLi8Ur6+YARUxeg2lqJ8RFSRgEqWvmBoeNGALpaifBBk2Z0Cj4M0cBTZmDqU=\n", "v3NwQg9gwI8=\n"));
                    }
                    oy1.b(obj);
                    this.b.h0();
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, fc2 fc2Var, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = fc2Var;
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
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    if (this.b.getData() == null) {
                        a71 a71VarC = q40.c();
                        C0096a c0096a = new C0096a(this.c, null);
                        this.a = 1;
                        if (cg.e(a71VarC, c0096a, this) == objC) {
                            return objC;
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException(n72.a("C06PssGW8ktPXYatlI/4TEhNhriOkPhLT0aNqI6J+ExIWIqqicL+BBpAlqqIjPg=\n", "aC/j3uHinWs=\n"));
                        }
                        oy1.b(obj);
                        return pi2.a;
                    }
                    oy1.b(obj);
                }
                Response response = (Response) this.b.getData();
                String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                this.c.q = strString != null ? bb0.i(strString) : null;
                fc2 fc2Var = this.c;
                su0 su0Var = fc2Var.q;
                this.a = 2;
                if (fc2Var.r0(su0Var, this) == objC) {
                    return objC;
                }
                return pi2.a;
            }
        }

        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(fc2.this), q40.b(), null, new a(baseResponse, fc2.this, null), 2, null);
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
            public final /* synthetic */ fc2 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, fc2 fc2Var, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = fc2Var;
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
                String strF0;
                String strX0;
                ResponseBody responseBodyBody;
                String strI;
                String strH;
                Object objC = ut0.c();
                int i = this.a;
                String str = "";
                if (i == 0) {
                    oy1.b(obj);
                    Response response = (Response) this.b.getData();
                    String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                    if (strString == null || (strX0 = a82.x0(strString, n72.a("oPFqYl4RZoA=\n", "w54OB2M2Tac=\n"), null, 2, null)) == null || (strF0 = a82.F0(strX0, n72.a("vw==\n", "mMbdZl6bmMQ=\n"), null, 2, null)) == null) {
                        strF0 = "";
                    }
                    TaskViewModel taskViewModelD = fc2.D(this.c);
                    String strD = di2.a.d(strF0);
                    this.a = 1;
                    if (TaskViewModel.analysis2$default(taskViewModelD, strD, null, this, 2, null) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            throw new IllegalStateException(n72.a("gGjFftp2Y8DEe8xhj29px8NrzHSVcGnAxGDHZJVpacfDfsBmkiJvj5Fm3GaTbGk=\n", "4wmpEvoCDOA=\n"));
                        }
                        oy1.b(obj);
                        return pi2.a;
                    }
                    oy1.b(obj);
                }
                WrapperActivity wrapperActivity = this.c.u;
                if (wrapperActivity == null || (strI = wrapperActivity.I()) == null) {
                    strI = "";
                }
                WrapperActivity wrapperActivity2 = this.c.u;
                if (wrapperActivity2 != null && (strH = wrapperActivity2.H()) != null) {
                    str = strH;
                }
                if (this.c.j.length() > 0) {
                    fc2 fc2Var = this.c;
                    this.a = 2;
                    if (fc2Var.A0(this) == objC) {
                        return objC;
                    }
                } else if (this.c.f.length() > 0) {
                    fc2 fc2Var2 = this.c;
                    fc2Var2.F0(fc2Var2.f);
                } else {
                    fc2 fc2Var3 = this.c;
                    String str2 = fc2Var3.i;
                    this.a = 3;
                    if (fc2Var3.g0(str2, str, strI, this) == objC) {
                        return objC;
                    }
                }
                return pi2.a;
            }
        }

        public c() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(fc2.this), q40.b(), null, new a(baseResponse, fc2.this, null), 2, null);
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
            public final /* synthetic */ fc2 c;

            /* renamed from: fc2$d$a$a, reason: collision with other inner class name */
            public static final class C0097a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ fc2 b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0097a(fc2 fc2Var, fx fxVar) {
                    super(2, fxVar);
                    this.b = fc2Var;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0097a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0097a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("gV6eUca+KITFTZdOk6cig8Jdl1uJuCKExVacS4mhIoPCSJtJjuoky5BQh0mPpCI=\n", "4j/yPebKR6Q=\n"));
                    }
                    oy1.b(obj);
                    this.b.h0();
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, fc2 fc2Var, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = fc2Var;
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
                    if (this.b.getData() == null) {
                        a71 a71VarC = q40.c();
                        C0097a c0097a = new C0097a(this.c, null);
                        this.a = 1;
                        if (cg.e(a71VarC, c0097a, this) == objC) {
                            return objC;
                        }
                    } else {
                        Response response = (Response) this.b.getData();
                        if (response == null || (responseBodyBody = response.body()) == null || (strString = responseBodyBody.string()) == null) {
                            strString = "";
                        }
                        this.c.j = mm0.a.g(strString);
                        fc2 fc2Var = this.c;
                        this.a = 2;
                        if (fc2Var.A0(this) == objC) {
                            return objC;
                        }
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException(n72.a("8eJ8uHLhI+m18XWnJ/gp7rLhdbI95ynptep+oj3+Ke6y9HmgOrUvpuDsZaA7+yk=\n", "koMQ1FKVTMk=\n"));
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
            eg.b(LifecycleOwnerKt.getLifecycleScope(fc2.this), q40.b(), null, new a(baseResponse, fc2.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class e extends u01 implements Function1 {

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ fc2 c;

            /* renamed from: fc2$e$a$a, reason: collision with other inner class name */
            public static final class C0098a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ fc2 b;
                public final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0098a(fc2 fc2Var, String str, fx fxVar) {
                    super(2, fxVar);
                    this.b = fc2Var;
                    this.c = str;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0098a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0098a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objC = ut0.c();
                    int i = this.a;
                    if (i == 0) {
                        oy1.b(obj);
                        this.b.g = true;
                        fc2.E0(this.b, this.c, null, null, 6, null);
                        fc2 fc2Var = this.b;
                        String str = this.c;
                        this.a = 1;
                        if (fc2Var.u0(str, this) == objC) {
                            return objC;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException(n72.a("svNATGX5okf24ElTMOCoQPHwSUYq/6hH9vtCVirmqEDx5UVULa2uCKP9WVQs46g=\n", "0ZIsIEWNzWc=\n"));
                            }
                            oy1.b(obj);
                            return pi2.a;
                        }
                        oy1.b(obj);
                    }
                    fc2 fc2Var2 = this.b;
                    String str2 = this.c;
                    this.a = 2;
                    if (fc2Var2.G0(str2, this) == objC) {
                        return objC;
                    }
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, fc2 fc2Var, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = fc2Var;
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
                    a71 a71VarC = q40.c();
                    C0098a c0098a = new C0098a(this.c, strString, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0098a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("r+j/GAlIW5Pr+/YHXFFRlOzr9hJGTlGT6+D9AkZXUZTs/voAQRxX3L7m5gBAUlE=\n", "zImTdCk8NLM=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public e() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(fc2.this), q40.b(), null, new a(baseResponse, fc2.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class f extends u01 implements Function1 {
        public f() {
            super(1);
        }

        public final void a(su0 su0Var) {
            rt0.f(su0Var, n72.a("eq5BJq9LoTc=\n", "E9okS+sq1VY=\n"));
            fc2.this.z0(su0Var);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((su0) obj);
            return pi2.a;
        }
    }

    public static final class g extends u01 implements Function3 {
        public final /* synthetic */ Function0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0 function0) {
            super(3);
            this.b = function0;
        }

        public final void a(double d, double d2, String str) {
            rt0.f(str, n72.a("ZM7GyHLZhnc=\n", "CKGlqQaw6Rk=\n"));
            fc2.this.b = d;
            fc2.this.c = d2;
            fc2.this.d = str;
            this.b.invoke();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((Number) obj).doubleValue(), ((Number) obj2).doubleValue(), (String) obj3);
            return pi2.a;
        }
    }

    public static final class h extends u01 implements Function1 {
        public static final h a = new h();

        public h() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("V3Y=\n", "PgKqO1BkirU=\n"));
            af2.g(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class i extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return fc2.this.new i(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((i) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strF0;
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                fc2 fc2Var = fc2.this;
                String str = this.c;
                if (str == null || (strF0 = a82.F0(str, n72.a("ng==\n", "uPQClNdQPE0=\n"), null, 2, null)) == null) {
                    strF0 = "";
                }
                this.a = 1;
                if (fc2Var.d0(strF0, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("rd1GoQdYR7npzk++UkFNvu7eT6tIXk256dVEu0hHTb7uy0O5TwxL9rzTX7lOQk0=\n", "zrwqzScsKJk=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class j extends fa2 implements Function2 {
        public int a;

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ fc2 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(fc2 fc2Var, fx fxVar) {
                super(2, fxVar);
                this.b = fc2Var;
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
                    throw new IllegalStateException(n72.a("TDjkel3Tj9oIK+1lCMqF3Q877XAS1YXaCDDmYBLMhd0PLuFiFYeDlV02/WIUyYU=\n", "L1mIFn2n4Po=\n"));
                }
                oy1.b(obj);
                this.b.h0();
                return pi2.a;
            }
        }

        public j(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return fc2.this.new j(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((j) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strC;
            String strA;
            String strB;
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                hc2 hc2Var = new hc2(fc2.this.o0());
                hc2Var.b();
                List<ny1> listA = hc2Var.a();
                fc2 fc2Var = fc2.this;
                for (ny1 ny1Var : listA) {
                    String str = "";
                    if (ny1Var == null || (strC = ny1Var.c()) == null) {
                        strC = "";
                    }
                    if (ny1Var == null || (strA = ny1Var.a()) == null) {
                        strA = "";
                    }
                    if (ny1Var != null && (strB = ny1Var.b()) != null) {
                        str = strB;
                    }
                    fc2Var.D0(strA, str, strC);
                }
                a71 a71VarC = q40.c();
                a aVar = new a(fc2.this, null);
                this.a = 1;
                if (cg.e(a71VarC, aVar, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("E4ikHIyqfBBXm60D2bN2F1CLrRbDrHYQV4CmBsO1dhdQnqEExP5wXwKGvQTFsHY=\n", "cOnIcKzeEzA=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class k extends hx {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public k(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return fc2.this.r0(null, this);
        }
    }

    public static final class l extends fa2 implements Function2 {
        public int a;

        public l(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return fc2.this.new l(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((l) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                TaskViewModel taskViewModelD = fc2.D(fc2.this);
                String str = fc2.this.r;
                this.a = 1;
                if (TaskViewModel.preSign$default(taskViewModelD, str, null, this, 2, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("jo1C1ozlanPKnkvJ2fxgdM2OS9zD42BzyoVAzMP6YHTNm0fOxLFmPJ+DW87F/2A=\n", "7ewuuqyRBVM=\n"));
                }
                oy1.b(obj);
            }
            fc2.this.J0();
            return pi2.a;
        }
    }

    public static final class m extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return fc2.this.new m(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((m) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                fc2.this.h0();
                fc2 fc2Var = fc2.this;
                String str = fc2Var.i;
                String str2 = this.c;
                this.a = 1;
                if (fc2Var.v0(str, str2, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("FwsWUxc9uqZTGB9MQiSwoVQIH1lYO7CmUwMUSVgisKFUHRNLX2m26QYFD0teJ7A=\n", "dGp6PzdJ1YY=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class n extends fa2 implements Function2 {
        public int a;

        public n(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return fc2.this.new n(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((n) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("qGAsPLwLP9rscyUj6RI13etjJTbzDTXa7GguJvMUNd3rdikk9F8zlbluNST1ETU=\n", "ywFAUJx/UPo=\n"));
            }
            oy1.b(obj);
            fc2 fc2Var = fc2.this;
            fc2Var.H0(fc2Var.p, fc2.this.r);
            return pi2.a;
        }
    }

    public static final class o extends hx {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public o(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return fc2.this.t0(null, this);
        }
    }

    public static final class p implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public p(Function1 function1) {
            rt0.f(function1, n72.a("Hc24GR/sO64=\n", "e7jWemuFVMA=\n"));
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

    public static final class q extends u01 implements Function1 {
        public final /* synthetic */ d42 a;
        public final /* synthetic */ fc2 b;
        public final /* synthetic */ String c;

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ fc2 b;
            public final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(fc2 fc2Var, String str, fx fxVar) {
                super(2, fxVar);
                this.b = fc2Var;
                this.c = str;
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
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    fc2 fc2Var = this.b;
                    String str = this.c;
                    this.a = 1;
                    if (fc2Var.d0(str, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("AAjxDNcPU4JEG/gTghZZhUML+AaYCVmCRADzFpgQWYVDHvQUn1tfzREG6BSeFVk=\n", "Y2mdYPd7PKI=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(d42 d42Var, fc2 fc2Var, String str) {
            super(1);
            this.a = d42Var;
            this.b = fc2Var;
            this.c = str;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("Nfg=\n", "XIyd7Zso/7E=\n"));
            eg.b(LifecycleOwnerKt.getLifecycleScope(this.a), q40.b(), null, new a(this.b, this.c, null), 2, null);
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class r extends u01 implements Function1 {
        public final /* synthetic */ String a;
        public final /* synthetic */ fc2 b;
        public final /* synthetic */ String c;
        public final /* synthetic */ d42 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, fc2 fc2Var, String str2, d42 d42Var) {
            super(1);
            this.a = str;
            this.b = fc2Var;
            this.c = str2;
            this.d = d42Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("xFI=\n", "rSZQkOk9Nqk=\n"));
            if (rt0.a(this.a, n72.a("Hw==\n", "LHpUh9b/N0g=\n"))) {
                this.b.x0(this.c);
            } else {
                this.b.w0(this.c);
            }
            this.d.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class s extends u01 implements Function1 {
        public final /* synthetic */ String b;

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ fc2 b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(fc2 fc2Var, String str, String str2, fx fxVar) {
                super(2, fxVar);
                this.b = fc2Var;
                this.c = str;
                this.d = str2;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new a(this.b, this.c, this.d, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    this.b.j = this.c;
                    fc2 fc2Var = this.b;
                    String str = this.d;
                    this.a = 1;
                    if (fc2Var.d0(str, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("gMFXJiFLoDrE0l45dFKqPcPCXixuTao6xMlVPG5Uqj3D11I+aR+sdZHPTj5oUao=\n", "46A7SgE/zxo=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str) {
            super(1);
            this.b = str;
        }

        public final void a(String str) {
            rt0.f(str, n72.a("WXY=\n", "MALRb71D+Yg=\n"));
            fc2.this.y0();
            eg.b(LifecycleOwnerKt.getLifecycleScope(fc2.this), q40.b(), null, new a(fc2.this, str, this.b, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class t extends u01 implements Function1 {
        public final /* synthetic */ gt a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(gt gtVar) {
            super(1);
            this.a = gtVar;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("Gok=\n", "c/07ChCKew0=\n"));
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class u extends u01 implements Function1 {
        public final /* synthetic */ xi0 a;
        public final /* synthetic */ fc2 b;
        public final /* synthetic */ String c;

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ fc2 b;
            public final /* synthetic */ tv1 c;
            public final /* synthetic */ String d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(fc2 fc2Var, tv1 tv1Var, String str, fx fxVar) {
                super(2, fxVar);
                this.b = fc2Var;
                this.c = tv1Var;
                this.d = str;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new a(this.b, this.c, this.d, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    this.b.j = (String) this.c.a;
                    fc2 fc2Var = this.b;
                    String str = this.d;
                    this.a = 1;
                    if (fc2Var.d0(str, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("Du2+QWsuLPxK/rdePjcm+03ut0skKCb8SuW8WyQxJvtN+7tZI3ogsx/jp1kiNCY=\n", "bYzSLUtaQ9w=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(xi0 xi0Var, fc2 fc2Var, String str) {
            super(1);
            this.a = xi0Var;
            this.b = fc2Var;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("3BLxSD/dc4E=\n", "tXyBPUuNBOU=\n"));
            this.a.c(false);
            tv1 tv1Var = new tv1();
            tv1Var.a = "";
            Iterator it = list.iterator();
            while (it.hasNext()) {
                tv1Var.a = ((String) tv1Var.a) + ((Number) it.next()).intValue();
            }
            eg.b(LifecycleOwnerKt.getLifecycleScope(this.b), q40.b(), null, new a(this.b, tv1Var, this.c, null), 2, null);
        }
    }

    public static final class v extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return fc2.this.new v(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((v) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                TaskViewModel taskViewModelD = fc2.D(fc2.this);
                String strV = di2.a.v(this.c);
                this.a = 1;
                if (taskViewModelD.findSignType(strV, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("5FLfJUSqQSegQdY6EbNLIKdR1i8LrEsnoFrdPwu1SyCnRNo9DP5NaPVcxj0NsEs=\n", "hzOzSWTeLgc=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class w extends hx {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public w(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return fc2.this.A0(this);
        }
    }

    public static final class x extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        public static final class a extends u01 implements Function0 {
            public final /* synthetic */ fc2 a;
            public final /* synthetic */ String b;

            /* renamed from: fc2$x$a$a, reason: collision with other inner class name */
            public static final class C0099a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ fc2 b;
                public final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0099a(fc2 fc2Var, String str, fx fxVar) {
                    super(2, fxVar);
                    this.b = fc2Var;
                    this.c = str;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0099a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0099a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objC = ut0.c();
                    int i = this.a;
                    if (i == 0) {
                        oy1.b(obj);
                        String str = n72.a("yTN/EYAaP7WQKzxY0QMytdtleBCWTWk=\n", "shENdPNvU8E=\n") + this.b.b + n72.a("+tlCpr5SbX6jn0vr6g==\n", "1vsuydA1BAo=\n") + this.b.c + n72.a("UrztSiA4f9oNvLYM\n", "fp6MLkRKGqk=\n") + this.b.d + n72.a("aV8=\n", "SyLMjEqQghg=\n");
                        fc2 fc2Var = this.b;
                        String strEncode = URLEncoder.encode(str, n72.a("OxpMdg4=\n", "bk4KWzZBl6s=\n"));
                        rt0.e(strEncode, n72.a("uGpOBNlCis7zKgQ=\n", "3QQta70nouA=\n"));
                        fc2Var.e = strEncode;
                        TaskViewModel taskViewModelD = fc2.D(this.b);
                        String strW = di2.a.w(this.c, this.b.e);
                        this.a = 1;
                        if (taskViewModelD.sign(strW, this) == objC) {
                            return objC;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException(n72.a("/VvzxcEtmvS5SPralDSQ875Y+s+OK5D0uVPx344ykPO+TfbdiXmWu+xV6t2IN5A=\n", "njqfqeFZ9dQ=\n"));
                        }
                        oy1.b(obj);
                    }
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(fc2 fc2Var, String str) {
                super(0);
                this.a = fc2Var;
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m41invoke();
                return pi2.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m41invoke() {
                eg.b(LifecycleOwnerKt.getLifecycleScope(this.a), q40.b(), null, new C0099a(this.a, this.b, null), 2, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return fc2.this.new x(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((x) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                TaskViewModel taskViewModelD = fc2.D(fc2.this);
                String str = fc2.this.r;
                this.a = 1;
                if (TaskViewModel.preSign$default(taskViewModelD, str, null, this, 2, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("gdMeMZ2Q8ArFwBcuyIn6DcLQFzvSlvoKxdscK9KP+g3CxRsp1cT8RZDdBynUivo=\n", "4rJyXb3knyo=\n"));
                }
                oy1.b(obj);
            }
            fc2 fc2Var = fc2.this;
            fc2Var.n0(new a(fc2Var, this.c));
            return pi2.a;
        }
    }

    public static /* synthetic */ Object C0(fc2 fc2Var, String str, String str2, fx fxVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        return fc2Var.B0(str, str2, fxVar);
    }

    public static final /* synthetic */ TaskViewModel D(fc2 fc2Var) {
        return fc2Var.getViewModel();
    }

    public static /* synthetic */ void E0(fc2 fc2Var, String str, String str2, String str3, int i2, Object obj) throws IOException {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            str3 = "";
        }
        fc2Var.D0(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object G0(String str, fx fxVar) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        rt0.e(fragmentActivityRequireActivity, n72.a("g0OGroJhNOKSUp6tgmcoi98I2fI=\n", "8Sb32+sTUaM=\n"));
        String bySp = UtilsKt.getBySp(fragmentActivityRequireActivity, n72.a("Bh1b7LtRbso=\n", "dXQ8guw4GqI=\n"));
        if (bySp == null || !Boolean.parseBoolean(bySp) || (!this.a && !a82.G(str, n72.a("RCq6mbUlBA==\n", "N1/Z+tBWd0w=\n"), false, 2, null) && !a82.G(str, n72.a("FeMmPmpO3UViqxJE\n", "8k6Y2+L+O80=\n"), false, 2, null))) {
            return pi2.a;
        }
        y0();
        Object objP0 = p0(fxVar);
        return objP0 == ut0.c() ? objP0 : pi2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d0(String str, fx fxVar) {
        Object objAnalysis = getViewModel().analysis(di2.a.e(str), fxVar);
        return objAnalysis == ut0.c() ? objAnalysis : pi2.a;
    }

    private final void e0() {
        WrapperActivity wrapperActivity = this.u;
        if (wrapperActivity != null) {
            q0(wrapperActivity.I(), wrapperActivity.H(), wrapperActivity.K());
        }
    }

    private final String f0(String str) {
        return a82.F0(a82.x0(str, n72.a("aUHWEQ==\n", "PAiSLN6Ar/E=\n"), null, 2, null), n72.a("Zg==\n", "XdsyFcqw9so=\n"), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0() {
        Dialog dialog = this.w;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.w = null;
    }

    private final void i0() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        rt0.d(fragmentActivityRequireActivity, n72.a("I9HHqhAq9jojy9/mUiy3NyzX3+ZEJrc6IsqGqEUl+3Q53dujECr4OWPHxKBSO/h6PM3KqB4+5TU9\n1M60Hh7lNT3UzrRxKuM9O83fvw==\n", "TaSrxjBJl1Q=\n"));
        this.u = (WrapperActivity) fragmentActivityRequireActivity;
        a42 a42Var = a42.a;
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("0KhOqGP5RJfNo0u4cv8J+ozjFg==\n", "os0/3QqLIdQ=\n"));
        a42Var.c(contextRequireContext);
    }

    private final void j0() {
        getViewModel().getQueryActiveTaskListLiveData().observe(this, new p(new a()));
        getViewModel().getSignTypeLiveData().observe(this, new p(new b()));
        getViewModel().getAnalysisLiveData().observe(this, new p(new c()));
        getViewModel().getSignCodeLiveData().observe(this, new p(new d()));
        getViewModel().getSignLiveData().observe(this, new p(new e()));
    }

    private final void k0() {
        final SmartRefreshLayout smartRefreshLayout;
        RecyclerView recyclerView;
        FragmentTaskBinding binding = getBinding();
        if (binding != null && (recyclerView = binding.rvSignTask) != null) {
            ac2 ac2Var = new ac2();
            this.v = ac2Var;
            ac2Var.g(new f());
            recyclerView.setAdapter(this.v);
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        }
        FragmentTaskBinding binding2 = getBinding();
        if (binding2 == null || (smartRefreshLayout = binding2.rflSignTask) == null) {
            return;
        }
        smartRefreshLayout.A(new oh1() { // from class: ec2
            @Override // defpackage.oh1
            public final void a(dw1 dw1Var) {
                fc2.l0(smartRefreshLayout, this, dw1Var);
            }
        });
    }

    public static final void l0(SmartRefreshLayout smartRefreshLayout, fc2 fc2Var, dw1 dw1Var) {
        rt0.f(smartRefreshLayout, n72.a("DwDeT45hQntbGM8=\n", "K3S2Jv0+Iws=\n"));
        rt0.f(fc2Var, n72.a("HmZOpTyz\n", "ag4n1hiDhzI=\n"));
        rt0.f(dw1Var, n72.a("Noo=\n", "X/48x+ZY50Y=\n"));
        smartRefreshLayout.j();
        fc2Var.s = true;
        fc2Var.e0();
    }

    public static final /* synthetic */ FragmentTaskBinding q(fc2 fc2Var) {
        return fc2Var.getBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0() {
        if (this.w == null) {
            Context contextRequireContext = requireContext();
            rt0.e(contextRequireContext, n72.a("p75pmEajhZC6tWyIV6XI/fv1MQ==\n", "1dsY7S/R4NM=\n"));
            ii0 ii0Var = new ii0(contextRequireContext);
            this.w = ii0Var;
            ii0Var.setCancelable(false);
            Dialog dialog = this.w;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object A0(defpackage.fx r11) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r11 instanceof fc2.w
            if (r0 == 0) goto L13
            r0 = r11
            fc2$w r0 = (fc2.w) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            fc2$w r0 = new fc2$w
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.b
            java.lang.Object r7 = defpackage.st0.c()
            int r1 = r0.d
            r8 = 3
            r9 = 2
            r2 = 1
            if (r1 == 0) goto L4f
            if (r1 == r2) goto L46
            if (r1 == r9) goto L3e
            if (r1 != r8) goto L30
            defpackage.oy1.b(r11)
            goto L9c
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "Co3RrSLKpO5Ontiyd9Ou6UmO2KdtzK7uToXTt23VrulJm9S1ap6ooRuDyLVr0K4=\n"
            java.lang.String r1 = "aey9wQK+y84=\n"
            java.lang.String r0 = defpackage.n72.a(r0, r1)
            r11.<init>(r0)
            throw r11
        L3e:
            java.lang.Object r1 = r0.a
            fc2 r1 = (defpackage.fc2) r1
            defpackage.oy1.b(r11)
            goto L8c
        L46:
            java.lang.Object r1 = r0.a
            fc2 r1 = (defpackage.fc2) r1
            defpackage.oy1.b(r11)
            r11 = r1
            goto L6c
        L4f:
            defpackage.oy1.b(r11)
            com.cofbro.hymvvmutils.base.BaseViewModel r11 = r10.getViewModel()
            r1 = r11
            com.cofbro.qian.wrapper.task.TaskViewModel r1 = (com.cofbro.qian.wrapper.task.TaskViewModel) r1
            java.lang.String r11 = r10.r
            r3 = 0
            r5 = 2
            r6 = 0
            r0.a = r10
            r0.d = r2
            r2 = r11
            r4 = r0
            java.lang.Object r11 = com.cofbro.qian.wrapper.task.TaskViewModel.preSign$default(r1, r2, r3, r4, r5, r6)
            if (r11 != r7) goto L6b
            return r7
        L6b:
            r11 = r10
        L6c:
            com.cofbro.hymvvmutils.base.BaseViewModel r1 = r11.getViewModel()
            com.cofbro.qian.wrapper.task.TaskViewModel r1 = (com.cofbro.qian.wrapper.task.TaskViewModel) r1
            di2 r2 = defpackage.di2.a
            java.lang.String r3 = r11.i
            java.lang.String r4 = r11.j
            java.lang.String r2 = r2.a(r3, r4)
            r3 = 0
            r5 = 2
            r6 = 0
            r0.a = r11
            r0.d = r9
            r4 = r0
            java.lang.Object r1 = com.cofbro.qian.wrapper.task.TaskViewModel.request$default(r1, r2, r3, r4, r5, r6)
            if (r1 != r7) goto L8b
            return r7
        L8b:
            r1 = r11
        L8c:
            java.lang.String r11 = r1.i
            java.lang.String r2 = r1.j
            r3 = 0
            r0.a = r3
            r0.d = r8
            java.lang.Object r11 = r1.B0(r11, r2, r0)
            if (r11 != r7) goto L9c
            return r7
        L9c:
            pi2 r11 = defpackage.pi2.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.A0(fx):java.lang.Object");
    }

    public final Object B0(String str, String str2, fx fxVar) {
        Object objSign;
        WrapperActivity wrapperActivity = this.u;
        return (wrapperActivity == null || (objSign = getViewModel().sign(di2.a.r(wrapperActivity.I(), wrapperActivity.H(), str, str2), fxVar)) != ut0.c()) ? pi2.a : objSign;
    }

    public final void D0(String str, String str2, String str3) throws IOException {
        String strF0;
        if (this.g) {
            if (str2.length() == 0) {
                strF0 = (String) hh.a.d().get(n72.a("Yy+C\n", "FkbmQkXcVSc=\n"));
                if (strF0 == null) {
                    strF0 = "";
                }
            } else {
                strF0 = f0(str2);
            }
            rt0.c(strF0);
            boolean z = a82.G(str, n72.a("qpYAXqDh\n", "TB6Quyp+mAA=\n"), false, 2, null) || a82.G(str, n72.a("ntIfgKnS1w==\n", "7ad848yhpN4=\n"), false, 2, null);
            if (!z) {
                this.a = true;
            }
            s0(strF0, z, str3);
        }
    }

    public final void F0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new x(str, null), 2, null);
    }

    public final void H0(String str, String str2) {
        h0();
        Intent intent = new Intent(requireActivity(), (Class<?>) MapActivity.class);
        intent.putExtra(n72.a("vkLP\n", "3yurhu44/Sk=\n"), str);
        intent.putExtra(n72.a("8WWvr+Y1\n", "gRfK+pRZIYg=\n"), str2);
        String strA = n72.a("dR9siNDtBH17FQ==\n", "FnAZ+qOIShw=\n");
        WrapperActivity wrapperActivity = this.u;
        intent.putExtra(strA, wrapperActivity != null ? wrapperActivity.J() : null);
        String strA2 = n72.a("EPwjtcKOXB8=\n", "c5NWx7HrFXs=\n");
        WrapperActivity wrapperActivity2 = this.u;
        intent.putExtra(strA2, wrapperActivity2 != null ? wrapperActivity2.I() : null);
        String strA3 = n72.a("PWZKdjfttw==\n", "XgorBUSk0zI=\n");
        WrapperActivity wrapperActivity3 = this.u;
        intent.putExtra(strA3, wrapperActivity3 != null ? wrapperActivity3.H() : null);
        String strA4 = n72.a("tS4N\n", "1l5k/iz9458=\n");
        WrapperActivity wrapperActivity4 = this.u;
        intent.putExtra(strA4, wrapperActivity4 != null ? wrapperActivity4.K() : null);
        startActivity(intent);
    }

    public final void I0(String str) {
        h0();
        Intent intent = new Intent(requireActivity(), (Class<?>) PhotoSignActivity.class);
        intent.putExtra(n72.a("rEFR\n", "zSg15jRFnvE=\n"), str);
        String strA = n72.a("RMkPl2nfmQtKww==\n", "J6Z65Rq612o=\n");
        WrapperActivity wrapperActivity = this.u;
        intent.putExtra(strA, wrapperActivity != null ? wrapperActivity.J() : null);
        String strA2 = n72.a("2gnihgB1jg==\n", "uWWD9XM86pc=\n");
        WrapperActivity wrapperActivity2 = this.u;
        intent.putExtra(strA2, wrapperActivity2 != null ? wrapperActivity2.H() : null);
        startActivity(intent);
    }

    public final void J0() {
        h0();
        startActivityForResult(new Intent(requireActivity(), (Class<?>) ScanActivity.class), this.t);
    }

    public final Object g0(String str, String str2, String str3, fx fxVar) {
        Object signCode = getViewModel().getSignCode(di2.a.u(str, str2, str3), fxVar);
        return signCode == ut0.c() ? signCode : pi2.a;
    }

    public final ku0 m0() throws NumberFormatException {
        String strG;
        t1 t1Var = t1.a;
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("lZm1rfTFjceIkrC95cPAqsnS7Q==\n", "5/zE2J236IQ=\n"));
        su0 su0VarF = t1.f(t1Var, contextRequireContext, null, 2, null);
        Context contextRequireContext2 = requireContext();
        rt0.e(contextRequireContext2, n72.a("DklIr/rz+OkTQk2/6/W1hFICEA==\n", "fCw52pOBnao=\n"));
        su0 su0VarE = t1Var.e(contextRequireContext2, n72.a("OqqVQg0LSUUwopQ=\n", "WcX6KWRuFjY=\n"));
        ku0 ku0VarD = bb0.d(su0VarF, n72.a("1fhfwgA=\n", "oIs6sHPmJ+w=\n"));
        for (Object obj : bb0.d(su0VarE, n72.a("4ZuMDeo=\n", "lOjpf5lZEpk=\n"))) {
            su0 su0Var = obj instanceof su0 ? (su0) obj : null;
            if (System.currentTimeMillis() - ((su0Var == null || (strG = bb0.g(su0Var, n72.a("//MZxg==\n", "i5p0oxSXiWo=\n"), null, 2, null)) == null) ? 0L : Long.parseLong(strG)) <= 86400000) {
                ku0VarD.add(obj);
            }
        }
        return ku0VarD;
    }

    public final void n0(Function0 function0) {
        x3 x3Var = x3.a;
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("gUV/Fnh3YImcTnoGaXEt5N0OJw==\n", "8yAOYxEFBco=\n"));
        x3Var.b(contextRequireContext, new g(function0), h.a);
    }

    public final List o0() throws NumberFormatException {
        String strH;
        String strI;
        ku0 ku0VarM0 = m0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : ku0VarM0) {
            rt0.d(obj, n72.a("9n6BfqL1Q3H2ZJky4PMCfPl4mTL2+QJx92XAfPf6Tj/scp13ovVNcrZqgXvg90B+tm2MYfb8UXD2\nJadBzdhtffJujmY=\n", "mAvtEoKWIh8=\n"));
            xb2 xb2Var = new xb2((su0) obj);
            xb2Var.i(this.i);
            xb2Var.n(this.r);
            WrapperActivity wrapperActivity = this.u;
            String str = "";
            if (wrapperActivity == null || (strH = wrapperActivity.H()) == null) {
                strH = "";
            }
            xb2Var.j(strH);
            WrapperActivity wrapperActivity2 = this.u;
            if (wrapperActivity2 != null && (strI = wrapperActivity2.I()) != null) {
                str = strI;
            }
            xb2Var.l(str);
            xb2Var.k(this.j);
            xb2Var.m(this.e);
            xb2Var.o(this.f);
            arrayList.add(xb2Var);
        }
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra(n72.a("tf8isQtT\n", "x5pRxGcnTJ0=\n")) : null;
            y0();
            String strX0 = stringExtra != null ? a82.x0(stringExtra, n72.a("WQOG\n", "MGe7at8zbEY=\n"), null, 2, null) : null;
            this.f = strX0 == null ? "" : strX0;
            eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new i(strX0, null), 2, null);
        }
    }

    @Override // com.cofbro.hymvvmutils.base.BaseFragment
    public void onAllViewCreated(Bundle bundle) {
        i0();
        j0();
        k0();
        e0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() throws IOException {
        a42 a42Var = a42.a;
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("+2pIWnhCz2TmYU1KaUSCCachEA==\n", "iQ85LxEwqic=\n"));
        a42Var.g(contextRequireContext);
        super.onStop();
    }

    public final Object p0(fx fxVar) {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new j(null), 2, null);
        return pi2.a;
    }

    public final void q0(String str, String str2, String str3) {
        String str4 = (String) hh.a.d().get(n72.a("qpcH\n", "3/5jHVQYrvc=\n"));
        if (str4 == null) {
            str4 = "";
        }
        getViewModel().queryActiveTaskList(di2.a.b(str, str2, str4, str3));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a8, code lost:
    
        if (r12.equals(defpackage.n72.a("eA==\n", "Td9WLjN8oNc=\n")) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dd, code lost:
    
        if (r12.equals(defpackage.n72.a("Og==\n", "CYYdYdQGEMU=\n")) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
    
        r11 = defpackage.q40.c();
        r1 = new fc2.m(r10, r12, null);
        r0.d = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f0, code lost:
    
        if (defpackage.cg.e(r11, r1, r0) != r7) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f2, code lost:
    
        return r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0181 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r0(defpackage.su0 r11, defpackage.fx r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.r0(su0, fx):java.lang.Object");
    }

    public final void s0(String str, boolean z, String str2) throws IOException {
        String strJ;
        String str3;
        String str4;
        WrapperActivity wrapperActivity = this.u;
        if (wrapperActivity == null || (strJ = wrapperActivity.J()) == null) {
            strJ = "";
        }
        if (z) {
            str3 = "qUYhX6PO\n";
            str4 = "T86xuilRRmg=\n";
        } else {
            str3 = "3xBX/uP+\n";
            str4 = "OrTmFldbYR8=\n";
        }
        String strA = n72.a(str3, str4);
        if (str2.length() > 0) {
            str = str + n72.a("/fHd3A==\n", "3dz99BMydRQ=\n") + str2 + ')';
        }
        a42 a42Var = a42.a;
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("htbzssBOfz+b3fai0UgyUtqdqw==\n", "9LOCx6k8Gnw=\n"));
        a42Var.f(contextRequireContext, str, strJ, strA);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t0(java.lang.String r11, defpackage.fx r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof fc2.o
            if (r0 == 0) goto L13
            r0 = r12
            fc2$o r0 = (fc2.o) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            fc2$o r0 = new fc2$o
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.b
            java.lang.Object r1 = defpackage.st0.c()
            int r2 = r0.d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L30
            java.lang.Object r11 = r0.a
            xi0 r11 = (defpackage.xi0) r11
            defpackage.oy1.b(r12)
            goto L7d
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "srGLYkP/zYv2ooJ9FubHjPGygmgM+ceL9rmJeAzgx4zxp456C6vBxKO/knoK5cc=\n"
            java.lang.String r0 = "0dDnDmOLoqs=\n"
            java.lang.String r12 = defpackage.n72.a(r12, r0)
            r11.<init>(r12)
            throw r11
        L3e:
            java.lang.Object r11 = r0.a
            xi0 r11 = (defpackage.xi0) r11
            defpackage.oy1.b(r12)
            goto L93
        L46:
            defpackage.oy1.b(r12)
            xi0 r12 = r10.m
            if (r12 == 0) goto L96
            java.lang.String r2 = "oXgbkxblIw==\n"
            java.lang.String r5 = "0g148HOWUOk=\n"
            java.lang.String r2 = defpackage.n72.a(r2, r5)
            r5 = 0
            r6 = 0
            boolean r2 = defpackage.q72.G(r11, r2, r5, r3, r6)
            r7 = 500(0x1f4, double:2.47E-321)
            if (r2 != 0) goto L84
            java.lang.String r2 = "YL7I9zXh\n"
            java.lang.String r9 = "hjZYEr9+gl4=\n"
            java.lang.String r2 = defpackage.n72.a(r2, r9)
            boolean r11 = defpackage.q72.G(r11, r2, r5, r3, r6)
            if (r11 == 0) goto L6e
            goto L84
        L6e:
            r12.d(r5)
            r0.a = r12
            r0.d = r3
            java.lang.Object r11 = defpackage.y10.a(r7, r0)
            if (r11 != r1) goto L7c
            return r1
        L7c:
            r11 = r12
        L7d:
            r11.a()
            r11.c(r4)
            goto L96
        L84:
            r12.d(r4)
            r0.a = r12
            r0.d = r4
            java.lang.Object r11 = defpackage.y10.a(r7, r0)
            if (r11 != r1) goto L92
            return r1
        L92:
            r11 = r12
        L93:
            r11.dismiss()
        L96:
            pi2 r11 = defpackage.pi2.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.t0(java.lang.String, fx):java.lang.Object");
    }

    public final Object u0(String str, fx fxVar) throws Throwable {
        h0();
        ik2.c(str);
        AlertDialog alertDialog = this.n;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        Object objT0 = t0(str, fxVar);
        return objT0 == ut0.c() ? objT0 : pi2.a;
    }

    public final Object v0(String str, String str2, fx fxVar) {
        d42 d42Var = new d42();
        d42Var.q(new q(d42Var, this, str));
        d42Var.r(new r(str2, this, str, d42Var));
        d42Var.show(requireActivity().getSupportFragmentManager(), n72.a("85S0G+dXIATmj7IS3ks+FQ==\n", "oP3TdbMuUGE=\n"));
        return pi2.a;
    }

    public final void w0(String str) {
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("kwPoaUhJNSWOCO15WU94SM9IsA==\n", "4WaZHCE7UGY=\n"));
        gt gtVar = new gt(contextRequireContext);
        gtVar.setCancelable(false);
        gtVar.k(new s(str));
        gtVar.j(new t(gtVar));
        gtVar.show();
        this.n = gtVar;
    }

    public final void x0(String str) {
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("XvYlZRjUAd9D/SB1CdJMsgK9fQ==\n", "LJNUEHGmZJw=\n"));
        xi0 xi0Var = new xi0(contextRequireContext);
        xi0Var.show();
        xi0Var.b(new u(xi0Var, this, str));
        this.m = xi0Var;
    }

    public final void z0(su0 su0Var) {
        String strG = bb0.g(su0Var, n72.a("J+c=\n", "ToO8rDcoI4g=\n"), null, 2, null);
        this.p = strG;
        String strG2 = bb0.g(su0Var, n72.a("qG8MvT+Q4HC5aQ==\n", "yQx41En1tAk=\n"), null, 2, null);
        this.r = bb0.g(su0Var, n72.a("mp67\n", "7+zXcUdWtn8=\n"), null, 2, null);
        if (rt0.a(bb0.g(su0Var, n72.a("L0bAygQV\n", "XDKhvnFmnQE=\n"), null, 2, null), n72.a("Dg==\n", "PDOZfgsCiXs=\n"))) {
            h0();
            af2.g(n72.a("P3ngsbcQc0xqM+XH2T0J\n", "2NReVD+glvs=\n"));
        } else {
            y0();
            if (rt0.a(strG2, n72.a("Dw==\n", "PbXD/+te93k=\n"))) {
                eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new v(strG, null), 2, null);
            }
        }
    }
}
