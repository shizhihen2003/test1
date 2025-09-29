package com.cofbro.qian.feedback.feed.ai;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.leancloud.LCCloud;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.databinding.ActivitySmartFeedBinding;
import com.cofbro.qian.feedback.feed.ai.SmartFeedActivity;
import defpackage.a82;
import defpackage.af2;
import defpackage.e60;
import defpackage.et0;
import defpackage.g01;
import defpackage.hh;
import defpackage.i3;
import defpackage.ik2;
import defpackage.jg1;
import defpackage.l3;
import defpackage.m3;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.tl2;
import defpackage.u01;
import defpackage.vo2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class SmartFeedActivity extends BaseActivity<SmartFeedViewModel, ActivitySmartFeedBinding> {
    public i3 b;
    public String a = "";
    public boolean c = true;

    public static final class a extends RecyclerView.u {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            rt0.f(recyclerView, n72.a("IkoDgxG/95MGRgWN\n", "UC9g+nLTkuE=\n"));
            if (i2 < 0) {
                g01 g01Var = g01.a;
                SmartFeedActivity smartFeedActivity = SmartFeedActivity.this;
                ActivitySmartFeedBinding activitySmartFeedBindingP = SmartFeedActivity.P(smartFeedActivity);
                rt0.c(activitySmartFeedBindingP);
                ConstraintLayout root = activitySmartFeedBindingP.getRoot();
                rt0.e(root, n72.a("XXFFIByK4bYUOh9b\n", "OhQxcnPllZ4=\n"));
                g01Var.j(smartFeedActivity, root);
            }
        }
    }

    public static final class b implements g01.a {
        public final /* synthetic */ ViewGroup.MarginLayoutParams a;
        public final /* synthetic */ SmartFeedActivity b;

        public b(ViewGroup.MarginLayoutParams marginLayoutParams, SmartFeedActivity smartFeedActivity) {
            this.a = marginLayoutParams;
            this.b = smartFeedActivity;
        }

        @Override // g01.a
        public void a(int i) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i;
            }
            ActivitySmartFeedBinding activitySmartFeedBindingP = SmartFeedActivity.P(this.b);
            ConstraintLayout root = activitySmartFeedBindingP != null ? activitySmartFeedBindingP.getRoot() : null;
            if (root != null) {
                root.setLayoutParams(this.a);
            }
            this.b.r0();
        }
    }

    public static final class c extends u01 implements Function0 {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m16invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m16invoke() {
            SmartFeedActivity.this.Y();
            SmartFeedActivity.this.w0(this.b);
            SmartFeedActivity.this.v0();
        }
    }

    public static final class d extends u01 implements Function1 {
        public d() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("bCk=\n", "BV3rB40onPM=\n"));
            SmartFeedActivity.this.o0();
            SmartFeedActivity.this.l0(str, Boolean.TRUE);
            SmartFeedActivity.this.Z();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class e extends u01 implements Function1 {
        public e() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("VAs=\n", "PX/VMyUfFD4=\n"));
            af2.g(str);
            SmartFeedActivity.this.o0();
            SmartFeedActivity.this.q0();
            SmartFeedActivity.this.p0();
            SmartFeedActivity.this.Z();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final /* synthetic */ ActivitySmartFeedBinding P(SmartFeedActivity smartFeedActivity) {
        return smartFeedActivity.getBinding();
    }

    private final void X() {
        EditText editText;
        Editable text;
        ActivitySmartFeedBinding binding = getBinding();
        if (binding != null && (editText = binding.etSendMsg) != null && (text = editText.getText()) != null) {
            text.clear();
        }
        ActivitySmartFeedBinding binding2 = getBinding();
        EditText editText2 = binding2 != null ? binding2.etSendMsg : null;
        if (editText2 != null) {
            editText2.setHint(n72.a("QWL2httrJO8BO//nuHhKiyhz\n", "qdxlY17Owm0=\n"));
        }
        g01 g01Var = g01.a;
        ActivitySmartFeedBinding binding3 = getBinding();
        rt0.c(binding3);
        ConstraintLayout root = binding3.getRoot();
        rt0.e(root, n72.a("iNmeWvv85mfBksQh\n", "77zqCJSTkk8=\n"));
        g01Var.j(this, root);
    }

    private final void c0() {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ActivitySmartFeedBinding binding = getBinding();
        if (binding != null && (imageView4 = binding.ivAiSend) != null) {
            imageView4.setOnClickListener(new View.OnClickListener() { // from class: c52
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartFeedActivity.d0(this.a, view);
                }
            });
        }
        ActivitySmartFeedBinding binding2 = getBinding();
        if (binding2 != null && (imageView3 = binding2.ivMoreOption) != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: d52
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartFeedActivity.e0(this.a, view);
                }
            });
        }
        ActivitySmartFeedBinding binding3 = getBinding();
        if (binding3 != null && (imageView2 = binding3.topBack) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: e52
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartFeedActivity.f0(this.a, view);
                }
            });
        }
        ActivitySmartFeedBinding binding4 = getBinding();
        if (binding4 == null || (imageView = binding4.ivAiPhoneChat) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: f52
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartFeedActivity.g0(this.a, view);
            }
        });
    }

    public static final void d0(SmartFeedActivity smartFeedActivity, View view) {
        rt0.f(smartFeedActivity, n72.a("nlzUI1PP\n", "6jS9UHf/oq0=\n"));
        smartFeedActivity.s0();
    }

    public static final void e0(SmartFeedActivity smartFeedActivity, View view) {
        rt0.f(smartFeedActivity, n72.a("gDWOIhOq\n", "9F3nUTeaksU=\n"));
        smartFeedActivity.t0();
    }

    public static final void f0(SmartFeedActivity smartFeedActivity, View view) {
        rt0.f(smartFeedActivity, n72.a("X1Ck1rUJ\n", "KzjNpZE5ePQ=\n"));
        smartFeedActivity.finish();
    }

    public static final void g0(SmartFeedActivity smartFeedActivity, View view) {
        rt0.f(smartFeedActivity, n72.a("SaA7Icz+\n", "PchSUujO7r4=\n"));
        Intent intent = new Intent(smartFeedActivity, (Class<?>) AiPhoneChatActivity.class);
        intent.putExtra(n72.a("f0LVv1nP2aRqaOivRs4=\n", "HiuH2ii6vNc=\n"), smartFeedActivity.getViewModel().getAiRequestCount());
        smartFeedActivity.startActivity(intent);
    }

    public static final vo2 j0(View view, vo2 vo2Var) {
        rt0.f(view, n72.a("Vw==\n", "IZwkBM1XKvk=\n"));
        rt0.f(vo2Var, n72.a("4i2rqm/p\n", "i0PYzxua3m4=\n"));
        et0 et0VarF = vo2Var.f(vo2.m.e());
        rt0.e(et0VarF, n72.a("w0IGOQ4kHsXXD1xeTn4=\n", "pCdycGBXe7E=\n"));
        view.setPadding(et0VarF.a, 0, et0VarF.c, et0VarF.d);
        return vo2Var;
    }

    private final void k0() {
        h0();
        i0();
        b0();
    }

    public final void Y() {
        EditText editText;
        this.c = false;
        ActivitySmartFeedBinding binding = getBinding();
        EditText editText2 = binding != null ? binding.etSendMsg : null;
        if (editText2 != null) {
            editText2.setHint(n72.a("F1arD604BJZuHoZn9i1v6HZ2ylSAWGSo\n", "8Psi6hO94Q0=\n"));
        }
        ActivitySmartFeedBinding binding2 = getBinding();
        if (binding2 == null || (editText = binding2.etSendMsg) == null) {
            return;
        }
        editText.clearFocus();
    }

    public final void Z() {
        this.c = true;
        ActivitySmartFeedBinding binding = getBinding();
        EditText editText = binding != null ? binding.etSendMsg : null;
        if (editText == null) {
            return;
        }
        editText.setHint(n72.a("e0AZatiM2Bc7GRALu5+2cxJR\n", "k/6Kj10pPpU=\n"));
    }

    public final void a0() {
        getViewModel().checkRequestRestricted();
    }

    public final void b0() {
        ConstraintLayout constraintLayout;
        ActivitySmartFeedBinding binding = getBinding();
        if (binding == null || (constraintLayout = binding.topBar) == null) {
            return;
        }
        int iA = ik2.a(this) + e60.a(this, 45);
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.height = iA;
        constraintLayout.setLayoutParams(layoutParams);
    }

    public final void h0() {
        RecyclerView recyclerView;
        i3 i3Var = new i3();
        i3Var.j((List) hh.a.b().get(n72.a("rBV58Bv2txCqHA==\n", "zXkVvX6FxHE=\n")));
        this.b = i3Var;
        m0();
        ActivitySmartFeedBinding binding = getBinding();
        if (binding == null || (recyclerView = binding.rvChat) == null) {
            return;
        }
        recyclerView.setItemAnimator(null);
        recyclerView.setItemViewCacheSize(0);
        recyclerView.setAdapter(this.b);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.addOnScrollListener(new a());
    }

    public final void i0() {
        ActivitySmartFeedBinding binding = getBinding();
        rt0.c(binding);
        tl2.G0(binding.getRoot(), new jg1() { // from class: g52
            @Override // defpackage.jg1
            public final vo2 onApplyWindowInsets(View view, vo2 vo2Var) {
                return SmartFeedActivity.j0(view, vo2Var);
            }
        });
    }

    public final void l0(String str, Boolean bool) {
        if (str != null) {
            l3 l3Var = bool == null ? new l3(null, str, null, false, 0, true, 28, null) : new l3(bool, str, null, false, 0, false, 60, null);
            i3 i3Var = this.b;
            if (i3Var != null) {
                i3Var.c(l3Var);
            }
            r0();
        }
    }

    public final void m0() {
        i3 i3Var = this.b;
        List listB = i3Var != null ? i3Var.b() : null;
        if (listB == null || listB.isEmpty()) {
            l0(n72.a("FjELNvVuLokVKhI1+3y2MElKAG6GY99MYCRmRsU87CUVDiE73F25M3xEFGWGQ8FPezNmQcs7/wsX\nGTg33ka5Pl1LIUuMb9xPezNmY+U21QEWKBg322m2K1tKJHCEfsRGTyM=\n", "86KD02PTUKk=\n"), Boolean.TRUE);
        }
    }

    public final void n0() {
        ConstraintLayout root;
        ActivitySmartFeedBinding binding = getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
        g01.a.n(this, new b(layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null, this));
    }

    public final void o0() {
        i3 i3Var = this.b;
        if (i3Var != null) {
            i3Var.h();
        }
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        LCCloud.setProductionMode(true);
        n0();
        a0();
        k0();
        c0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        x0();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        i3 i3Var = this.b;
        List listB = i3Var != null ? i3Var.b() : null;
        if (listB != null) {
            hh.a.b().put(n72.a("ueWalgdDu8m/7A==\n", "2In222IwyKg=\n"), listB);
        }
        super.onStop();
    }

    public final void p0() {
        i3 i3Var = this.b;
        if (i3Var != null) {
            i3Var.g();
        }
    }

    public final void q0() {
        EditText editText;
        ActivitySmartFeedBinding binding = getBinding();
        if (binding == null || (editText = binding.etSendMsg) == null) {
            return;
        }
        editText.setText(this.a);
    }

    public final void r0() {
        ActivitySmartFeedBinding binding;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        i3 i3Var = this.b;
        List listB = i3Var != null ? i3Var.b() : null;
        if (listB == null || listB.isEmpty()) {
            return;
        }
        ActivitySmartFeedBinding binding2 = getBinding();
        Object layoutManager = (binding2 == null || (recyclerView2 = binding2.rvChat) == null) ? null : recyclerView2.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if ((linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listB.size() - 1) || (binding = getBinding()) == null || (recyclerView = binding.rvChat) == null) {
            return;
        }
        recyclerView.scrollToPosition(listB.size() - 1);
    }

    public final void s0() {
        EditText editText;
        ActivitySmartFeedBinding binding = getBinding();
        String strValueOf = String.valueOf((binding == null || (editText = binding.etSendMsg) == null) ? null : editText.getText());
        this.a = strValueOf;
        if (strValueOf.length() == 0) {
            af2.g(n72.a("WJcKVrx8ke4Y9QAH5lT0jwSaZy6lkQ==\n", "vRKCvgLvdGs=\n"));
        } else if (this.c) {
            u0(strValueOf);
        } else {
            af2.g(n72.a("VaHfO1v0y0AW9/19Le6GMhe+tkBJlK5IWJHTOnDfwWk8+f9pL9qjMh2YfvDm\n", "sBFQ3shyLtU=\n"));
        }
    }

    public final void t0() {
        new m3(this).show();
    }

    public final void u0(String str) {
        String str2;
        String str3;
        if (a82.G(str, n72.a("q1PFc72V\n", "TsBDligziqY=\n"), false, 2, null) || a82.G(str, n72.a("ajylb6phZjs=\n", "LlPXDs8MCVU=\n"), false, 2, null)) {
            str2 = "CexfrA==\n";
            str3 = "e4k+yLB497s=\n";
        } else {
            str2 = "i+yXI1Yw\n";
            str3 = "5YPlTjdcdNk=\n";
        }
        String strA = n72.a(str2, str3);
        getViewModel().getDicParameters().put(n72.a("70LMvQ==\n", "mye0yR8Ln6k=\n"), str);
        getViewModel().getDicParameters().put(n72.a("IIN5ho3K\n", "U/cY8vi5cr0=\n"), n72.a("LtgvPw==\n", "SKpKWoHlPUg=\n"));
        getViewModel().getDicParameters().put(n72.a("SRpMIRnpqAY=\n", "L3MgREuMyWI=\n"), strA);
        getViewModel().startAiChat(n72.a("63zarwk=\n", "gxm2w2b01/Y=\n"), new c(str), new d(), new e());
    }

    public final void v0() {
        l0("", null);
    }

    public final void w0(String str) {
        l0(str, Boolean.FALSE);
        X();
    }

    public final void x0() {
        g01.a.q(this);
    }
}
