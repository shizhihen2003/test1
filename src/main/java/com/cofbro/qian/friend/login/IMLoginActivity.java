package com.cofbro.qian.friend.login;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityImLoginBinding;
import com.cofbro.qian.friend.login.IMLoginActivity;
import defpackage.af2;
import defpackage.e60;
import defpackage.gn0;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import defpackage.vt;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class IMLoginActivity extends BaseActivity<IMLoginViewModel, ActivityImLoginBinding> {
    public boolean a;
    public int b;
    public ValueAnimator c;
    public ValueAnimator d;

    public static final class a extends u01 implements Function1 {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(1);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCUser) obj);
            return pi2.a;
        }

        public final void invoke(LCUser lCUser) {
            rt0.f(lCUser, n72.a("O+Q=\n", "UpCa1m8JQQo=\n"));
            IMLoginActivity.this.b0();
            IMLoginActivity.this.a0(this.b, this.c);
            IMLoginActivity.this.finish();
        }
    }

    public static final class b extends u01 implements Function1 {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("pMM=\n", "zbeVmc5o5CE=\n"));
            af2.g(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public static final class a extends u01 implements Function0 {
            public final /* synthetic */ IMLoginActivity a;
            public final /* synthetic */ LCObject b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IMLoginActivity iMLoginActivity, LCObject lCObject) {
                super(0);
                this.a = iMLoginActivity;
                this.b = lCObject;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m21invoke();
                return pi2.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m21invoke() {
                this.a.h0(this.b);
                this.a.f0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2) {
            super(1);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("IHo=\n", "SQ6B3gtKTfo=\n"));
            LCObject lCObject = (LCObject) vt.D(list, 0);
            if (lCObject == null || lCObject.getBoolean(n72.a("xCaYMg==\n", "sVX9VuNY9mE=\n"))) {
                af2.g(n72.a("U8IP4JTOn4A7qRuR09bXzwbB\n", "ukCPCDt5eCA=\n"));
            } else {
                IMLoginActivity iMLoginActivity = IMLoginActivity.this;
                iMLoginActivity.Z(this.b, this.c, new a(iMLoginActivity, lCObject));
            }
        }
    }

    public static final class d extends u01 implements Function1 {
        public final /* synthetic */ Function0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(1);
            this.b = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCUser) obj);
            return pi2.a;
        }

        public final void invoke(LCUser lCUser) {
            rt0.f(lCUser, n72.a("T1s=\n", "Ji/Dm6vj/7o=\n"));
            af2.g(IMLoginActivity.this.getResources().getText(R.string.friend_chat_register_tip));
            this.b.invoke();
        }
    }

    public static final class e extends u01 implements Function0 {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m22invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m22invoke() {
            ActivityImLoginBinding activityImLoginBindingL = IMLoginActivity.L(IMLoginActivity.this);
            TextView textView = activityImLoginBindingL != null ? activityImLoginBindingL.tvRegisterBottomTip : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            IMLoginActivity.this.T();
        }
    }

    public static final class f extends u01 implements Function0 {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m23invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m23invoke() {
            ActivityImLoginBinding activityImLoginBindingL = IMLoginActivity.L(IMLoginActivity.this);
            TextView textView = activityImLoginBindingL != null ? activityImLoginBindingL.tvRegisterBottomTip : null;
            if (textView != null) {
                textView.setVisibility(0);
            }
            IMLoginActivity.this.c0();
        }
    }

    public static final /* synthetic */ ActivityImLoginBinding L(IMLoginActivity iMLoginActivity) {
        return iMLoginActivity.getBinding();
    }

    private final void U() {
        TextView textView;
        TextView textView2;
        ActivityImLoginBinding binding = getBinding();
        if (binding != null && (textView2 = binding.tvImLogin) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: in0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IMLoginActivity.V(this.a, view);
                }
            });
        }
        ActivityImLoginBinding binding2 = getBinding();
        if (binding2 == null || (textView = binding2.tvImRegister) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: jn0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IMLoginActivity.W(this.a, view);
            }
        });
    }

    public static final void V(IMLoginActivity iMLoginActivity, View view) {
        rt0.f(iMLoginActivity, n72.a("qAflYxXn\n", "3G+MEDHXp3E=\n"));
        if (iMLoginActivity.a) {
            iMLoginActivity.f0();
        } else {
            iMLoginActivity.X();
        }
    }

    public static final void W(IMLoginActivity iMLoginActivity, View view) {
        rt0.f(iMLoginActivity, n72.a("46PpB6si\n", "l8uAdI8SkhU=\n"));
        if (iMLoginActivity.a) {
            iMLoginActivity.Y();
        } else {
            iMLoginActivity.g0();
        }
    }

    private final void Y() {
        EditText editText;
        EditText editText2;
        EditText editText3;
        ActivityImLoginBinding binding = getBinding();
        Editable text = null;
        String strValueOf = String.valueOf((binding == null || (editText3 = binding.etImUsername) == null) ? null : editText3.getText());
        ActivityImLoginBinding binding2 = getBinding();
        String strValueOf2 = String.valueOf((binding2 == null || (editText2 = binding2.etImPassword) == null) ? null : editText2.getText());
        ActivityImLoginBinding binding3 = getBinding();
        if (binding3 != null && (editText = binding3.etImEmail) != null) {
            text = editText.getText();
        }
        String strValueOf3 = String.valueOf(text);
        if (strValueOf.length() <= 0 || strValueOf2.length() <= 0 || strValueOf3.length() <= 0) {
            af2.g(getResources().getText(R.string.friend_chat_information_lack));
        } else {
            getViewModel().searchInvitationCode(strValueOf3, new c(strValueOf, strValueOf2));
        }
    }

    public static final void e0(ViewGroup.LayoutParams layoutParams, IMLoginActivity iMLoginActivity, int i, Function0 function0, ValueAnimator valueAnimator) {
        rt0.f(iMLoginActivity, n72.a("5jy79sVI\n", "klTSheF4oMM=\n"));
        rt0.f(function0, n72.a("OAfemhb1\n", "HGiw33iRuFE=\n"));
        rt0.f(valueAnimator, n72.a("P1Q=\n", "ViCeb3NBa5M=\n"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        rt0.d(animatedValue, n72.a("DgU8SDC8Qs4OHyQEcroDwwEDJARksAPODx59SmWzT4AUCSBBMLRM1AwZPgpZsVc=\n", "YHBQJBDfI6A=\n"));
        int iIntValue = ((Integer) animatedValue).intValue();
        if (layoutParams != null) {
            layoutParams.height = iIntValue;
        }
        ActivityImLoginBinding binding = iMLoginActivity.getBinding();
        LinearLayout linearLayout = binding != null ? binding.registerTipsGroup : null;
        if (linearLayout != null) {
            linearLayout.setLayoutParams(layoutParams);
        }
        if (iIntValue == i) {
            function0.invoke();
        }
    }

    public final void T() {
        ActivityImLoginBinding binding = getBinding();
        EditText editText = binding != null ? binding.etImEmail : null;
        if (editText != null) {
            editText.setVisibility(8);
        }
        ActivityImLoginBinding binding2 = getBinding();
        ConstraintLayout constraintLayout = binding2 != null ? binding2.imLoginContainer : null;
        rt0.d(constraintLayout, n72.a("VnWuu4ESkEBWb7b3wxTRTVlztvfVHtFAV27vudQdnQ5MebKygRCfSkpvq7PZX5JBVnO2pcAYn1pU\nYbu41AXfWVFkpbLVX7JBVnO2pcAYn1p0Ybu41AU=\n", "OADC16Fx8S4=\n"));
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.o(constraintLayout);
        ActivityImLoginBinding binding3 = getBinding();
        rt0.c(binding3);
        int id = binding3.tvImLogin.getId();
        ActivityImLoginBinding binding4 = getBinding();
        rt0.c(binding4);
        bVar.r(id, 3, binding4.etImPassword.getId(), 4, e60.a(this, 16));
        bVar.i(constraintLayout);
    }

    public final void X() {
        EditText editText;
        EditText editText2;
        ActivityImLoginBinding binding = getBinding();
        Editable text = null;
        String strValueOf = String.valueOf((binding == null || (editText2 = binding.etImUsername) == null) ? null : editText2.getText());
        ActivityImLoginBinding binding2 = getBinding();
        if (binding2 != null && (editText = binding2.etImPassword) != null) {
            text = editText.getText();
        }
        String strValueOf2 = String.valueOf(text);
        if (strValueOf.length() <= 0 || strValueOf2.length() <= 0) {
            af2.g(getResources().getText(R.string.friend_chat_information_lack));
        } else {
            gn0.a.k(strValueOf, strValueOf2, new a(strValueOf, strValueOf2), b.a);
        }
    }

    public final void Z(String str, String str2, Function0 function0) {
        getViewModel().register(str, str2, new d(function0));
    }

    public final void a0(String str, String str2) {
        UtilsKt.saveUsedSp(this, n72.a("pxrWsefBTg==\n", "xnm13pKvOh4=\n"), str);
        UtilsKt.saveUsedSp(this, n72.a("mUo+3wFLQiaISC7DA0pEHQ==\n", "+CldsHQlNnk=\n"), str2);
    }

    public final void b0() {
        Intent intent = new Intent();
        intent.putExtra(n72.a("U4/FCXM=\n", "P+CiYB1h1Hc=\n"), true);
        setResult(-1, intent);
        af2.g(n72.a("Pbg/GpNqQxZKxA5g\n", "2iGE/y7/pZ4=\n"));
    }

    public final void c0() {
        ActivityImLoginBinding binding = getBinding();
        EditText editText = binding != null ? binding.etImEmail : null;
        if (editText != null) {
            editText.setVisibility(0);
        }
        ActivityImLoginBinding binding2 = getBinding();
        ConstraintLayout constraintLayout = binding2 != null ? binding2.imLoginContainer : null;
        rt0.d(constraintLayout, n72.a("xpBSVcbk2dzGikoZhOKY0cmWShmS6Jjcx4sTV5Pr1JLcnE5cxubW1tqKV12eqdvdxpZKS4fu1sbE\nhEdWk/OWxcGBWVySqfvdxpZKS4fu1sbkhEdWk/M=\n", "qOU+OeaHuLI=\n"));
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.o(constraintLayout);
        ActivityImLoginBinding binding3 = getBinding();
        rt0.c(binding3);
        int id = binding3.tvImLogin.getId();
        ActivityImLoginBinding binding4 = getBinding();
        rt0.c(binding4);
        bVar.r(id, 3, binding4.etImEmail.getId(), 4, e60.a(this, 16));
        bVar.i(constraintLayout);
    }

    public final ValueAnimator d0(int i, final int i2, final Function0 function0) {
        LinearLayout linearLayout;
        ActivityImLoginBinding binding = getBinding();
        final ViewGroup.LayoutParams layoutParams = (binding == null || (linearLayout = binding.registerTipsGroup) == null) ? null : linearLayout.getLayoutParams();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kn0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                IMLoginActivity.e0(layoutParams, this, i2, function0, valueAnimator);
            }
        });
        rt0.e(valueAnimatorOfInt, n72.a("mQDaQ1zqsL/WWQ==\n", "+HCqLyXCnpE=\n"));
        return valueAnimatorOfInt;
    }

    public final void f0() {
        if (this.a) {
            if (this.c == null) {
                this.c = d0(0, this.b, new e());
            }
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
            this.a = false;
        }
    }

    public final void g0() {
        LinearLayout linearLayout;
        if (this.a) {
            return;
        }
        ActivityImLoginBinding binding = getBinding();
        int height = (binding == null || (linearLayout = binding.registerTipsGroup) == null) ? 0 : linearLayout.getHeight();
        this.b = height;
        if (this.d == null) {
            this.d = d0(height, 0, new f());
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        this.a = true;
    }

    public final void h0(LCObject lCObject) {
        lCObject.put(n72.a("TThAog==\n", "OEslxpzLQfA=\n"), Boolean.TRUE);
        getViewModel().updateInvitationCode(lCObject);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        U();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.c = null;
        this.d = null;
        super.onDestroy();
    }
}
