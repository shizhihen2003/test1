package com.cofbro.qian.splash;

import androidx.lifecycle.ViewModelKt;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.hymvvmutils.base.ResponseMutableLiveData;
import com.cofbro.qian.utils.DefaultRepository;
import defpackage.di2;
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
public final class SplashViewModel extends BaseViewModel<DefaultRepository> {
    private final ResponseMutableLiveData<Response> cookieValidLiveData = new ResponseMutableLiveData<>();

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* renamed from: com.cofbro.qian.splash.SplashViewModel$a$a, reason: collision with other inner class name */
        public static final class C0074a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0074a(String str, fx fxVar) {
                super(1, fxVar);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((C0074a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new C0074a(this.b, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("whGtIrZL1CGGAqQ941LeJoESpCj5Td4hhhmvOPlU3iaBB6g6/h/YbtMftDr/Ud4=\n", "oXDBTpY/uwE=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1Var.a(di2.a.A(), this.b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return SplashViewModel.this.new a(this.c, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = SplashViewModel.access$getRepository(SplashViewModel.this);
                ResponseMutableLiveData<Response> cookieValidLiveData = SplashViewModel.this.getCookieValidLiveData();
                C0074a c0074a = new C0074a(this.c, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, cookieValidLiveData, false, null, c0074a, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("/iO+YPR4QSK6MLd/oWFLJb0gt2q7fksiuiu8ertnSyW9Nbt4vCxNbe8tp3i9Yks=\n", "nULSDNQMLgI=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ DefaultRepository access$getRepository(SplashViewModel splashViewModel) {
        return splashViewModel.getRepository();
    }

    public final void checkIfCookieValid(String str) {
        rt0.f(str, n72.a("DrGaylIE\n", "bd71oTthch8=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new a(str, null), 2, null);
    }

    public final ResponseMutableLiveData<Response> getCookieValidLiveData() {
        return this.cookieValidLiveData;
    }
}
