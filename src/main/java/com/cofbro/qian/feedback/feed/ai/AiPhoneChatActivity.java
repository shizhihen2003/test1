package com.cofbro.qian.feedback.feed.ai;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.LottieAnimationView;
import com.cofbro.hymvvmutils.base.BaseActivity;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ActivityAiPhoneChatBinding;
import com.cofbro.qian.feedback.feed.ai.AiPhoneChatActivity;
import com.cofbro.qian.view.LineWaveVoiceView;
import defpackage.a71;
import defpackage.af2;
import defpackage.cg;
import defpackage.eg;
import defpackage.et0;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.qe2;
import defpackage.rt0;
import defpackage.tl2;
import defpackage.u01;
import defpackage.ut0;
import defpackage.vo2;
import defpackage.y52;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class AiPhoneChatActivity extends BaseActivity<AiPhoneChatViewModel, ActivityAiPhoneChatBinding> {
    public boolean c;
    public ObjectAnimator e;
    public ObjectAnimator f;
    public boolean g;
    public int a = -1;
    public boolean b = true;
    public boolean d = true;

    public static final class a extends fa2 implements Function2 {
        public int a;

        public a(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new a(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            LineWaveVoiceView lineWaveVoiceView;
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("VgxJ/g0eEYgSH0DhWAcbjxUPQPRCGBuIEgRL5EIBG48VGkzmRUodx0cCUOZEBBs=\n", "NW0lki1qfqg=\n"));
            }
            oy1.b(obj);
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            if (activityAiPhoneChatBindingP != null && (lineWaveVoiceView = activityAiPhoneChatBindingP.aiVoiceView) != null) {
                lineWaveVoiceView.j();
            }
            ObjectAnimator objectAnimator = AiPhoneChatActivity.this.f;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = AiPhoneChatActivity.this.e;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            AiPhoneChatActivity.this.e = null;
            AiPhoneChatActivity.this.f = null;
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP2 = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            ConstraintLayout constraintLayout = activityAiPhoneChatBindingP2 != null ? activityAiPhoneChatBindingP2.aiVoiceContainer : null;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            return pi2.a;
        }
    }

    public static final class b extends fa2 implements Function2 {
        public int a;

        public b(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new b(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((b) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("3KInKPfwPWaYsS43ouk3YZ+hLiK49jdmmKolMrjvN2GftCIwv6QxKc2sPjC+6jc=\n", "v8NLRNeEUkY=\n"));
            }
            oy1.b(obj);
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            TextView textView = activityAiPhoneChatBindingP != null ? activityAiPhoneChatBindingP.tvChatStatus : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            return pi2.a;
        }
    }

    public static final class c extends fa2 implements Function2 {
        public int a;

        public c(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new c(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((c) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("tUuKyUAkXanxWIPWFT1XrvZIg8MPIlep8UOI0w87V672XY/RCHBR5qRFk9EJPlc=\n", "1irmpWBQMok=\n"));
            }
            oy1.b(obj);
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            LottieAnimationView lottieAnimationView = activityAiPhoneChatBindingP != null ? activityAiPhoneChatBindingP.thinking : null;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function0 {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m9invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m9invoke() {
            AiPhoneChatActivity aiPhoneChatActivity = AiPhoneChatActivity.this;
            aiPhoneChatActivity.t0(AiPhoneChatActivity.Q(aiPhoneChatActivity).getAppKey(), AiPhoneChatActivity.Q(AiPhoneChatActivity.this).getAkSecret(), AiPhoneChatActivity.Q(AiPhoneChatActivity.this).getAkId(), AiPhoneChatActivity.Q(AiPhoneChatActivity.this).getToken());
        }
    }

    public static final class e extends u01 implements Function1 {
        public static final e a = new e();

        public e() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("CXQ=\n", "YAAPUjk6nKA=\n"));
            af2.g(n72.a("eCku3nPl9m/7wvfeWMJqtDU=\n", "kKeZO/xzggA=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class f extends u01 implements Function1 {
        public f() {
            super(1);
        }

        public final void a(double d) {
            LineWaveVoiceView lineWaveVoiceView;
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            if (activityAiPhoneChatBindingP == null || (lineWaveVoiceView = activityAiPhoneChatBindingP.aiVoiceView) == null) {
                return;
            }
            lineWaveVoiceView.b(d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).doubleValue());
            return pi2.a;
        }
    }

    public static final class g extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ AiPhoneChatActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiPhoneChatActivity aiPhoneChatActivity, fx fxVar) {
                super(2, fxVar);
                this.b = aiPhoneChatActivity;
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
                    throw new IllegalStateException(n72.a("EiH8Yrt8RPZWMvV97mVO8VEi9Wj0ek72Vin+ePRjTvFRN/l68yhIuQMv5XryZk4=\n", "cUCQDpsIK9Y=\n"));
                }
                oy1.b(obj);
                this.b.B0();
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, String str3, String str4, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new g(this.c, this.d, this.e, this.f, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((g) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                y52.a.i(AiPhoneChatActivity.this, this.c, this.d, this.e, this.f);
                a71 a71VarC = q40.c();
                a aVar = new a(AiPhoneChatActivity.this, null);
                this.a = 1;
                if (cg.e(a71VarC, aVar, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("ctuw76s6rPg2yLnw/iOm/zHYueXkPKb4NtOy9eQlpv8xzbX3426gt2PVqffiIKY=\n", "Ebrcg4tOw9g=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class h extends u01 implements Function2 {
        public h() {
            super(2);
        }

        public final void a(String str, String str2) {
            if (AiPhoneChatActivity.this.g) {
                AiPhoneChatActivity.this.d = true;
                AiPhoneChatActivity.this.b = true;
                return;
            }
            if (str == null) {
                if (str2 != null) {
                    AiPhoneChatActivity.this.G0();
                    AiPhoneChatActivity.this.d = true;
                    AiPhoneChatActivity.this.b = true;
                    AiPhoneChatActivity.this.B0();
                    af2.g(str2);
                    return;
                }
                return;
            }
            if (str.length() == 0) {
                AiPhoneChatActivity.this.g = true;
                AiPhoneChatActivity.this.d = true;
                AiPhoneChatActivity.this.G0();
            } else {
                AiPhoneChatActivity.this.E0(n72.a("jArQpte7a2v3T/PAr6sg\n", "aqdzQ0sTjes=\n"));
                AiPhoneChatActivity.this.c = true;
                AiPhoneChatActivity.this.G0();
                AiPhoneChatActivity.this.v0(str);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) obj, (String) obj2);
            return pi2.a;
        }
    }

    public static final class i extends u01 implements Function1 {
        public i() {
            super(1);
        }

        public final void a(double d) {
            LineWaveVoiceView lineWaveVoiceView;
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            if (activityAiPhoneChatBindingP == null || (lineWaveVoiceView = activityAiPhoneChatBindingP.userVoiceView) == null) {
                return;
            }
            lineWaveVoiceView.b(d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).doubleValue());
            return pi2.a;
        }
    }

    public static final class j extends u01 implements Function0 {
        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m10invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m10invoke() {
            AiPhoneChatActivity.this.C0();
        }
    }

    public static final class k extends fa2 implements Function2 {
        public int a;

        public k(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return new k(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((k) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("zrnVc27DA8iKqtxsO9oJz4263HkhxQnIirHXaSHcCc+Nr9BrJpcPh9+3zGsn2Qk=\n", "rdi5H063bOg=\n"));
            }
            oy1.b(obj);
            y52.a.o();
            return pi2.a;
        }
    }

    public static final class l extends u01 implements Function1 {

        public static final class a extends u01 implements Function0 {
            public final /* synthetic */ AiPhoneChatActivity a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiPhoneChatActivity aiPhoneChatActivity) {
                super(0);
                this.a = aiPhoneChatActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m11invoke();
                return pi2.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m11invoke() {
                this.a.c = false;
                this.a.D0();
                this.a.G0();
                this.a.m0();
                this.a.w0();
            }
        }

        public static final class b extends u01 implements Function0 {
            public final /* synthetic */ AiPhoneChatActivity a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AiPhoneChatActivity aiPhoneChatActivity) {
                super(0);
                this.a = aiPhoneChatActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m12invoke();
                return pi2.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m12invoke() {
                this.a.d = true;
                this.a.b = true;
                this.a.k0();
                if (this.a.g) {
                    return;
                }
                this.a.B0();
            }
        }

        public l() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("16w=\n", "vtg6RbWjF44=\n"));
            AiPhoneChatViewModel aiPhoneChatViewModelQ = AiPhoneChatActivity.Q(AiPhoneChatActivity.this);
            AiPhoneChatActivity aiPhoneChatActivity = AiPhoneChatActivity.this;
            aiPhoneChatViewModelQ.translateToVoice(aiPhoneChatActivity, str, new a(aiPhoneChatActivity), new b(AiPhoneChatActivity.this));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class m extends u01 implements Function1 {
        public m() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("7lI=\n", "hybG8+0Dpg8=\n"));
            AiPhoneChatActivity.this.d = true;
            AiPhoneChatActivity.this.b = true;
            AiPhoneChatActivity.this.c = false;
            AiPhoneChatActivity.this.D0();
            AiPhoneChatActivity.this.G0();
            AiPhoneChatActivity.this.B0();
            af2.g(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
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
            return AiPhoneChatActivity.this.new n(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((n) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            LineWaveVoiceView lineWaveVoiceView;
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("Jki1i0CPB8piW7yUFZYNzWVLvIEPiQ3KYkC3kQ+QDc1lXrCTCNsLhTdGrJMJlQ0=\n", "RSnZ52D7aOo=\n"));
            }
            oy1.b(obj);
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            ConstraintLayout constraintLayout = activityAiPhoneChatBindingP != null ? activityAiPhoneChatBindingP.aiVoiceContainer : null;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            AiPhoneChatActivity.this.e = ObjectAnimator.ofFloat(constraintLayout, n72.a("wrgyTvqy\n", "sdtTIp/qZiM=\n"), 0.9f, 1.1f);
            AiPhoneChatActivity.this.f = ObjectAnimator.ofFloat(constraintLayout, n72.a("Q6Ur/Dct\n", "MMZKkFJ08Wk=\n"), 0.9f, 1.1f);
            ObjectAnimator objectAnimator = AiPhoneChatActivity.this.e;
            if (objectAnimator != null) {
                objectAnimator.setDuration(1000L);
            }
            ObjectAnimator objectAnimator2 = AiPhoneChatActivity.this.f;
            if (objectAnimator2 != null) {
                objectAnimator2.setDuration(1000L);
            }
            ObjectAnimator objectAnimator3 = AiPhoneChatActivity.this.e;
            if (objectAnimator3 != null) {
                objectAnimator3.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator4 = AiPhoneChatActivity.this.f;
            if (objectAnimator4 != null) {
                objectAnimator4.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator5 = AiPhoneChatActivity.this.e;
            if (objectAnimator5 != null) {
                objectAnimator5.setRepeatMode(2);
            }
            ObjectAnimator objectAnimator6 = AiPhoneChatActivity.this.f;
            if (objectAnimator6 != null) {
                objectAnimator6.setRepeatMode(2);
            }
            ObjectAnimator objectAnimator7 = AiPhoneChatActivity.this.e;
            if (objectAnimator7 != null) {
                objectAnimator7.setInterpolator(new AccelerateDecelerateInterpolator());
            }
            ObjectAnimator objectAnimator8 = AiPhoneChatActivity.this.f;
            if (objectAnimator8 != null) {
                objectAnimator8.setInterpolator(new AccelerateDecelerateInterpolator());
            }
            ObjectAnimator objectAnimator9 = AiPhoneChatActivity.this.e;
            if (objectAnimator9 != null) {
                objectAnimator9.start();
            }
            ObjectAnimator objectAnimator10 = AiPhoneChatActivity.this.f;
            if (objectAnimator10 != null) {
                objectAnimator10.start();
            }
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP2 = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            if (activityAiPhoneChatBindingP2 != null && (lineWaveVoiceView = activityAiPhoneChatBindingP2.aiVoiceView) != null) {
                lineWaveVoiceView.i();
            }
            return pi2.a;
        }
    }

    public static final class o extends fa2 implements Function2 {
        public int a;

        public o(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new o(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((o) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("CkYXTaeJcBtOVR5S8pB6HElFHkfoj3obTk4VV+iWehxJUBJV7918VBtIDlXuk3o=\n", "aSd7IYf9Hzs=\n"));
            }
            oy1.b(obj);
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            TextView textView = activityAiPhoneChatBindingP != null ? activityAiPhoneChatBindingP.tvChatStatus : null;
            if (textView != null) {
                textView.setVisibility(0);
            }
            return pi2.a;
        }
    }

    public static final class p extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;
        public final /* synthetic */ AiPhoneChatActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(qe2 qe2Var, AiPhoneChatActivity aiPhoneChatActivity) {
            super(1);
            this.a = qe2Var;
            this.b = aiPhoneChatActivity;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("YGQ=\n", "CRADaFuJLrg=\n"));
            this.a.dismiss();
            this.b.finish();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class q extends u01 implements Function1 {
        public final /* synthetic */ qe2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(qe2 qe2Var) {
            super(1);
            this.a = qe2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("Kno=\n", "Qw6RHKqRvco=\n"));
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class r extends fa2 implements Function2 {
        public int a;

        public r(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new r(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((r) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            LottieAnimationView lottieAnimationView;
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("cDRYGOXPnUc0J1EHsNaXQDM3URKqyZdHNDxaAqrQl0AzIl0ArZuRCGE6QQCs1Zc=\n", "E1U0dMW78mc=\n"));
            }
            oy1.b(obj);
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            if (activityAiPhoneChatBindingP != null && (lottieAnimationView = activityAiPhoneChatBindingP.thinking) != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(lottieAnimationView, n72.a("GcUd9kW3\n", "aqZ8miDvTNE=\n"), 0.3f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(lottieAnimationView, n72.a("dEtkQdF5\n", "BygFLbQgpIo=\n"), 0.3f, 1.0f);
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat2.setDuration(500L);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat.start();
                objectAnimatorOfFloat2.start();
                lottieAnimationView.setVisibility(0);
            }
            return pi2.a;
        }
    }

    public static final class s extends fa2 implements Function2 {
        public int a;

        public s(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new s(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((s) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            LineWaveVoiceView lineWaveVoiceView;
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("k4I2JR7fZfDXkT86S8Zv99CBPy9R2W/w14o0P1HAb/fQlDM9Votpv4KMLz1XxW8=\n", "8ONaST6rCtA=\n"));
            }
            oy1.b(obj);
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            LineWaveVoiceView lineWaveVoiceView2 = activityAiPhoneChatBindingP != null ? activityAiPhoneChatBindingP.userVoiceView : null;
            if (lineWaveVoiceView2 != null) {
                lineWaveVoiceView2.setVisibility(0);
            }
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP2 = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            if (activityAiPhoneChatBindingP2 != null && (lineWaveVoiceView = activityAiPhoneChatBindingP2.userVoiceView) != null) {
                lineWaveVoiceView.i();
            }
            return pi2.a;
        }
    }

    public static final class t extends fa2 implements Function2 {
        public int a;

        public t(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new t(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((t) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("tsY6yZHE+Lvy1TPWxN3yvPXFM8PewvK78s44097b8rz10D/R2ZD09KfII9HY3vI=\n", "1adWpbGwl5s=\n"));
            }
            oy1.b(obj);
            y52.a.n();
            AiPhoneChatActivity.this.d = false;
            AiPhoneChatActivity.this.b = false;
            return pi2.a;
        }
    }

    public static final class u extends fa2 implements Function2 {
        public int a;

        public u(fx fxVar) {
            super(2, fxVar);
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new u(fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((u) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("Dm6uS+edcG5KfadUsoR6aU1tp0Gom3puSmasUaiCemlNeKtTr8l8IR9gt1Ouh3o=\n", "bQ/CJ8fpH04=\n"));
            }
            oy1.b(obj);
            AiPhoneChatActivity.this.G0();
            AiPhoneChatActivity.this.l0();
            return pi2.a;
        }
    }

    public static final class v extends u01 implements Function0 {
        public static final v a = new v();

        public v() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m13invoke() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m13invoke();
            return pi2.a;
        }
    }

    public static final class w extends u01 implements Function0 {
        public static final w a = new w();

        public w() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m14invoke() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m14invoke();
            return pi2.a;
        }
    }

    public static final class x extends u01 implements Function1 {
        public static final x a = new x();

        public x() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("/r4=\n", "l8rCGjaC7JQ=\n"));
            af2.g(n72.a("oWiwDRBcuai1cbgJAAO5\n", "1BjUbGQ5mc4=\n") + str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class y extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AiPhoneChatActivity.this.new y(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((y) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("ATk+oZVGUbZFKje+wF9bsUI6N6vaQFu2RTE8u9pZW7FCLzu53RJd+RA3J7ncXFs=\n", "YlhSzbUyPpY=\n"));
            }
            oy1.b(obj);
            AiPhoneChatActivity.this.x0();
            ActivityAiPhoneChatBinding activityAiPhoneChatBindingP = AiPhoneChatActivity.P(AiPhoneChatActivity.this);
            TextView textView = activityAiPhoneChatBindingP != null ? activityAiPhoneChatBindingP.tvChatStatus : null;
            if (textView != null) {
                textView.setText(this.c);
            }
            return pi2.a;
        }
    }

    private final void H0() {
        Object systemService = getSystemService(n72.a("eZshoHLXQKk=\n", "D/JD0hOjL9s=\n"));
        rt0.d(systemService, n72.a("TH2EGU7iE+VMZ5xVDORS6EN7nFUa7lLlTWbFGxvtHqtWcZgQTuAc71BngRFA7gGldGGKBw/1Hfk=\n", "IgjodW6Bcos=\n"));
        ((Vibrator) systemService).vibrate(50L);
    }

    public static final /* synthetic */ ActivityAiPhoneChatBinding P(AiPhoneChatActivity aiPhoneChatActivity) {
        return aiPhoneChatActivity.getBinding();
    }

    public static final /* synthetic */ AiPhoneChatViewModel Q(AiPhoneChatActivity aiPhoneChatActivity) {
        return aiPhoneChatActivity.getViewModel();
    }

    public static final void j0(AiPhoneChatActivity aiPhoneChatActivity) {
        et0 et0VarG;
        rt0.f(aiPhoneChatActivity, n72.a("cysu1zAb\n", "B0NHpBQrct0=\n"));
        vo2 vo2VarI = tl2.I(aiPhoneChatActivity.getWindow().getDecorView());
        aiPhoneChatActivity.F0((vo2VarI == null || (et0VarG = vo2VarI.g(vo2.m.d())) == null) ? 0 : et0VarG.d);
    }

    private final void q0() {
        ImageView imageView;
        ImageView imageView2;
        ActivityAiPhoneChatBinding binding = getBinding();
        if (binding != null && (imageView2 = binding.ivChatFinish) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: n3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiPhoneChatActivity.r0(this.a, view);
                }
            });
        }
        ActivityAiPhoneChatBinding binding2 = getBinding();
        if (binding2 == null || (imageView = binding2.ivChatControl) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: o3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiPhoneChatActivity.s0(this.a, view);
            }
        });
    }

    public static final void r0(AiPhoneChatActivity aiPhoneChatActivity, View view) {
        rt0.f(aiPhoneChatActivity, n72.a("oZ5XImBQ\n", "1fY+UURg9Gc=\n"));
        aiPhoneChatActivity.y0();
    }

    public static final void s0(AiPhoneChatActivity aiPhoneChatActivity, View view) {
        rt0.f(aiPhoneChatActivity, n72.a("wSw2QgbJ\n", "tURfMSL5Wis=\n"));
        aiPhoneChatActivity.H0();
        aiPhoneChatActivity.x0();
        rt0.d(view, n72.a("LY2PtsnyIyUtl5f6i/RiKCKLl/qd/mIlLJbOtJz9Lms3gZO/yfAsLzGXir7H5isvJJ2X9KD8Iywm\nroq/ng==\n", "Q/jj2umRQks=\n"));
        ImageView imageView = (ImageView) view;
        if (aiPhoneChatActivity.g) {
            imageView.setImageDrawable(aiPhoneChatActivity.getResources().getDrawable(R.drawable.ic_action_stop, null));
            aiPhoneChatActivity.B0();
        } else {
            imageView.setImageDrawable(aiPhoneChatActivity.getResources().getDrawable(R.drawable.ic_action_start, null));
            aiPhoneChatActivity.u0();
        }
        aiPhoneChatActivity.g = !aiPhoneChatActivity.g;
    }

    private final void y() {
        o0();
        p0();
        q0();
    }

    public final void A0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new s(null), 2, null);
    }

    public final void B0() {
        if (this.a <= 0) {
            af2.g(n72.a("ezAp9s8CYvY/XxWilyw2vQoRZbz+dDjWdhY39OoVYs07XAaflAYhJA==\n", "nrmAEnKbhFo=\n"));
            return;
        }
        if (this.d && this.b) {
            eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new t(null), 2, null);
            A0();
            E0(n72.a("VuM2x7sTIqscYLsM\n", "sE6VIie7xzs=\n"));
        } else {
            G0();
            m0();
        }
        getViewModel().resumeMediaPlayer();
    }

    public final void C0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new u(null), 2, null);
    }

    public final void D0() {
        AiPhoneChatViewModel viewModel = getViewModel();
        int i2 = this.a - 1;
        this.a = i2;
        viewModel.updateAiChatCount(i2, v.a, w.a, x.a);
    }

    public final void E0(String str) {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new y(str, null), 2, null);
    }

    public final void F0(int i2) {
        ConstraintLayout root;
        if (i2 > 80) {
            ActivityAiPhoneChatBinding binding = getBinding();
            ViewGroup.LayoutParams layoutParams = (binding == null || (root = binding.getRoot()) == null) ? null : root.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i2;
            }
            ActivityAiPhoneChatBinding binding2 = getBinding();
            ConstraintLayout root2 = binding2 != null ? binding2.getRoot() : null;
            if (root2 == null) {
                return;
            }
            root2.setLayoutParams(marginLayoutParams);
        }
    }

    public final void G0() {
        if (this.c) {
            z0();
        } else {
            n0();
        }
    }

    public final void i0() {
        ConstraintLayout root;
        ActivityAiPhoneChatBinding binding = getBinding();
        if (binding == null || (root = binding.getRoot()) == null) {
            return;
        }
        root.post(new Runnable() { // from class: p3
            @Override // java.lang.Runnable
            public final void run() {
                AiPhoneChatActivity.j0(this.a);
            }
        });
    }

    public final void k0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new a(null), 2, null);
    }

    public final void l0() {
        LineWaveVoiceView lineWaveVoiceView;
        ActivityAiPhoneChatBinding binding = getBinding();
        if (binding != null && (lineWaveVoiceView = binding.userVoiceView) != null) {
            lineWaveVoiceView.j();
        }
        ActivityAiPhoneChatBinding binding2 = getBinding();
        LineWaveVoiceView lineWaveVoiceView2 = binding2 != null ? binding2.userVoiceView : null;
        if (lineWaveVoiceView2 == null) {
            return;
        }
        lineWaveVoiceView2.setVisibility(8);
    }

    public final void m0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new b(null), 2, null);
    }

    public final void n0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new c(null), 2, null);
    }

    public final void o0() {
        this.a = getIntent().getIntExtra(n72.a("7OnpRbTDDin5w9RVq8I=\n", "jYC7IMW2a1o=\n"), -1);
    }

    @Override // com.cofbro.hymvvmutils.base.BaseActivity
    public void onActivityCreated(Bundle bundle) {
        i0();
        y52.a.b(this);
        y();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        y0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        y52.a.c();
        getViewModel().doDestroy();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws IllegalStateException {
        y52.a.d();
        super.onStop();
    }

    public final void p0() {
        getViewModel().initEngine(new d(), e.a);
        getViewModel().setOnDbUpdateCallback(new f());
    }

    public final void t0(String str, String str2, String str3, String str4) {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new g(str, str2, str3, str4, null), 2, null);
        y52 y52Var = y52.a;
        y52Var.l(new h());
        y52Var.m(new i());
        y52Var.k(new j());
    }

    public final void u0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.b(), null, new k(null), 2, null);
        G0();
        E0(n72.a("q18PGeJFMNHuOBJx\n", "TN22/GX+1lA=\n"));
        l0();
        getViewModel().pauseMediaPlayer();
    }

    public final void v0(String str) {
        getViewModel().requestToAi(str, new l(), new m());
    }

    public final void w0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new n(null), 2, null);
    }

    public final void x0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new o(null), 2, null);
    }

    public final void y0() {
        qe2 qe2Var = new qe2(this);
        qe2Var.show();
        qe2Var.i(n72.a("I7j9sVS29PJE/NTjH4KKnXiG\n", "xBlTWfoSHXI=\n"));
        qe2Var.f(n72.a("w4UUl/X7cpSB7jzwsdIg37eLWcDbsAm8wJIal87Rc7q/7xPtscUN1ZmYVfDUsB2AwJcyn+jZcruv\n4hjZvPsq35iSWcDSsSK3wbsmlOvIf5e95Dzy\n", "JQe8cFRVmjo=\n"));
        qe2Var.h(new p(qe2Var, this));
        qe2Var.g(new q(qe2Var));
    }

    public final void z0() {
        eg.b(LifecycleOwnerKt.getLifecycleScope(this), q40.c(), null, new r(null), 2, null);
    }
}
