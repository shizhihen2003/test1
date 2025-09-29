package com.cofbro.qian.account.manager;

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
public final class AccountManagerViewModel extends BaseViewModel<DefaultRepository> {
    private final ResponseMutableLiveData<Response> loginLiveData = new ResponseMutableLiveData<>();

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* renamed from: com.cofbro.qian.account.manager.AccountManagerViewModel$a$a, reason: collision with other inner class name */
        public static final class C0054a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0054a(String str, fx fxVar) {
                super(1, fxVar);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((C0054a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new C0054a(this.b, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("dKfKUJk5StUwtMNPzCBA0jekw1rWP0DVMK/IStYmQNI3sc9I0W1GmmWp00jQI0A=\n", "F8amPLlNJfU=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1Var.d(this.b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return AccountManagerViewModel.this.new a(this.c, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = AccountManagerViewModel.access$getRepository(AccountManagerViewModel.this);
                ResponseMutableLiveData<Response> loginLiveData = AccountManagerViewModel.this.getLoginLiveData();
                C0054a c0054a = new C0054a(this.c, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, loginLiveData, false, null, c0054a, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("SZ/pgYqBUagNjOCe35hbrwqc4IvFh1uoDZfrm8WeW68KieyZwtVd51iR8JnDm1s=\n", "Kv6F7ar1Pog=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ DefaultRepository access$getRepository(AccountManagerViewModel accountManagerViewModel) {
        return accountManagerViewModel.getRepository();
    }

    public final ResponseMutableLiveData<Response> getLoginLiveData() {
        return this.loginLiveData;
    }

    public final void login(String str) {
        rt0.f(str, n72.a("W9GJ\n", "LqPlxciubCY=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new a(str, null), 2, null);
    }
}
