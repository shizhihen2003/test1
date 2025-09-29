package com.cofbro.qian.options;

import androidx.lifecycle.ViewModelKt;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.hymvvmutils.base.ResponseMutableLiveData;
import com.cofbro.qian.utils.DefaultRepository;
import defpackage.di2;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.hh;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pd1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.ut0;
import defpackage.y10;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class OptionsBoxViewModel extends BaseViewModel<DefaultRepository> {
    private final ResponseMutableLiveData<Response> signLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> quickAnswer = new ResponseMutableLiveData<>();

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* renamed from: com.cofbro.qian.options.OptionsBoxViewModel$a$a, reason: collision with other inner class name */
        public static final class C0067a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0067a(String str, fx fxVar) {
                super(1, fxVar);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((C0067a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new C0067a(this.b, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("t+4BhbtSBGzz/Qia7ksOa/TtCI/0VA5s8+YDn/RNDmv0+ASd8wYII6bgGJ3ySA4=\n", "1I9t6Zsma0w=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return OptionsBoxViewModel.this.new a(this.c, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = OptionsBoxViewModel.access$getRepository(OptionsBoxViewModel.this);
                ResponseMutableLiveData responseMutableLiveData = new ResponseMutableLiveData();
                C0067a c0067a = new C0067a(this.c, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, responseMutableLiveData, false, null, c0067a, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("/t1YrTYlHGC6zlGyYzwWZ73eUad5IxZgutVat3k6Fme9y121fnEQL+/TQbV/PxY=\n", "nbw0wRZRc0A=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class b extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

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
                    throw new IllegalStateException(n72.a("U5dTTyhckZMXhFpQfUWblBCUWkVnWpuTF59RVWdDm5QQgVZXYAid3EKZSldhRps=\n", "MPY/Iwgo/rM=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1.b(pd1Var, di2.a.k(this.b, this.c), null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return OptionsBoxViewModel.this.new b(this.c, fxVar);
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
                String strValueOf = String.valueOf(hh.a.d().get(n72.a("MiZE\n", "R08gh2J1Pjw=\n")));
                DefaultRepository defaultRepositoryAccess$getRepository = OptionsBoxViewModel.access$getRepository(OptionsBoxViewModel.this);
                ResponseMutableLiveData<Response> signLiveData = OptionsBoxViewModel.this.getSignLiveData();
                a aVar = new a(this.c, strValueOf, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, signLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("vrVzF4qYW8P6pnoI34FRxP22eh3FnlHD+r1xDcWHUcT9o3YPwsxXjK+7ag/DglE=\n", "3dQfe6rsNOM=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class c extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ long b;
        public final /* synthetic */ OptionsBoxViewModel c;
        public final /* synthetic */ String d;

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
                    throw new IllegalStateException(n72.a("8n7Gocmdgnm2bc++nISIfrF9z6uGm4h5tnbEu4aCiH6xaMO5gcmONuNw37mAh4g=\n", "kR+qzenp7Vk=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                di2 di2Var = di2.a;
                Request requestE = pd1Var.e(di2Var.s(this.b));
                n72.a("m3qo\n", "+BLRrwWf4tU=\n");
                StringBuilder sb = new StringBuilder();
                sb.append(n72.a("Jw6/zqo=\n", "UnzT9IrBP7w=\n"));
                sb.append(di2Var.s(this.b));
                return pd1Var.j(requestE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, OptionsBoxViewModel optionsBoxViewModel, String str, fx fxVar) {
            super(2, fxVar);
            this.b = j;
            this.c = optionsBoxViewModel;
            this.d = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return new c(this.b, this.c, this.d, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((c) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                long j = this.b;
                if (j > 0) {
                    this.a = 1;
                    if (y10.a(j, this) == objC) {
                        return objC;
                    }
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException(n72.a("33vBtQDOvzebaMiqVde1MJx4yL9PyLU3m3PDr0/RtTCcbcStSJqzeM512K1J1LU=\n", "vBqt2SC60Bc=\n"));
                    }
                    oy1.b(obj);
                    return pi2.a;
                }
                oy1.b(obj);
            }
            DefaultRepository defaultRepositoryAccess$getRepository = OptionsBoxViewModel.access$getRepository(this.c);
            ResponseMutableLiveData<Response> quickAnswer = this.c.getQuickAnswer();
            a aVar = new a(this.d, null);
            this.a = 2;
            if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, quickAnswer, false, null, aVar, this, 4, null) == objC) {
                return objC;
            }
            return pi2.a;
        }
    }

    public static final class d extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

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
                    throw new IllegalStateException(n72.a("yCnXOI0iyciMOt4n2DvDz4sq3jLCJMPIjCHVIsI9w8+LP9IgxXbFh9knziDEOMM=\n", "q0i7VK1Wpug=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1.b(pd1Var, di2.a.l(this.b, this.c), null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return OptionsBoxViewModel.this.new d(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((d) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                String strValueOf = String.valueOf(hh.a.d().get(n72.a("9eKt\n", "gIvJQZ0M7kg=\n")));
                DefaultRepository defaultRepositoryAccess$getRepository = OptionsBoxViewModel.access$getRepository(OptionsBoxViewModel.this);
                ResponseMutableLiveData<Response> signLiveData = OptionsBoxViewModel.this.getSignLiveData();
                a aVar = new a(this.c, strValueOf, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, signLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("cDfc0P/ia100JNXPqvthWjM01dqw5GFdND/eyrD9YVozIdnIt7ZnEmE5xci2+GE=\n", "E1awvN+WBH0=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ DefaultRepository access$getRepository(OptionsBoxViewModel optionsBoxViewModel) {
        return optionsBoxViewModel.getRepository();
    }

    public final ResponseMutableLiveData<Response> getQuickAnswer() {
        return this.quickAnswer;
    }

    public final ResponseMutableLiveData<Response> getSignLiveData() {
        return this.signLiveData;
    }

    public final void preQuickAnswer(String str) {
        rt0.f(str, n72.a("Ks3M\n", "X7+grgGXgFY=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new a(str, null), 2, null);
    }

    public final void preSign(String str) {
        rt0.f(str, n72.a("m1/z\n", "+jaXCpuEYDI=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new b(str, null), 2, null);
    }

    public final void quickAnswer(String str, long j) {
        rt0.f(str, n72.a("k4ME\n", "8upgblGLr+k=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new c(j, this, str, null), 2, null);
    }

    public final void sign(String str) {
        rt0.f(str, n72.a("kW+T\n", "8Ab35YRx+iU=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new d(str, null), 2, null);
    }
}
