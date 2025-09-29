package com.cofbro.qian.profile.update;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityUpdateDetailBinding;
import com.cofbro.qian.profile.update.UpdateDetailActivity;
import defpackage.e60;
import defpackage.et0;
import defpackage.ii0;
import defpackage.ik2;
import defpackage.n72;
import defpackage.pi2;
import defpackage.qa;
import defpackage.rt0;
import defpackage.tl2;
import defpackage.u01;
import defpackage.vo2;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class UpdateDetailActivity extends BaseActivity<UpdateDetailViewModel, ActivityUpdateDetailBinding> {
    public boolean a;
    public ii0 b;
    public long c;
    public long d;

    public static final class a extends u01 implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m30invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m30invoke() {
            UpdateDetailActivity.this.d0();
        }
    }

    public static final class b extends u01 implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m31invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m31invoke() {
            UpdateDetailActivity.this.U();
            UpdateDetailActivity.this.a = false;
        }
    }

    private final void Q() {
        ConstraintLayout root;
        ActivityUpdateDetailBinding binding = getBinding();
        if (binding == null || (root = binding.getRoot()) == null) {
            return;
        }
        root.post(new Runnable() { // from class: aj2
            @Override // java.lang.Runnable
            public final void run() {
                UpdateDetailActivity.R(this.a);
            }
        });
    }

    public static final void R(UpdateDetailActivity updateDetailActivity) {
        et0 et0VarG;
        rt0.f(updateDetailActivity, n72.a("EYOHh6my\n", "Zevu9I2CL/I=\n"));
        vo2 vo2VarI = tl2.I(updateDetailActivity.getWindow().getDecorView());
        updateDetailActivity.h0((vo2VarI == null || (et0VarG = vo2VarI.g(vo2.m.d())) == null) ? 0 : et0VarG.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U() {
        ii0 ii0Var = this.b;
        if (ii0Var != null) {
            ii0Var.dismiss();
        }
        this.b = null;
    }

    private final void V() {
        String bySp = UtilsKt.getBySp(this, n72.a("58kxHpe0Tafn3zUejQ==\n", "laxccePRG8I=\n"));
        this.c = bySp != null ? Long.parseLong(bySp) : 0L;
        String bySp2 = UtilsKt.getBySp(this, n72.a("PEcPu2uKu08jQQO0\n", "UChs2gfc3j0=\n"));
        this.d = bySp2 != null ? Long.parseLong(bySp2) : 0L;
    }

    private final void W() {
        ImageView imageView;
        TextView textView;
        TextView textView2;
        ActivityUpdateDetailBinding binding = getBinding();
        if (binding != null && (textView2 = binding.tvVersionDetailDetail) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: cj2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpdateDetailActivity.X(this.a, view);
                }
            });
        }
        ActivityUpdateDetailBinding binding2 = getBinding();
        if (binding2 != null && (textView = binding2.tvVersionDetailUpdate) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: dj2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpdateDetailActivity.Y(this.a, view);
                }
            });
        }
        ActivityUpdateDetailBinding binding3 = getBinding();
        if (binding3 == null || (imageView = binding3.tvDetailBack) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: ej2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateDetailActivity.Z(this.a, view);
            }
        });
    }

    public static final void X(UpdateDetailActivity updateDetailActivity, View view) {
        rt0.f(updateDetailActivity, n72.a("VO1it6av\n", "IIULxIKf46Y=\n"));
        updateDetailActivity.g0();
    }

    public static final void Y(UpdateDetailActivity updateDetailActivity, View view) {
        rt0.f(updateDetailActivity, n72.a("hxAqCfWu\n", "83hDetGeRkE=\n"));
        updateDetailActivity.T();
    }

    public static final void Z(UpdateDetailActivity updateDetailActivity, View view) {
        rt0.f(updateDetailActivity, n72.a("yKi/Qr5o\n", "vMDWMZpYspI=\n"));
        updateDetailActivity.finish();
    }

    private final void a0() {
        ConstraintLayout constraintLayout;
        ActivityUpdateDetailBinding binding = getBinding();
        if (binding == null || (constraintLayout = binding.appTool) == null) {
            return;
        }
        constraintLayout.getLayoutParams().height = ik2.a(this) + e60.a(this, 50);
    }

    private final void c0() {
        Q();
        e0();
        S();
        b0();
        a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0() {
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

    public static final void f0(UpdateDetailActivity updateDetailActivity) {
        TextView textView;
        rt0.f(updateDetailActivity, n72.a("XHGRyx5y\n", "KBn4uDpCPHg=\n"));
        ActivityUpdateDetailBinding binding = updateDetailActivity.getBinding();
        float width = (binding == null || (textView = binding.tvVersionDetailTitle) == null) ? 0.0f : textView.getWidth();
        ActivityUpdateDetailBinding binding2 = updateDetailActivity.getBinding();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(binding2 != null ? binding2.tvVersionDetailMask : null, n72.a("nYkp+c9C9ZyAlCbP\n", "6ftIl7wulOg=\n"), -width, width);
        objectAnimatorOfFloat.setDuration(2500L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        rt0.e(objectAnimatorOfFloat, n72.a("OsgiiJdhICN1kQ==\n", "W7hS5O5JDg0=\n"));
        objectAnimatorOfFloat.start();
    }

    private final void h0(int i) {
        ConstraintLayout root;
        if (i > 80) {
            ActivityUpdateDetailBinding binding = getBinding();
            ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i;
            }
            ActivityUpdateDetailBinding binding2 = getBinding();
            ConstraintLayout root2 = binding2 != null ? binding2.getRoot() : null;
            if (root2 == null) {
                return;
            }
            root2.setLayoutParams(marginLayoutParams);
        }
    }

    public final void S() {
        TextView textView;
        long j = this.c;
        long j2 = this.d;
        if (j > j2) {
            ActivityUpdateDetailBinding binding = getBinding();
            TextView textView2 = binding != null ? binding.tvVersionDetailTip : null;
            if (textView2 != null) {
                textView2.setText(getResources().getString(R.string.update_detail_version_tip_not_latest));
            }
            ActivityUpdateDetailBinding binding2 = getBinding();
            textView = binding2 != null ? binding2.tvVersionDetailUpdate : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        if (j == j2) {
            ActivityUpdateDetailBinding binding3 = getBinding();
            TextView textView3 = binding3 != null ? binding3.tvVersionDetailTip : null;
            if (textView3 != null) {
                textView3.setText(getResources().getString(R.string.update_detail_version_tip_latest));
            }
            ActivityUpdateDetailBinding binding4 = getBinding();
            textView = binding4 != null ? binding4.tvVersionDetailUpdate : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public final void T() {
        if (this.a) {
            return;
        }
        this.a = true;
        new qa(this).i(true, new a(), new b());
    }

    public final void b0() {
        ActivityUpdateDetailBinding binding = getBinding();
        TextView textView = binding != null ? binding.tvVersionDetailNumber : null;
        if (textView == null) {
            return;
        }
        textView.setText(getResources().getString(R.string.update_detail_version_number, String.valueOf(this.d)));
    }

    public final void e0() {
        TextView textView;
        ActivityUpdateDetailBinding binding = getBinding();
        if (binding == null || (textView = binding.tvVersionDetailTitle) == null) {
            return;
        }
        textView.post(new Runnable() { // from class: bj2
            @Override // java.lang.Runnable
            public final void run() {
                UpdateDetailActivity.f0(this.a);
            }
        });
    }

    public final void g0() {
        startActivity(new Intent(n72.a("sX7pU/mo83i5fvlE+LW5N7Nk5E7478EflUc=\n", "0BCNIZbBl1Y=\n"), Uri.parse(n72.a("odIKpJ5z6Z2+0Qn6lDy3x6yIHbuAZqXdr8QMu8ItqcCowxO7g2atwKjIEOWKMaHH+MVL5o9w\n", "yaZ+1O1JxrI=\n"))));
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        V();
        c0();
        W();
    }
}
