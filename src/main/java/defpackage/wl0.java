package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.hymvvmutils.base.BaseFragment;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.hymvvmutils.base.DataState;
import com.cofbro.qian.databinding.FragmentHomeBinding;
import com.cofbro.qian.home.HomeViewModel;
import com.cofbro.qian.wrapper.WrapperActivity;
import com.facebook.imageutils.JfifUtil;
import defpackage.ky;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class wl0 extends BaseFragment<HomeViewModel, FragmentHomeBinding> {
    public ValueAnimator a;
    public int b;
    public int c;
    public ky d;
    public su0 e;

    public static final class a extends u01 implements Function1 {

        /* renamed from: wl0$a$a, reason: collision with other inner class name */
        public static final class C0114a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ wl0 c;

            /* renamed from: wl0$a$a$a, reason: collision with other inner class name */
            public static final class C0115a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ wl0 c;

                /* renamed from: wl0$a$a$a$a, reason: collision with other inner class name */
                public static final class C0116a implements ky.a {
                    public final /* synthetic */ wl0 a;

                    public C0116a(wl0 wl0Var) {
                        this.a = wl0Var;
                    }

                    @Override // ky.a
                    public void a(String str, String str2, String str3, String str4) {
                        rt0.f(str, n72.a("J9uASFWZJa4=\n", "RLT1Oib8bMo=\n"));
                        rt0.f(str2, n72.a("3Kj3pmo66Q==\n", "v8SW1RlzjeM=\n"));
                        rt0.f(str3, n72.a("gCcU\n", "41d9TI0Xxzg=\n"));
                        rt0.f(str4, n72.a("qIBDJLyGasamig==\n", "y+82Vs/jJKc=\n"));
                        this.a.R(str, str2, str3, str4);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0115a(String str, wl0 wl0Var, fx fxVar) {
                    super(2, fxVar);
                    this.b = str;
                    this.c = wl0Var;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0115a(this.b, this.c, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0115a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("vhaCHY2n2Ev6BYsC2L7STP0VixfCodJL+h6AB8K40kz9AIcFxfPUBK8YmwXEvdI=\n", "3Xfuca3Tt2s=\n"));
                    }
                    oy1.b(obj);
                    su0 su0VarI = bb0.i(this.b);
                    ky kyVar = this.c.d;
                    if (kyVar != null) {
                        kyVar.h(su0VarI);
                    }
                    this.c.e = su0VarI;
                    FragmentHomeBinding fragmentHomeBindingR = wl0.r(this.c);
                    RecyclerView recyclerView = fragmentHomeBindingR != null ? fragmentHomeBindingR.rvCourseList : null;
                    if (recyclerView != null) {
                        recyclerView.setAdapter(this.c.d);
                    }
                    FragmentHomeBinding fragmentHomeBindingR2 = wl0.r(this.c);
                    RecyclerView recyclerView2 = fragmentHomeBindingR2 != null ? fragmentHomeBindingR2.rvCourseList : null;
                    if (recyclerView2 != null) {
                        recyclerView2.setLayoutManager(new LinearLayoutManager(this.c.requireContext(), 1, false));
                    }
                    ky kyVar2 = this.c.d;
                    if (kyVar2 != null) {
                        kyVar2.i(new C0116a(this.c));
                    }
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0114a(BaseResponse baseResponse, wl0 wl0Var, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = wl0Var;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C0114a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C0114a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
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
                    w50 w50Var = w50.a;
                    Context contextRequireContext = this.c.requireContext();
                    rt0.e(contextRequireContext, n72.a("G36d95AOJMUGdZjngQhpqEc1xQ==\n", "aRvsgvl8QYY=\n"));
                    w50Var.e(contextRequireContext, n72.a("dpyJYKTMRKxwrIBkj8c=\n", "HvPkBfumN8M=\n"), strString);
                    a71 a71VarC = q40.c();
                    C0115a c0115a = new C0115a(strString, this.c, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0115a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("ZsNa4eYF/FEi0FP+sxz2ViXAU+upA/ZRIstY+6ka9lYl1V/5rlHwHnfNQ/mvH/Y=\n", "BaI2jcZxk3E=\n"));
                    }
                    oy1.b(obj);
                }
                return pi2.a;
            }
        }

        public a() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(wl0.this), q40.b(), null, new C0114a(baseResponse, wl0.this, null), 2, null);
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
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
                ResponseBody responseBodyBody;
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("jr2r6J77+drKrqL3y+Lz3c2+ouLR/fPayrWp8tHk893Nq67w1q/1lZ+zsvDX4fM=\n", "7dzHhL6Plvo=\n"));
                }
                oy1.b(obj);
                Response response = (Response) this.b.getData();
                String strString = (response == null || (responseBodyBody = response.body()) == null) ? null : responseBodyBody.string();
                n72.a("UHuFKVnBbmxrc5g+\n", "HRrsRxiiGgU=\n");
                StringBuilder sb = new StringBuilder();
                sb.append(n72.a("ezBQRPrlggxgKFxCj6c=\n", "El45MLWH8Wk=\n"));
                sb.append(strString);
                return pi2.a;
            }
        }

        public b() {
            super(1);
        }

        public final void a(BaseResponse baseResponse) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(wl0.this), q40.b(), null, new a(baseResponse, null), 2, null);
            af2.g(n72.a("ru4l6h0v04fZphGQtA==\n", "SUObD5WfNQ8=\n"));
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

            /* renamed from: wl0$c$a$a, reason: collision with other inner class name */
            public static final class C0117a extends fa2 implements Function2 {
                public int a;
                public final /* synthetic */ String b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0117a(String str, fx fxVar) {
                    super(2, fxVar);
                    this.b = str;
                }

                @Override // defpackage.fc
                public final fx create(Object obj, fx fxVar) {
                    return new C0117a(this.b, fxVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ey eyVar, fx fxVar) {
                    return ((C0117a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
                }

                @Override // defpackage.fc
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ut0.c();
                    if (this.a != 0) {
                        throw new IllegalStateException(n72.a("m/t8bcMjhj7f6HVyljqMOdj4dWeMJYw+3/N+d4w8jDnY7Xl1i3eKcYr1ZXWKOYw=\n", "+JoQAeNX6R4=\n"));
                    }
                    oy1.b(obj);
                    hh.a.d().put(n72.a("+zYHL3laUSU=\n", "jkViXRc7PEA=\n"), mm0.a.h(this.b));
                    return pi2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseResponse baseResponse, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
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
                    C0117a c0117a = new C0117a(strString, null);
                    this.a = 1;
                    if (cg.e(a71VarC, c0117a, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("cgxKESmHNfM2H0MOfJ4/9DEPQxtmgT/zNgRIC2aYP/QxGk8JYdM5vGMCUwlgnT8=\n", "EW0mfQnzWtM=\n"));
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
            eg.b(LifecycleOwnerKt.getLifecycleScope(wl0.this), q40.b(), null, new a(baseResponse, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class d extends RecyclerView.o {
        public final /* synthetic */ RecyclerView b;

        public d(RecyclerView recyclerView) {
            this.b = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            ConstraintLayout constraintLayout;
            rt0.f(rect, n72.a("q85Ui9cLrQ==\n", "xLsg2bJo2WA=\n"));
            rt0.f(view, n72.a("LCSkCQ==\n", "Wk3BfgFNMnQ=\n"));
            rt0.f(recyclerView, n72.a("Bce6NsuX\n", "dabIU6Xjxv8=\n"));
            rt0.f(a0Var, n72.a("RMp/Ct4=\n", "N74efrvhDhA=\n"));
            Context contextRequireContext = wl0.this.requireContext();
            rt0.e(contextRequireContext, n72.a("hRmxn6igFOiYErSPuaZZhdlS6Q==\n", "93zA6sHScas=\n"));
            int iA = e60.a(contextRequireContext, 15);
            FragmentHomeBinding fragmentHomeBindingR = wl0.r(wl0.this);
            int height = (fragmentHomeBindingR == null || (constraintLayout = fragmentHomeBindingR.appToolBar) == null) ? 0 : constraintLayout.getHeight();
            RecyclerView.p layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && layoutManager.getPosition(view) == 0) {
                Context contextRequireContext2 = wl0.this.requireContext();
                rt0.e(contextRequireContext2, n72.a("HptedjhxorQDkFtmKXfv2ULQBg==\n", "bP4vA1EDx/c=\n"));
                rect.set(iA, height + e60.a(contextRequireContext2, 5), iA, iA);
                return;
            }
            RecyclerView.p layoutManager2 = recyclerView.getLayoutManager();
            if (!rt0.a(layoutManager2 != null ? Integer.valueOf(layoutManager2.getPosition(view)) : null, this.b.getAdapter() != null ? Integer.valueOf(r6.getItemCount() - 1) : null)) {
                rect.set(iA, 0, iA, iA);
                return;
            }
            Context contextRequireContext3 = wl0.this.requireContext();
            rt0.e(contextRequireContext3, n72.a("JTstCjnlGN44MCgaKONVs3lwdQ==\n", "V15cf1CXfZ0=\n"));
            rect.set(iA, 0, iA, e60.a(contextRequireContext3, 80));
        }
    }

    public static final class e extends RecyclerView.u {
        public final /* synthetic */ RecyclerView a;
        public final /* synthetic */ wl0 b;

        public e(RecyclerView recyclerView, wl0 wl0Var) {
            this.a = recyclerView;
            this.b = wl0Var;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            ConstraintLayout constraintLayout;
            Drawable background;
            rt0.f(recyclerView, n72.a("r/J+sSoBn+6L/ni/\n", "3ZcdyElt+pw=\n"));
            int iComputeVerticalScrollOffset = this.a.computeVerticalScrollOffset();
            wl0 wl0Var = this.b;
            if (iComputeVerticalScrollOffset > wl0Var.c) {
                wl0Var.Q(JfifUtil.MARKER_FIRST_BYTE);
                return;
            }
            wl0Var.b = iComputeVerticalScrollOffset;
            this.b.Q((int) ((r3.b / this.b.c) * JfifUtil.MARKER_FIRST_BYTE));
            n72.a("T0NRz5tqEtB0S0zY\n", "AiI4odoJZrk=\n");
            StringBuilder sb = new StringBuilder();
            sb.append(n72.a("EicJ17TxnOYlPEGY\n", "YUR7uNid+YI=\n"));
            sb.append(this.b.b);
            sb.append(n72.a("2XjalsBY\n", "9Vi+7vp4L9I=\n"));
            sb.append(i);
            sb.append(n72.a("JE1igB4pNCQo\n", "CG0D7G5BVR4=\n"));
            FragmentHomeBinding fragmentHomeBindingR = wl0.r(this.b);
            sb.append((fragmentHomeBindingR == null || (constraintLayout = fragmentHomeBindingR.appToolBar) == null || (background = constraintLayout.getBackground()) == null) ? null : Integer.valueOf(background.getAlpha()));
        }
    }

    public static final class f extends RecyclerView.s {
        public f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public boolean a(int i, int i2) {
            ConstraintLayout constraintLayout;
            n72.a("gnNus91MFdi5e3Ok\n", "zxIH3ZwvYbE=\n");
            StringBuilder sb = new StringBuilder();
            sb.append(n72.a("+sH+CY87HD+1\n", "la+4ZeZVewU=\n"));
            sb.append(i2);
            if (i2 < 1200) {
                return false;
            }
            FragmentHomeBinding fragmentHomeBindingR = wl0.r(wl0.this);
            Drawable background = (fragmentHomeBindingR == null || (constraintLayout = fragmentHomeBindingR.appToolBar) == null) ? null : constraintLayout.getBackground();
            if (background == null) {
                return false;
            }
            background.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
            return false;
        }
    }

    public static final class g extends u01 implements Function0 {
        public final /* synthetic */ EditText b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EditText editText) {
            super(0);
            this.b = editText;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m240invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m240invoke() {
            ky kyVar = wl0.this.d;
            if (kyVar != null) {
                kyVar.e(this.b.getText().toString());
            }
        }
    }

    public static final class h extends u01 implements Function0 {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m241invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m241invoke() {
            ky kyVar = wl0.this.d;
            if (kyVar != null) {
                kyVar.e(null);
            }
        }
    }

    public static final class i extends fa2 implements Function2 {
        public int a;

        public i(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return wl0.this.new i(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((i) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("CDftU/eMoV1MJORMopWrWks05Fm4iqtdTD/vSbiTq1pLIehLv9itEhk59Eu+lqs=\n", "a1aBP9f4zn0=\n"));
            }
            oy1.b(obj);
            w50 w50Var = w50.a;
            Context contextRequireContext = wl0.this.requireContext();
            rt0.e(contextRequireContext, n72.a("WoEJ8QIbAJRHigzhEx1N+QbKUQ==\n", "KOR4hGtpZdc=\n"));
            String strA = w50Var.a(contextRequireContext, n72.a("gxeLkULeSciFJ4KVadU=\n", "63jm9B20Oqc=\n"));
            hh hhVar = hh.a;
            String strA2 = (String) hhVar.d().get(n72.a("F9uMdfgxvf4Q1g==\n", "cbL+Boxu0ZE=\n"));
            if (strA2 == null) {
                strA2 = n72.a("GK1GApFi\n", "bcMqbfAG8NA=\n");
            }
            if (strA.length() == 0 || rt0.a(strA2, n72.a("/IyfcURj\n", "ieLzHiUHTFE=\n"))) {
                wl0.this.C();
                hhVar.d().put(n72.a("LFBkAlVO1OArXQ==\n", "SjkWcSERuI8=\n"), n72.a("41zAJSlh\n", "jzOhQUwFwzg=\n"));
                return pi2.a;
            }
            Response responseBuild = new Response.Builder().request(pd1.b(pd1.a, di2.a.c(), null, 2, null)).header(n72.a("ixWltLI=\n", "+XDD0cBOpZk=\n"), "").protocol(Protocol.HTTP_1_1).body(ResponseBody.Companion.create(MediaType.Companion.parse(n72.a("VDzviks8H4pcI/HJSCwRkA==\n", "NUyf5iJffv4=\n")), strA)).code(200).message(n72.a("GRI=\n", "VlmBrkaeFGg=\n")).build();
            BaseResponse<Response> baseResponse = new BaseResponse<>(0, null, null, null, null, 31, null);
            baseResponse.setData(responseBuild);
            baseResponse.setDataState(DataState.STATE_INITIALIZE);
            wl0.v(wl0.this).getLoadCourseListLiveData().postValue(baseResponse);
            return pi2.a;
        }
    }

    public static final class j implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public j(Function1 function1) {
            rt0.f(function1, n72.a("ZQ16Y4Eecv4=\n", "A3gUAPV3HZA=\n"));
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        getViewModel().loadCourseList(di2.a.c());
    }

    private final void E() {
        getViewModel().getLoadCourseListLiveData().observe(this, new j(new a()));
        getViewModel().getSignLiveData().observe(this, new j(new b()));
        getViewModel().getUserInfoLiveData().observe(this, new j(new c()));
    }

    private final void F() {
        EditText editText;
        TextView textView;
        ImageView imageView;
        RecyclerView recyclerView;
        D();
        this.d = new ky();
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("+R2E14nB7xvkFoHHmMeidqVW3A==\n", "i3j1ouCzilg=\n"));
        this.c = e60.a(contextRequireContext, 76);
        FragmentHomeBinding binding = getBinding();
        if (binding != null && (recyclerView = binding.rvCourseList) != null) {
            recyclerView.addItemDecoration(new d(recyclerView));
            recyclerView.addOnScrollListener(new e(recyclerView, this));
            recyclerView.setOnFlingListener(new f());
        }
        String str = (String) hh.a.d().get(n72.a("vFll\n", "yTAB4fSqIkw=\n"));
        if (str != null) {
            gx1 gx1Var = new gx1();
            Context contextRequireContext2 = requireContext();
            rt0.e(contextRequireContext2, n72.a("q5fQSDSyWSi2nNVYJbQURffciA==\n", "2fKhPV3APGs=\n"));
            xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(contextRequireContext2, 5)));
            rt0.e(xcVarD0, n72.a("MbktMTtRZ8oo42JxZh4=\n", "RctMX0g3CLg=\n"));
            ww1 ww1VarA = com.bumptech.glide.a.v(this).t(di2.a.i(str)).a((gx1) xcVarD0);
            FragmentHomeBinding binding2 = getBinding();
            rt0.c(binding2);
            ww1VarA.q0(binding2.ivUserAvtar);
        }
        FragmentHomeBinding binding3 = getBinding();
        if (binding3 != null && (imageView = binding3.ivScanBtn) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: sl0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wl0.G(this.a, view);
                }
            });
        }
        FragmentHomeBinding binding4 = getBinding();
        if (binding4 != null && (textView = binding4.tvSearchCancel) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: tl0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wl0.H(this.a, view);
                }
            });
        }
        FragmentHomeBinding binding5 = getBinding();
        if (binding5 == null || (editText = binding5.etCourseSearch) == null) {
            return;
        }
        editText.addTextChangedListener(new b20(editText, 500L, new g(editText), new h()));
    }

    public static final void G(wl0 wl0Var, View view) {
        rt0.f(wl0Var, n72.a("bXqj/lbf\n", "GRLKjXLv43g=\n"));
        wl0Var.K();
    }

    public static final void H(wl0 wl0Var, View view) {
        rt0.f(wl0Var, n72.a("3zNZzR0r\n", "q1swvjkb2pg=\n"));
        wl0Var.L();
    }

    public static final void N(wl0 wl0Var, ValueAnimator valueAnimator) {
        rt0.f(wl0Var, n72.a("yzrkhgOZ\n", "v1KN9Sepg90=\n"));
        rt0.f(valueAnimator, n72.a("/Kg=\n", "ldxVQlhoOYU=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("2yX4CA5hFfjbP+BETGdU9dQj4ERabVT42j65CltuGLbBKeQBDmkb4tk5+kpobhv3wQ==\n", "tVCUZC4CdJY=\n"));
        wl0Var.S(((Float) animatedValue).floatValue());
    }

    public static final void P(wl0 wl0Var, ValueAnimator valueAnimator) {
        rt0.f(wl0Var, n72.a("Ptv5PErr\n", "SrOQT27bwlE=\n"));
        rt0.f(valueAnimator, n72.a("yQg=\n", "oHzFEywt2ME=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("P4lY2DnWcKg/k0CUe9AxpTCPQJRt2jGoPpIZ2mzZfeYlhUTROd5+sj2VWppf2X6nJQ==\n", "Ufw0tBm1EcY=\n"));
        wl0Var.S(((Float) animatedValue).floatValue());
    }

    public static final /* synthetic */ FragmentHomeBinding r(wl0 wl0Var) {
        return wl0Var.getBinding();
    }

    public static final /* synthetic */ HomeViewModel v(wl0 wl0Var) {
        return wl0Var.getViewModel();
    }

    public final void A(boolean z) {
        ConstraintLayout constraintLayout;
        EditText editText;
        Editable text;
        EditText editText2;
        if (z) {
            FragmentHomeBinding binding = getBinding();
            TextView textView = binding != null ? binding.tvSearchCancel : null;
            if (textView != null) {
                textView.setVisibility(0);
            }
            FragmentHomeBinding binding2 = getBinding();
            ImageView imageView = binding2 != null ? binding2.ivScanBtn : null;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            FragmentHomeBinding binding3 = getBinding();
            constraintLayout = binding3 != null ? binding3.csCourseSearchContainer : null;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            FragmentHomeBinding binding4 = getBinding();
            if (binding4 != null && (editText2 = binding4.etCourseSearch) != null) {
                editText2.requestFocus();
            }
            B();
            return;
        }
        FragmentHomeBinding binding5 = getBinding();
        TextView textView2 = binding5 != null ? binding5.tvSearchCancel : null;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        FragmentHomeBinding binding6 = getBinding();
        ImageView imageView2 = binding6 != null ? binding6.ivScanBtn : null;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        FragmentHomeBinding binding7 = getBinding();
        constraintLayout = binding7 != null ? binding7.csCourseSearchContainer : null;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        FragmentHomeBinding binding8 = getBinding();
        if (binding8 == null || (editText = binding8.etCourseSearch) == null || (text = editText.getText()) == null) {
            return;
        }
        text.clear();
    }

    public final void B() {
        FragmentHomeBinding binding = getBinding();
        ConstraintLayout constraintLayout = binding != null ? binding.appToolBar : null;
        FragmentHomeBinding binding2 = getBinding();
        TextView textView = binding2 != null ? binding2.tvSearchCancel : null;
        FragmentHomeBinding binding3 = getBinding();
        ConstraintLayout constraintLayout2 = binding3 != null ? binding3.csCourseSearchContainer : null;
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.o(constraintLayout);
        if ((constraintLayout2 != null ? Integer.valueOf(constraintLayout2.getId()) : null) != null) {
            if ((textView != null ? Integer.valueOf(textView.getId()) : null) != null) {
                int id = constraintLayout2.getId();
                int id2 = textView.getId();
                Context contextRequireContext = requireContext();
                rt0.e(contextRequireContext, n72.a("AUS0OUdBvSkcT7EpVkfwRF0P7A==\n", "cyHFTC4z2Go=\n"));
                bVar.r(id, 7, id2, 6, e60.a(contextRequireContext, 8));
                bVar.i(constraintLayout);
            }
        }
    }

    public final void D() {
        ConstraintLayout constraintLayout;
        FragmentHomeBinding binding = getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (constraintLayout = binding.appToolBar) == null) ? null : constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            Context contextRequireContext = requireContext();
            rt0.e(contextRequireContext, n72.a("++yYZxxipDPm5513DWTpXqenwA==\n", "iYnpEnUQwXA=\n"));
            int iA = ik2.a(contextRequireContext);
            Context contextRequireContext2 = requireContext();
            rt0.e(contextRequireContext2, n72.a("CY4577+1HG4UhTz/rrNRA1XFYQ==\n", "e+tImtbHeS0=\n"));
            layoutParams.height = iA + e60.a(contextRequireContext2, 45);
        }
        FragmentHomeBinding binding2 = getBinding();
        ConstraintLayout constraintLayout2 = binding2 != null ? binding2.appToolBar : null;
        if (constraintLayout2 != null) {
            constraintLayout2.setLayoutParams(layoutParams);
        }
        Q(0);
    }

    public final void I() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new i(null), 2, null);
    }

    public final void J() {
        CharSequence charSequence = (CharSequence) hh.a.d().get(n72.a("pX6ePmd+tFo=\n", "0A37TAkf2T8=\n"));
        if (charSequence == null || charSequence.length() == 0) {
            getViewModel().requestForUserInfo(di2.a.A());
        }
    }

    public final void K() {
        A(true);
        O();
        g01 g01Var = g01.a;
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("lysXZlNNDbGKIBJ2QktA3MtgTw==\n", "5U5mEzo/aPI=\n"));
        FragmentHomeBinding binding = getBinding();
        rt0.c(binding);
        EditText editText = binding.etCourseSearch;
        rt0.e(editText, n72.a("FH6E9vTPG18ib6br4tU=\n", "cQrHmYG9aDo=\n"));
        g01Var.p(contextRequireContext, editText);
    }

    public final void L() {
        A(false);
        M();
        ky kyVar = this.d;
        if (kyVar != null) {
            kyVar.e(null);
        }
        g01 g01Var = g01.a;
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("jF/l8AviYs2RVODgGuQvoNAUvQ==\n", "/jqUhWKQB44=\n"));
        FragmentHomeBinding binding = getBinding();
        rt0.c(binding);
        ConstraintLayout root = binding.getRoot();
        rt0.e(root, n72.a("3xRwdK/Iim2WXyoP\n", "uHEEJsCn/kU=\n"));
        g01Var.e(contextRequireContext, root);
    }

    public final void M() {
        ConstraintLayout constraintLayout;
        if (this.a != null) {
            return;
        }
        FragmentHomeBinding binding = getBinding();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-((binding == null || (constraintLayout = binding.csUserInfoContainer) == null) ? 0.0f : constraintLayout.getWidth()), 0.0f);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vl0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                wl0.N(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void O() {
        ConstraintLayout constraintLayout;
        if (this.a != null) {
            return;
        }
        FragmentHomeBinding binding = getBinding();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -((binding == null || (constraintLayout = binding.csUserInfoContainer) == null) ? 0.0f : constraintLayout.getWidth()));
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ul0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                wl0.P(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void Q(int i2) {
        ConstraintLayout constraintLayout;
        FragmentHomeBinding binding = getBinding();
        Drawable background = (binding == null || (constraintLayout = binding.appToolBar) == null) ? null : constraintLayout.getBackground();
        if (background == null) {
            return;
        }
        background.setAlpha(i2);
    }

    public final void R(String str, String str2, String str3, String str4) {
        Intent intent = new Intent(requireActivity(), (Class<?>) WrapperActivity.class);
        intent.putExtra(n72.a("2EBQ62irO9g=\n", "uy8lmRvOcrw=\n"), str);
        intent.putExtra(n72.a("aeRjxml0UQ==\n", "CogCtRo9NS0=\n"), str2);
        intent.putExtra(n72.a("xdMX\n", "pqN+tqD1eA8=\n"), str3);
        intent.putExtra(n72.a("QLOylSkc3NNOuQ==\n", "I9zH51p5krI=\n"), str4);
        startActivity(intent);
    }

    public final void S(float f2) {
        ConstraintLayout constraintLayout;
        FragmentHomeBinding binding = getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (constraintLayout = binding.csUserInfoContainer) == null) ? null : constraintLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart((int) f2);
        }
        FragmentHomeBinding binding2 = getBinding();
        ConstraintLayout constraintLayout2 = binding2 != null ? binding2.csUserInfoContainer : null;
        if (constraintLayout2 == null) {
            return;
        }
        constraintLayout2.setLayoutParams(marginLayoutParams);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseFragment
    public void onAllViewCreated(Bundle bundle) {
        F();
        E();
        I();
        J();
    }
}
