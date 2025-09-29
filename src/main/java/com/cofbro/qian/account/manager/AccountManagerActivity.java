package com.cofbro.qian.account.manager;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.Editable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.BaseResponse;
import com.cofbro.qian.R;
import com.cofbro.qian.account.manager.AccountManagerActivity;
import com.cofbro.qian.databinding.ActivityAccountmanagerBinding;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.a2;
import defpackage.af2;
import defpackage.bb0;
import defpackage.cn1;
import defpackage.di2;
import defpackage.e60;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fj1;
import defpackage.fx;
import defpackage.gt;
import defpackage.hx;
import defpackage.ii0;
import defpackage.ik2;
import defpackage.ji0;
import defpackage.ki0;
import defpackage.ku0;
import defpackage.n72;
import defpackage.of;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.qe2;
import defpackage.rt0;
import defpackage.su0;
import defpackage.t1;
import defpackage.u01;
import defpackage.ut0;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class AccountManagerActivity extends BaseActivity<AccountManagerViewModel, ActivityAccountmanagerBinding> {
    public BottomSheetBehavior a;
    public ii0 b;
    public a2 c;
    public su0 d;
    public int e;
    public String f = "";
    public String g = "";

    public static final class a extends u01 implements Function1 {

        /* renamed from: com.cofbro.qian.account.manager.AccountManagerActivity$a$a, reason: collision with other inner class name */
        public static final class C0053a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ BaseResponse b;
            public final /* synthetic */ AccountManagerActivity c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0053a(BaseResponse baseResponse, AccountManagerActivity accountManagerActivity, fx fxVar) {
                super(2, fxVar);
                this.b = baseResponse;
                this.c = accountManagerActivity;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new C0053a(this.b, this.c, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((C0053a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ResponseBody responseBodyBody;
                String strString;
                Object objC = ut0.c();
                int i = this.a;
                if (i == 0) {
                    oy1.b(obj);
                    Response response = (Response) this.b.getData();
                    su0 su0VarI = (response == null || (responseBodyBody = response.body()) == null || (strString = responseBodyBody.string()) == null) ? null : bb0.i(strString);
                    Response response2 = (Response) this.b.getData();
                    Headers headers = response2 != null ? response2.headers() : null;
                    if (su0VarI == null || !rt0.a(su0VarI.y(n72.a("rkkB+YG6\n", "3T1gjfTJUOw=\n")), of.a(true))) {
                        this.c.Z();
                        af2.g(n72.a("SOI6pcwpC9Q2szPGpD5stTTPdO/scVHd\n", "oFacQEOe7Vw=\n"));
                    } else {
                        List<String> listValues = headers != null ? headers.values(n72.a("AZQFD93oH1w7lA==\n", "UvFxIp6HcDc=\n")) : null;
                        AccountManagerActivity accountManagerActivity = this.c;
                        this.a = 1;
                        if (accountManagerActivity.m0(listValues, this) == objC) {
                            return objC;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException(n72.a("ENCkgM8GzzJUw62fmh/FNVPTrYqAAMUyVNimmoAZxTVTxqGYh1LDfQHevZiGHMU=\n", "c7HI7O9yoBI=\n"));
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
            eg.b(LifecycleOwnerKt.getLifecycleScope(AccountManagerActivity.this), q40.b(), null, new C0053a(baseResponse, AccountManagerActivity.this, null), 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((BaseResponse) obj);
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function3 {
        public b() {
            super(3);
        }

        public final void a(View view, su0 su0Var, int i) {
            rt0.f(view, n72.a("iZdCNQ==\n", "//4nQm7/1cI=\n"));
            AccountManagerActivity.this.o0(view, su0Var, i);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((View) obj, (su0) obj2, ((Number) obj3).intValue());
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {
        public c() {
            super(1);
        }

        public final void a(su0 su0Var) {
            AccountManagerActivity.this.s0(su0Var);
            AccountManagerActivity.this.k0(su0Var);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((su0) obj);
            return pi2.a;
        }
    }

    public static final class d extends RecyclerView.o {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            rt0.f(rect, n72.a("wVLiaE23FQ==\n", "rieWOijUYZo=\n"));
            rt0.f(view, n72.a("MEhEhg==\n", "RiEh8eUdFzk=\n"));
            rt0.f(recyclerView, n72.a("LR0pM+4n\n", "XXxbVoBTtYk=\n"));
            rt0.f(a0Var, n72.a("ArNtKfo=\n", "cccMXZ9L9vA=\n"));
            int iA = e60.a(AccountManagerActivity.this, 16);
            rect.set(iA, e60.a(AccountManagerActivity.this, 12), iA, 0);
        }
    }

    public static final class e extends fa2 implements Function2 {
        public int a;

        public e(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AccountManagerActivity.this.new e(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((e) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("IXC1Gg7rOsVlY7wFW/IwwmJzvBBB7TDFZXi3AEH0MMJiZrACRr82ijB+rAJH8TA=\n", "QhHZdi6fVeU=\n"));
            }
            oy1.b(obj);
            AccountManagerActivity accountManagerActivity = AccountManagerActivity.this;
            accountManagerActivity.d = t1.f(t1.a, accountManagerActivity, null, 2, null);
            su0 su0Var = AccountManagerActivity.this.d;
            if (su0Var != null) {
                AccountManagerActivity.this.j0(su0Var);
            }
            return pi2.a;
        }
    }

    public static final class f extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ su0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(su0 su0Var, fx fxVar) {
            super(2, fxVar);
            this.c = su0Var;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AccountManagerActivity.this.new f(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((f) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("MDSRvfB84lt0J5iipWXoXHM3mLe/euhbdDyTp79j6FxzIpSluCjuFCE6iKW5Zug=\n", "U1X90dAIjXs=\n"));
            }
            oy1.b(obj);
            a2 a2Var = AccountManagerActivity.this.c;
            if (a2Var != null) {
                a2Var.j(this.c);
            }
            return pi2.a;
        }
    }

    public static final class g implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public g(Function1 function1) {
            rt0.f(function1, n72.a("uXE+9wnToFU=\n", "3wRQlH26zzs=\n"));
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

    public static final class h extends hx {
        public /* synthetic */ Object a;
        public int c;

        public h(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return AccountManagerActivity.this.m0(null, this);
        }
    }

    public static final class i extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ su0 b;
        public final /* synthetic */ AccountManagerActivity c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(su0 su0Var, AccountManagerActivity accountManagerActivity, fx fxVar) {
            super(2, fxVar);
            this.b = su0Var;
            this.c = accountManagerActivity;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return new i(this.b, this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((i) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            a2 a2Var;
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("X7AAAWPWj6EbowkeNs+FphyzCQss0IWhG7gCGyzJhaYcpgUZK4KD7k6+GRkqzIU=\n", "PNFsbUOi4IE=\n"));
            }
            oy1.b(obj);
            if (this.b != null && (a2Var = this.c.c) != null) {
                a2Var.f();
            }
            this.c.l0(this.b);
            return pi2.a;
        }
    }

    public static final class j extends u01 implements Function1 {
        public final /* synthetic */ su0 a;
        public final /* synthetic */ AccountManagerActivity b;
        public final /* synthetic */ int c;
        public final /* synthetic */ gt d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(su0 su0Var, AccountManagerActivity accountManagerActivity, int i, gt gtVar) {
            super(1);
            this.a = su0Var;
            this.b = accountManagerActivity;
            this.c = i;
            this.d = gtVar;
        }

        public final void a(String str) {
            rt0.f(str, n72.a("oU4=\n", "yDoF4bKATyo=\n"));
            su0 su0Var = this.a;
            if (su0Var != null) {
                su0Var.put(n72.a("NhuT8702\n", "RH7+ks9dwyw=\n"), str);
            }
            a2 a2Var = this.b.c;
            if (a2Var != null) {
                a2Var.e(this.c);
            }
            this.d.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class k extends u01 implements Function1 {
        public final /* synthetic */ gt a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(gt gtVar) {
            super(1);
            this.a = gtVar;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("j+I=\n", "5pZqpnU0jiY=\n"));
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class l extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;
        public final /* synthetic */ su0 b;
        public final /* synthetic */ AccountManagerActivity c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(qe2 qe2Var, su0 su0Var, AccountManagerActivity accountManagerActivity) {
            super(1);
            this.a = qe2Var;
            this.b = su0Var;
            this.c = accountManagerActivity;
        }

        public final void a(View view) {
            String strG;
            rt0.f(view, n72.a("7O0=\n", "hZleQcHcY0Q=\n"));
            this.a.dismiss();
            su0 su0Var = this.b;
            if (su0Var == null || (strG = bb0.g(su0Var, n72.a("FvoE\n", "Y5Ng5GjNJTQ=\n"), null, 2, null)) == null) {
                strG = "";
            }
            a2 a2Var = this.c.c;
            if (a2Var != null) {
                a2Var.i(strG);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class m extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(qe2 qe2Var) {
            super(1);
            this.a = qe2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("Yis=\n", "C19GX7Yv2QY=\n"));
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class n extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AccountManagerActivity.this.new n(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((n) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("jfahJZCXG9nJ5ag6xY4R3s71qC/fkRHZyf6jP9+IEd7O4KQ92MMXlpz4uD3ZjRE=\n", "7pfNSbDjdPk=\n"));
            }
            oy1.b(obj);
            t1.h(t1.a, AccountManagerActivity.this, this.c, null, 4, null);
            return pi2.a;
        }
    }

    private final void Y() {
        EditText editText;
        Editable text;
        EditText editText2;
        Editable text2;
        ActivityAccountmanagerBinding binding = getBinding();
        if (binding != null && (editText2 = binding.etUsername) != null && (text2 = editText2.getText()) != null) {
            text2.clear();
        }
        ActivityAccountmanagerBinding binding2 = getBinding();
        if (binding2 == null || (editText = binding2.etPassword) == null || (text = editText.getText()) == null) {
            return;
        }
        text.clear();
    }

    private final void a0() {
        ImageView imageView;
        TextView textView;
        ActivityAccountmanagerBinding binding = getBinding();
        if (binding != null && (textView = binding.tvBinding) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: v1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AccountManagerActivity.c0(this.a, view);
                }
            });
        }
        ActivityAccountmanagerBinding binding2 = getBinding();
        if (binding2 == null || (imageView = binding2.tvBack) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccountManagerActivity.b0(this.a, view);
            }
        });
    }

    public static final void b0(AccountManagerActivity accountManagerActivity, View view) {
        rt0.f(accountManagerActivity, n72.a("+ak2flu2\n", "jcFfDX+GuYw=\n"));
        accountManagerActivity.finish();
    }

    public static final void c0(AccountManagerActivity accountManagerActivity, View view) {
        rt0.f(accountManagerActivity, n72.a("12PCpMyb\n", "owur1+irzqw=\n"));
        accountManagerActivity.W();
    }

    private final void f0() {
        EditText editText;
        NestedScrollView nestedScrollView;
        RecyclerView recyclerView;
        ConstraintLayout constraintLayout;
        e0();
        ActivityAccountmanagerBinding binding = getBinding();
        if (binding != null && (constraintLayout = binding.csContent) != null) {
            int i2 = constraintLayout.getResources().getDisplayMetrics().heightPixels;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = i2;
            constraintLayout.setLayoutParams(layoutParams);
        }
        a2 a2Var = new a2();
        a2Var.l(new b());
        a2Var.k(new c());
        this.c = a2Var;
        j0(this.d);
        ActivityAccountmanagerBinding binding2 = getBinding();
        if (binding2 != null && (recyclerView = binding2.recyclerView) != null) {
            recyclerView.setItemAnimator(new fj1());
            recyclerView.setAdapter(this.c);
            recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
            recyclerView.addItemDecoration(new d());
        }
        ActivityAccountmanagerBinding binding3 = getBinding();
        if (binding3 != null && (nestedScrollView = binding3.bottomSheet) != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(nestedScrollView);
            this.a = bottomSheetBehaviorFrom;
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setFitToContents(false);
                bottomSheetBehaviorFrom.setExpandedOffset(this.e);
                bottomSheetBehaviorFrom.setHalfExpandedRatio(0.5f);
                bottomSheetBehaviorFrom.setHideable(false);
                bottomSheetBehaviorFrom.setDraggable(true);
                bottomSheetBehaviorFrom.setPeekHeight(120);
                bottomSheetBehaviorFrom.setState(5);
            }
        }
        ActivityAccountmanagerBinding binding4 = getBinding();
        if (binding4 == null || (editText = binding4.etUsername) == null) {
            return;
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: u1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                AccountManagerActivity.g0(this.a, view, z);
            }
        });
    }

    public static final void g0(AccountManagerActivity accountManagerActivity, View view, boolean z) {
        BottomSheetBehavior bottomSheetBehavior;
        rt0.f(accountManagerActivity, n72.a("jJ1KVIhf\n", "+PUjJ6xvvi8=\n"));
        if (!z || (bottomSheetBehavior = accountManagerActivity.a) == null) {
            return;
        }
        bottomSheetBehavior.setState(3);
    }

    public static final boolean p0(cn1 cn1Var, AccountManagerActivity accountManagerActivity, su0 su0Var, int i2, MenuItem menuItem) throws Resources.NotFoundException {
        rt0.f(cn1Var, n72.a("XnrikOE=\n", "eheH/pTkzaw=\n"));
        rt0.f(accountManagerActivity, n72.a("YUdzSXrE\n", "FS8aOl70HIM=\n"));
        if (menuItem.getItemId() == R.id.pop_add_remark) {
            cn1Var.a();
            accountManagerActivity.q0(su0Var, i2);
            return true;
        }
        if (menuItem.getItemId() != R.id.pop_delete) {
            return false;
        }
        cn1Var.a();
        accountManagerActivity.r0(su0Var);
        return true;
    }

    public final void W() {
        n0();
        i0();
    }

    public final su0 X(String str, String str2, String str3) {
        su0 su0Var = this.d;
        ku0 ku0VarA = su0Var != null ? su0Var.A(n72.a("jvTJiv8=\n", "+4es+IzfPLM=\n")) : null;
        if (ku0VarA == null) {
            ku0VarA = new ku0();
        }
        for (Object obj : ku0VarA) {
            su0 su0Var2 = obj instanceof su0 ? (su0) obj : null;
            if (rt0.a(su0Var2 != null ? bb0.g(su0Var2, n72.a("9e42\n", "gIdSKqcG1sw=\n"), null, 2, null) : null, str)) {
                return null;
            }
        }
        t1 t1Var = t1.a;
        su0 su0VarC = t1Var.c(this.f, this.g, str, str2, str3);
        this.d = t1.b(t1Var, this, this.d, su0VarC, null, 8, null);
        return su0VarC;
    }

    public final void Z() {
        ii0 ii0Var = this.b;
        if (ii0Var != null) {
            ii0Var.dismiss();
        }
        this.b = null;
    }

    public final void d0() {
        getViewModel().getLoginLiveData().observe(this, new g(new a()));
    }

    public final void e0() {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ActivityAccountmanagerBinding binding = getBinding();
        if (binding != null && (constraintLayout2 = binding.toolbar) != null) {
            this.e = ik2.a(this) + e60.a(this, 50);
            constraintLayout2.getLayoutParams().height = this.e;
        }
        ActivityAccountmanagerBinding binding2 = getBinding();
        if (binding2 == null || (constraintLayout = binding2.content) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = this.e;
            constraintLayout.setLayoutParams(marginLayoutParams);
        }
    }

    public final void h0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new e(null), 2, null);
    }

    public final void i0() {
        EditText editText;
        EditText editText2;
        ActivityAccountmanagerBinding binding = getBinding();
        Editable text = null;
        String strValueOf = String.valueOf((binding == null || (editText2 = binding.etUsername) == null) ? null : editText2.getText());
        ActivityAccountmanagerBinding binding2 = getBinding();
        if (binding2 != null && (editText = binding2.etPassword) != null) {
            text = editText.getText();
        }
        String strValueOf2 = String.valueOf(text);
        if (strValueOf.length() <= 0 || strValueOf2.length() <= 0) {
            return;
        }
        this.f = strValueOf;
        this.g = strValueOf2;
        getViewModel().login(di2.a.p(strValueOf, strValueOf2));
    }

    public final void j0(su0 su0Var) {
        if (su0Var != null) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new f(su0Var, null), 2, null);
        }
    }

    public final void k0(su0 su0Var) {
        LottieAnimationView lottieAnimationView;
        if (su0Var == null) {
            ActivityAccountmanagerBinding binding = getBinding();
            lottieAnimationView = binding != null ? binding.lottieView : null;
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setVisibility(0);
            return;
        }
        Integer numValueOf = Integer.valueOf(bb0.c(su0Var, n72.a("iNtzmg==\n", "+7IJ/wmZ8Ig=\n")));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() == 0) {
            ActivityAccountmanagerBinding binding2 = getBinding();
            lottieAnimationView = binding2 != null ? binding2.lottieView : null;
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setVisibility(0);
            return;
        }
        ActivityAccountmanagerBinding binding3 = getBinding();
        lottieAnimationView = binding3 != null ? binding3.lottieView : null;
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.setVisibility(8);
    }

    public final void l0(su0 su0Var) {
        if (su0Var != null) {
            af2.g(n72.a("pXEuYjcw+RvSLzUYdhae\n", "Qsq/h5mqH5M=\n"));
            Y();
        } else {
            af2.g(n72.a("+4cloTcHsCah1i7cXSz9fq+y\n", "EzODRLiwVZE=\n"));
        }
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m0(java.util.List r14, defpackage.fx r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cofbro.qian.account.manager.AccountManagerActivity.m0(java.util.List, fx):java.lang.Object");
    }

    public final void n0() {
        if (this.b == null) {
            this.b = new ii0(this);
        }
        ii0 ii0Var = this.b;
        if (ii0Var != null) {
            ii0Var.setCancelable(false);
        }
        ii0 ii0Var2 = this.b;
        if (ii0Var2 != null) {
            ii0Var2.show();
        }
    }

    public final void o0(View view, final su0 su0Var, final int i2) {
        final cn1 cn1Var = new cn1(this, view);
        cn1Var.c().inflate(R.menu.pop_menu, cn1Var.b());
        cn1Var.setOnMenuItemClickListener(new cn1.d() { // from class: x1
            @Override // cn1.d
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return AccountManagerActivity.p0(cn1Var, this, su0Var, i2, menuItem);
            }
        });
        t0();
        cn1Var.e();
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        h0();
        f0();
        d0();
        a0();
    }

    public final void q0(su0 su0Var, int i2) throws Resources.NotFoundException {
        gt gtVar = new gt(this);
        gtVar.show();
        gtVar.setCancelable(false);
        String string = gtVar.getContext().getResources().getString(R.string.account_add_remark_hint);
        rt0.e(string, n72.a("coEaC3ix9hNyzEB2Iuo=\n", "FeRuWAzDn30=\n"));
        gtVar.i(string);
        String string2 = gtVar.getContext().getResources().getString(R.string.account_add_remark_title);
        rt0.e(string2, n72.a("A82T4jVb2H0DgMmfbwA=\n", "ZKjnsUEpsRM=\n"));
        gtVar.l(string2);
        String string3 = gtVar.getContext().getResources().getString(R.string.account_add_remark_content);
        rt0.e(string3, n72.a("EINh9rb7n5gQzjuL7KA=\n", "d+YVpcKJ9vY=\n"));
        gtVar.h(string3);
        gtVar.k(new j(su0Var, this, i2, gtVar));
        gtVar.j(new k(gtVar));
    }

    public final void r0(su0 su0Var) {
        qe2 qe2Var = new qe2(this);
        qe2Var.h(new l(qe2Var, su0Var, this));
        qe2Var.g(new m(qe2Var));
        qe2Var.setCancelable(false);
        qe2Var.show();
    }

    public final void s0(su0 su0Var) {
        String strE = su0Var != null ? su0Var.e() : null;
        if (strE == null) {
            strE = "";
        }
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new n(strE, null), 2, null);
    }

    public final void t0() {
        Object systemService = getSystemService(n72.a("Nzzchd9dz84=\n", "QVW+974poLw=\n"));
        rt0.d(systemService, n72.a("FBQD90mLu74UDhu7C436sxsSG7sdh/q+FQ9C9RyEtvAOGB/+SYm0tAgOBv9Hh6n+LAgN6QictaI=\n", "emFvm2no2tA=\n"));
        Vibrator vibrator = (Vibrator) systemService;
        if (vibrator.hasVibrator()) {
            vibrator.vibrate(100L);
        }
    }
}
