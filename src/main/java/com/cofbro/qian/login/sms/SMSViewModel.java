package com.cofbro.qian.login.sms;

import androidx.lifecycle.ViewModelKt;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.hymvvmutils.base.ResponseMutableLiveData;
import com.cofbro.qian.utils.DefaultRepository;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pd1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.ut0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class SMSViewModel extends BaseViewModel<DefaultRepository> {
    private ResponseMutableLiveData<Response> smsSendLiveData = new ResponseMutableLiveData<>();
    private ResponseMutableLiveData<Response> loginLiveData = new ResponseMutableLiveData<>();

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        /* renamed from: com.cofbro.qian.login.sms.SMSViewModel$a$a, reason: collision with other inner class name */
        public static final class C0062a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0062a(String str, String str2, fx fxVar) {
                super(1, fxVar);
                this.b = str;
                this.c = str2;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((C0062a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new C0062a(this.b, this.c, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("z3chJAYWdhaLZCg7Uw98EYx0KC5JEHwWi38jPkkJfBGMYSQ8TkJ6Wd55ODxPDHw=\n", "rBZNSCZiGTY=\n"));
                }
                oy1.b(obj);
                return pd1.a.i(this.b, this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = str2;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return SMSViewModel.this.new a(this.c, this.d, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = SMSViewModel.access$getRepository(SMSViewModel.this);
                ResponseMutableLiveData<Response> loginLiveData = SMSViewModel.this.getLoginLiveData();
                C0062a c0062a = new C0062a(this.c, this.d, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, loginLiveData, false, null, c0062a, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("YImpb9nhmNQkmqBwjPiS0yOKoGWW55LUJIGrdZb+ktMjn6x3kbWUm3GHsHeQ+5I=\n", "A+jFA/mV9/Q=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class b extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        public static final class a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, fx fxVar) {
                super(1, fxVar);
                this.b = str;
                this.c = str2;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new a(this.b, this.c, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("lT/sZZa3GYvRLOV6w64TjNY85W/ZsROL0Tfuf9moE4zWKel93uMVxIQx9X3frRM=\n", "9l6ACbbDdqs=\n"));
                }
                oy1.b(obj);
                return pd1.a.i(this.b, this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = str2;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return SMSViewModel.this.new b(this.c, this.d, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((b) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                DefaultRepository defaultRepositoryAccess$getRepository = SMSViewModel.access$getRepository(SMSViewModel.this);
                ResponseMutableLiveData<Response> smsSendLiveData = SMSViewModel.this.getSmsSendLiveData();
                a aVar = new a(this.c, this.d, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, smsSendLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("kwlbwTVx8yvXGlLeYGj5LNAKUst6d/kr1wFZ23pu+SzQH17ZfSX/ZIIHQtl8a/k=\n", "8Gg3rRUFnAs=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ DefaultRepository access$getRepository(SMSViewModel sMSViewModel) {
        return sMSViewModel.getRepository();
    }

    public final ResponseMutableLiveData<Response> getLoginLiveData() {
        return this.loginLiveData;
    }

    public final ResponseMutableLiveData<Response> getSmsSendLiveData() {
        return this.smsSendLiveData;
    }

    public final void login(String str, String str2) {
        rt0.f(str, n72.a("smB2\n", "xxIaBNVQaJA=\n"));
        rt0.f(str2, n72.a("aTwcitFPR/VlNA==\n", "C1N484I7NZw=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new a(str2, str, null), 2, null);
    }

    public final void sendSMS(String str, String str2) {
        rt0.f(str, n72.a("jbQy\n", "+MZeTobdPYM=\n"));
        rt0.f(str2, n72.a("MgXc049vVzA+DQ==\n", "UGq4qtwbJVk=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new b(str2, str, null), 2, null);
    }

    public final void setLoginLiveData(ResponseMutableLiveData<Response> responseMutableLiveData) {
        rt0.f(responseMutableLiveData, n72.a("88rS6bCQ3w==\n", "z7m3nZ2v4ZY=\n"));
        this.loginLiveData = responseMutableLiveData;
    }

    public final void setSmsSendLiveData(ResponseMutableLiveData<Response> responseMutableLiveData) {
        rt0.f(responseMutableLiveData, n72.a("UtyCMyw78Q==\n", "bq/nRwEEz4c=\n"));
        this.smsSendLiveData = responseMutableLiveData;
    }
}
