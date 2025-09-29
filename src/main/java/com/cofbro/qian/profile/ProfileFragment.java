package com.cofbro.qian.profile;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.cofbro.hymvvmutils.base.BaseFragment;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.account.manager.AccountManagerActivity;
import com.cofbro.qian.databinding.FragmentProfileBinding;
import com.cofbro.qian.feedback.feed.ai.SmartFeedActivity;
import com.cofbro.qian.login.LoginActivity;
import com.cofbro.qian.options.OptionsBoxActivity;
import com.cofbro.qian.profile.ProfileFragment;
import com.cofbro.qian.profile.update.UpdateDetailActivity;
import com.cofbro.qian.record.SignRecordActivity;
import com.cofbro.qian.rndevelop.DevelopCommunicateActivity;
import defpackage.af2;
import defpackage.d3;
import defpackage.di2;
import defpackage.e60;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.gx1;
import defpackage.hh;
import defpackage.ik2;
import defpackage.j41;
import defpackage.n72;
import defpackage.oq;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.w50;
import defpackage.ww1;
import defpackage.xc;
import defpackage.yy1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class ProfileFragment extends BaseFragment<ProfileViewModel, FragmentProfileBinding> {

    public static final class a extends fa2 implements Function2 {
        public int a;

        public a(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return ProfileFragment.this.new a(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("27R1MUDKaTOfp3wuFdNjNJi3fDsPzGMzn7x3Kw/VYzSYonApCJ5lfMq6bCkJ0GM=\n", "uNUZXWC+BhM=\n"));
            }
            oy1.b(obj);
            w50 w50Var = w50.a;
            Context contextRequireContext = ProfileFragment.this.requireContext();
            rt0.e(contextRequireContext, n72.a("AN5i9aVgmDcd1WfltGbVWlyVOg==\n", "crsTgMwS/XQ=\n"));
            w50Var.b(contextRequireContext, n72.a("bXlZe3u8lrJrSVB/ULc=\n", "BRY0HiTW5d0=\n"));
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m28invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m28invoke() {
            j41 logoutDialog = ProfileFragment.x(ProfileFragment.this).getLogoutDialog();
            if (logoutDialog != null) {
                logoutDialog.dismiss();
            }
        }
    }

    public static final class c extends u01 implements Function0 {
        public final /* synthetic */ j41 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(j41 j41Var) {
            super(0);
            this.b = j41Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m29invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m29invoke() {
            Intent intent = new Intent(ProfileFragment.this.requireActivity(), (Class<?>) LoginActivity.class);
            ProfileFragment profileFragment = ProfileFragment.this;
            Context context = this.b.getContext();
            rt0.e(context, n72.a("g3pRumN6IWGcaw3XIjp8\n", "5B8l+QwUVQQ=\n"));
            profileFragment.C(context);
            ProfileFragment.this.startActivity(intent);
            ProfileFragment.this.requireActivity().finish();
        }
    }

    private final void F() {
        ImageView imageView;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ConstraintLayout constraintLayout3;
        ConstraintLayout constraintLayout4;
        ConstraintLayout constraintLayout5;
        SwitchCompat switchCompat;
        ConstraintLayout constraintLayout6;
        TextView textView;
        FragmentProfileBinding binding = getBinding();
        if (binding != null && (textView = binding.tvLogin) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: tp1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileFragment.I(this.a, view);
                }
            });
        }
        FragmentProfileBinding binding2 = getBinding();
        if (binding2 != null && (constraintLayout6 = binding2.bindAccounts) != null) {
            constraintLayout6.setOnClickListener(new View.OnClickListener() { // from class: up1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileFragment.J(this.a, view);
                }
            });
        }
        FragmentProfileBinding binding3 = getBinding();
        if (binding3 != null && (switchCompat = binding3.signWithButton) != null) {
            switchCompat.setOnClickListener(new View.OnClickListener() { // from class: vp1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileFragment.K(this.a, view);
                }
            });
        }
        FragmentProfileBinding binding4 = getBinding();
        if (binding4 != null && (constraintLayout5 = binding4.signRecords) != null) {
            constraintLayout5.setOnClickListener(new View.OnClickListener() { // from class: wp1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileFragment.L(this.a, view);
                }
            });
        }
        FragmentProfileBinding binding5 = getBinding();
        if (binding5 != null && (constraintLayout4 = binding5.advice) != null) {
            constraintLayout4.setOnClickListener(new View.OnClickListener() { // from class: xp1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileFragment.M(this.a, view);
                }
            });
        }
        FragmentProfileBinding binding6 = getBinding();
        if (binding6 != null && (constraintLayout3 = binding6.checkUpdate) != null) {
            constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: yp1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileFragment.N(this.a, view);
                }
            });
        }
        FragmentProfileBinding binding7 = getBinding();
        if (binding7 != null && (constraintLayout2 = binding7.moreOptions) != null) {
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: zp1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileFragment.O(this.a, view);
                }
            });
        }
        FragmentProfileBinding binding8 = getBinding();
        if (binding8 != null && (constraintLayout = binding8.allNotification) != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: aq1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileFragment.G(this.a, view);
                }
            });
        }
        FragmentProfileBinding binding9 = getBinding();
        if (binding9 == null || (imageView = binding9.ivProfileUserIcon) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: bq1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileFragment.H(this.a, view);
            }
        });
    }

    public static final void G(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("0IoCNjHu\n", "pOJrRRXeI+c=\n"));
        if (profileFragment.getViewModel().getIMUser() == null) {
            af2.g(n72.a("R8nIrjcxB1EHg9r2VzZpKwfHmtYlXVpgR9nkoxM1BVQUg8LezA==\n", "r2Z/S7K54s0=\n"));
        } else {
            profileFragment.startActivity(new Intent(profileFragment.requireActivity(), (Class<?>) SmartFeedActivity.class));
        }
    }

    public static final void H(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("c8YEi66Z\n", "B65t+Iqp5wA=\n"));
        profileFragment.startActivity(new Intent(profileFragment.requireActivity(), (Class<?>) DevelopCommunicateActivity.class));
    }

    public static final void I(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("a73Fo9nq\n", "H9Ws0P3aZZQ=\n"));
        ProfileViewModel viewModel = profileFragment.getViewModel();
        Context contextRequireContext = profileFragment.requireContext();
        rt0.e(contextRequireContext, n72.a("owUmEmdsey6+DiMCdmo2Q/9Ofg==\n", "0WBXZw4eHm0=\n"));
        j41 j41Var = new j41(contextRequireContext);
        j41Var.g(profileFragment.new b());
        j41Var.h(profileFragment.new c(j41Var));
        j41Var.setCancelable(false);
        j41Var.show();
        viewModel.setLogoutDialog(j41Var);
    }

    public static final void J(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("y9hwJjAH\n", "v7AZVRQ3jVU=\n"));
        profileFragment.startActivity(new Intent(profileFragment.requireActivity(), (Class<?>) AccountManagerActivity.class));
    }

    public static final void K(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("WA0jJJPc\n", "LGVKV7fsxmQ=\n"));
        rt0.d(view, n72.a("+76wXB/Aqf77pKgQXcbo8/S4qBBLzOj++qXxXkrPpLDhsqxVH8Km9OektVRHjang5aizXU/CvL7i\norhXWtfmw+KiqFNX4Kf95aqo\n", "lcvcMD+jyJA=\n"));
        FragmentActivity fragmentActivityRequireActivity = profileFragment.requireActivity();
        rt0.e(fragmentActivityRequireActivity, n72.a("rfXfvQRA9Y285Me+BEbp5PG+gOE=\n", "35CuyG0ykMw=\n"));
        UtilsKt.saveUsedSp(fragmentActivityRequireActivity, n72.a("jqKMFtHd28U=\n", "/cvreIa0r60=\n"), String.valueOf(((SwitchCompat) view).isChecked()));
    }

    public static final void L(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("RnPW3vyY\n", "Mhu/rdioA6c=\n"));
        profileFragment.startActivity(new Intent(profileFragment.requireActivity(), (Class<?>) SignRecordActivity.class));
    }

    public static final void M(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("CgeWH7Zv\n", "fm//bJJfE2Q=\n"));
        new d3().show(profileFragment.requireActivity().getSupportFragmentManager(), n72.a("RFJPsJONG4BkUVS8npw=\n", "BTY52fDoXfI=\n"));
    }

    public static final void N(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("4WOrIPyc\n", "lQvCU9isx34=\n"));
        profileFragment.startActivity(new Intent(profileFragment.requireActivity(), (Class<?>) UpdateDetailActivity.class));
    }

    public static final void O(ProfileFragment profileFragment, View view) {
        rt0.f(profileFragment, n72.a("Zh9PGft/\n", "Encmat9PonA=\n"));
        profileFragment.startActivity(new Intent(profileFragment.requireActivity(), (Class<?>) OptionsBoxActivity.class));
    }

    private final void P() {
    }

    private final void Q() throws Resources.NotFoundException {
        A();
        y();
        R();
        B();
    }

    public static final /* synthetic */ ProfileViewModel x(ProfileFragment profileFragment) {
        return profileFragment.getViewModel();
    }

    public static final void z(ProfileFragment profileFragment) {
        TextView textView;
        rt0.f(profileFragment, n72.a("AMwV+f1w\n", "dKR8itlAJaQ=\n"));
        String str = (String) hh.a.d().get(n72.a("h/bn51Me+v6X0fb6WxvM\n", "5ZmTkzxzuJ8=\n"));
        int i = str != null ? Integer.parseInt(str) : 0;
        FragmentProfileBinding binding = profileFragment.getBinding();
        ViewGroup.LayoutParams layoutParams = (binding == null || (textView = binding.tvLogin) == null) ? null : textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = i;
        }
        FragmentProfileBinding binding2 = profileFragment.getBinding();
        TextView textView2 = binding2 != null ? binding2.tvLogin : null;
        if (textView2 == null) {
            return;
        }
        textView2.setLayoutParams(marginLayoutParams);
    }

    public final void A() {
        ConstraintLayout constraintLayout;
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("NcB86jiaHPkoy3n6KZxRlGmLJA==\n", "R6UNn1Hoebo=\n"));
        int iA = ik2.a(contextRequireContext);
        FragmentProfileBinding binding = getBinding();
        Object layoutParams = (binding == null || (constraintLayout = binding.csMyInfo) == null) ? null : constraintLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        Context contextRequireContext2 = requireContext();
        rt0.e(contextRequireContext2, n72.a("MA27dNea1+MtBr5kxpyajmxG4w==\n", "QmjKAb7osqA=\n"));
        marginLayoutParams.topMargin = iA + e60.a(contextRequireContext2, 5);
    }

    public final void B() throws Resources.NotFoundException {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        rt0.e(fragmentActivityRequireActivity, n72.a("a8naVkX8yn562MJVRfrWFzeChQo=\n", "GayrIyyOrz8=\n"));
        String bySp = UtilsKt.getBySp(fragmentActivityRequireActivity, n72.a("mrBq/67z6sQ=\n", "6dkNkfmanqw=\n"));
        boolean z = bySp != null ? Boolean.parseBoolean(bySp) : false;
        FragmentProfileBinding binding = getBinding();
        SwitchCompat switchCompat = binding != null ? binding.signWithButton : null;
        if (switchCompat == null) {
            return;
        }
        switchCompat.setChecked(z);
    }

    public final void C(Context context) {
        UtilsKt.saveUsedSp(context, n72.a("skMpusjGpUU=\n", "xzBMyKanyCA=\n"), "");
        UtilsKt.saveUsedSp(context, n72.a("ZeEC09P45+w=\n", "FYBxoKSXlYg=\n"), "");
        D();
        Toast.makeText(context, n72.a("QzpsvHmSy4EFRkX+ErS+7C8w\n", "pa/cWvQ8Lgk=\n"), 0).show();
    }

    public final void D() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new a(null), 2, null);
    }

    public final void E() {
    }

    public final void R() {
        String uid = getViewModel().getUid();
        gx1 gx1Var = new gx1();
        Context contextRequireContext = requireContext();
        rt0.e(contextRequireContext, n72.a("PaFIFPdL+Sogqk0E5k20R2HqEA==\n", "T8Q5YZ45nGk=\n"));
        xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(contextRequireContext, 5)));
        rt0.e(xcVarD0, n72.a("gy/W9GmPDxeadZm0NMA=\n", "9123mhrpYGU=\n"));
        ww1 ww1VarA = com.bumptech.glide.a.v(this).t(di2.a.i(uid)).a((gx1) xcVarD0);
        FragmentProfileBinding binding = getBinding();
        rt0.c(binding);
        ww1VarA.q0(binding.ivProfileUserIcon);
        FragmentProfileBinding binding2 = getBinding();
        TextView textView = binding2 != null ? binding2.tvProfileUsername : null;
        if (textView != null) {
            String strA = (String) hh.a.d().get(n72.a("rOH2aKFHFsw=\n", "2ZKTGs8me6k=\n"));
            if (strA == null) {
                strA = n72.a("GA==\n", "NfEb/0bLdP8=\n");
            }
            textView.setText(strA);
        }
        FragmentProfileBinding binding3 = getBinding();
        TextView textView2 = binding3 != null ? binding3.tvProfileId : null;
        if (textView2 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(n72.a("ZJsQKSQ=\n", "EfJ0EwRq00c=\n"));
        String strA2 = (String) hh.a.d().get(n72.a("i3Cy\n", "/hnWaxcfgQc=\n"));
        if (strA2 == null) {
            strA2 = n72.a("DA==\n", "IRvA+bRWNKM=\n");
        }
        sb.append(strA2);
        textView2.setText(sb.toString());
    }

    @Override // com.cofbro.hymvvmutils.base.BaseFragment
    public void onAllViewCreated(Bundle bundle) throws Resources.NotFoundException {
        P();
        E();
        Q();
        F();
    }

    public final void y() {
        TextView textView;
        FragmentProfileBinding binding = getBinding();
        if (binding == null || (textView = binding.tvLogin) == null) {
            return;
        }
        textView.post(new Runnable() { // from class: sp1
            @Override // java.lang.Runnable
            public final void run() {
                ProfileFragment.z(this.a);
            }
        });
    }
}
