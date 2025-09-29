package com.cofbro.qian.record;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.databinding.ActivitySignRecordBinding;
import com.cofbro.qian.record.SignRecordActivity;
import defpackage.a42;
import defpackage.bb0;
import defpackage.e60;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.ik2;
import defpackage.ji0;
import defpackage.ki0;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.su0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.z32;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class SignRecordActivity extends BaseActivity<SignRecordViewModel, ActivitySignRecordBinding> {
    public int a;
    public su0 b;
    public z32 c;

    public static final class a extends fa2 implements Function2 {
        public int a;

        public a(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return SignRecordActivity.this.new a(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("w87L092MC+mH3cLMiJUB7oDNwtmSigHph8bJyZKTAe6A2M7LldgHptLA0suUlgE=\n", "oK+nv/34ZMk=\n"));
            }
            oy1.b(obj);
            SignRecordActivity signRecordActivity = SignRecordActivity.this;
            signRecordActivity.b = a42.a.e(signRecordActivity);
            SignRecordActivity.O(SignRecordActivity.this).notifyData();
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {
        public b() {
            super(1);
        }

        public final void a(su0 su0Var) {
            SignRecordActivity.this.Z();
            z32 z32Var = SignRecordActivity.this.c;
            if (z32Var != null) {
                z32Var.f(SignRecordActivity.this.b);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((su0) obj);
            return pi2.a;
        }
    }

    public static final class c extends RecyclerView.o {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            rt0.f(rect, n72.a("bRBSh3AlGw==\n", "AmUm1RVGb04=\n"));
            rt0.f(view, n72.a("6V0MCQ==\n", "nzRpfv8tzK8=\n"));
            rt0.f(recyclerView, n72.a("Dm2TorC6\n", "fgzhx97Okek=\n"));
            rt0.f(a0Var, n72.a("C+jMRvQ=\n", "eJytMpE/A3g=\n"));
            RecyclerView.p layoutManager = recyclerView.getLayoutManager();
            if (layoutManager == null || layoutManager.getPosition(view) != 0) {
                super.getItemOffsets(rect, view, recyclerView, a0Var);
            } else {
                rect.set(0, SignRecordActivity.this.a, 0, 0);
            }
        }
    }

    public static final class d extends RecyclerView.u {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            rt0.f(recyclerView, n72.a("qfBqVcGZNfuN/Gxb\n", "25UJLKL1UIk=\n"));
            SignRecordActivity.this.R(i2);
        }
    }

    public static final class e implements Observer, ki0 {
        public final /* synthetic */ Function1 a;

        public e(Function1 function1) {
            rt0.f(function1, n72.a("zSu+PJPp/E8=\n", "q17QX+eAkyE=\n"));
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

    public static final /* synthetic */ SignRecordViewModel O(SignRecordActivity signRecordActivity) {
        return signRecordActivity.getViewModel();
    }

    private final void T() {
        TextView textView;
        ImageView imageView;
        ActivitySignRecordBinding binding = getBinding();
        if (binding != null && (imageView = binding.ivBack) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: x32
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SignRecordActivity.U(this.a, view);
                }
            });
        }
        ActivitySignRecordBinding binding2 = getBinding();
        if (binding2 == null || (textView = binding2.tvRecordTip) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: y32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SignRecordActivity.V(this.a, view);
            }
        });
    }

    public static final void U(SignRecordActivity signRecordActivity, View view) {
        rt0.f(signRecordActivity, n72.a("A8vJfemL\n", "d6OgDs27Er4=\n"));
        signRecordActivity.finish();
    }

    public static final void V(SignRecordActivity signRecordActivity, View view) {
        RecyclerView recyclerView;
        rt0.f(signRecordActivity, n72.a("9iwLBqQj\n", "gkRidYATyEQ=\n"));
        ActivitySignRecordBinding binding = signRecordActivity.getBinding();
        if (binding == null || (recyclerView = binding.rvRecord) == null) {
            return;
        }
        recyclerView.smoothScrollToPosition(0);
    }

    private final void W() {
        getViewModel().getLoadLiveData().observe(this, new e(new b()));
    }

    private final void X() {
        ConstraintLayout constraintLayout;
        ActivitySignRecordBinding binding = getBinding();
        if (binding == null || (constraintLayout = binding.toolBar) == null) {
            return;
        }
        this.a = ik2.a(this) + e60.a(this, 50);
        constraintLayout.getLayoutParams().height = this.a;
    }

    private final void Y() {
        RecyclerView recyclerView;
        X();
        ActivitySignRecordBinding binding = getBinding();
        if (binding == null || (recyclerView = binding.rvRecord) == null) {
            return;
        }
        z32 z32Var = new z32();
        this.c = z32Var;
        su0 su0Var = this.b;
        if (su0Var != null) {
            z32Var.f(su0Var);
        }
        recyclerView.setAdapter(this.c);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.addItemDecoration(new c());
        recyclerView.addOnScrollListener(new d());
    }

    public final void R(int i) {
        TextView textView;
        if (i > 0) {
            ActivitySignRecordBinding binding = getBinding();
            textView = binding != null ? binding.tvRecordTip : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        ActivitySignRecordBinding binding2 = getBinding();
        textView = binding2 != null ? binding2.tvRecordTip : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void S() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new a(null), 2, null);
    }

    public final void Z() {
        LottieAnimationView lottieAnimationView;
        su0 su0Var = this.b;
        if (su0Var == null) {
            ActivitySignRecordBinding binding = getBinding();
            lottieAnimationView = binding != null ? binding.lottieView : null;
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setVisibility(0);
            return;
        }
        if (su0Var != null) {
            Integer numValueOf = Integer.valueOf(bb0.c(su0Var, n72.a("Gx9fmg==\n", "aHYl/9XSc7U=\n")));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null && numValueOf.intValue() != 0) {
                ActivitySignRecordBinding binding2 = getBinding();
                lottieAnimationView = binding2 != null ? binding2.lottieView : null;
                if (lottieAnimationView == null) {
                    return;
                }
                lottieAnimationView.setVisibility(8);
                return;
            }
        }
        ActivitySignRecordBinding binding3 = getBinding();
        lottieAnimationView = binding3 != null ? binding3.lottieView : null;
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.setVisibility(0);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        S();
        Y();
        W();
        T();
    }
}
