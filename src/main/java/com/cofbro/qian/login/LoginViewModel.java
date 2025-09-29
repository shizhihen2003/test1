package com.cofbro.qian.login;

import androidx.lifecycle.ViewModelKt;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.hymvvmutils.base.ResponseMutableLiveData;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Response;

/* loaded from: classes.dex */
public class LoginViewModel extends BaseViewModel<LoginRepository> {
    private final ResponseMutableLiveData<Response> loginLiveData = new ResponseMutableLiveData<>();
    private static final String LOGIN_MESSAGE = n72.a("0xODYdxgyAiZ\n", "NIo4hGH1LLA=\n");
    public static final a Companion = new a(null);

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        public static final class a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, fx fxVar) {
                super(1, fxVar);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new a(this.b, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("GzD2E66x1q9fI/8M+6jcqFgz/xnht9yvXzj0CeGu3KhYJvML5uXa4Ao+7wvnq9w=\n", "eFGaf47FuY8=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1Var.d(this.b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return LoginViewModel.this.new b(this.c, fxVar);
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
                LoginRepository loginRepositoryAccess$getRepository = LoginViewModel.access$getRepository(LoginViewModel.this);
                ResponseMutableLiveData<Response> loginLiveData = LoginViewModel.this.getLoginLiveData();
                String strA = n72.a("lShVDm8B9Z7f\n", "crHu69KUESY=\n");
                a aVar = new a(this.c, null);
                this.a = 1;
                if (LoginRepository.login$default(loginRepositoryAccess$getRepository, loginLiveData, false, strA, aVar, this, 2, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("YuvnQA9qbZIm+O5fWnNnlSHo7kpAbGeSJuPlWkB1Z5Uh/eJYRz5h3XPl/lhGcGc=\n", "AYqLLC8eArI=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ LoginRepository access$getRepository(LoginViewModel loginViewModel) {
        return loginViewModel.getRepository();
    }

    public final ResponseMutableLiveData<Response> getLoginLiveData() {
        return this.loginLiveData;
    }

    public final void login(String str) {
        rt0.f(str, n72.a("umPM\n", "zxGgGXOvTeg=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new b(str, null), 2, null);
    }
}
