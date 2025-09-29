package com.cofbro.qian.home;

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
public final class HomeViewModel extends BaseViewModel<DefaultRepository> {
    private final ResponseMutableLiveData<Response> loadCourseListLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> signLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> userInfoLiveData = new ResponseMutableLiveData<>();

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* renamed from: com.cofbro.qian.home.HomeViewModel$a$a, reason: collision with other inner class name */
        public static final class C0057a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0057a(String str, fx fxVar) {
                super(1, fxVar);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((C0057a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new C0057a(this.b, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("zLDRc7PJFfqIo9hs5tAf/Y+z2Hn8zx/6iLjTafzWH/2PptRr+50Ztd2+yGv60x8=\n", "r9G9H5O9eto=\n"));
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
            return HomeViewModel.this.new a(this.c, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = HomeViewModel.access$getRepository(HomeViewModel.this);
                ResponseMutableLiveData<Response> loadCourseListLiveData = HomeViewModel.this.getLoadCourseListLiveData();
                C0057a c0057a = new C0057a(this.c, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, loadCourseListLiveData, false, null, c0057a, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("kemC17/79uTV+ovI6uL849Lqi93w/fzk1eGAzfDk/OPS/4fP96/6q4Dnm8/24fw=\n", "8ojuu5+PmcQ=\n"));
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
                    throw new IllegalStateException(n72.a("CEm87qXbdA9MWrXx8MJ+CEtKteTq3X4PTEG+9OrEfghLX7n27Y94QBlHpfbswX4=\n", "ayjQgoWvGy8=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return HomeViewModel.this.new b(this.c, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = HomeViewModel.access$getRepository(HomeViewModel.this);
                ResponseMutableLiveData<Response> userInfoLiveData = HomeViewModel.this.getUserInfoLiveData();
                a aVar = new a(this.c, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, userInfoLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("KlxDSTK3QDpuT0pWZ65KPWlfSkN9sUo6blRBU32oSj1pSkZReuNMdTtSWlF7rUo=\n", "ST0vJRLDLxo=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class c extends fa2 implements Function2 {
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
                    throw new IllegalStateException(n72.a("xvonr01F7KKC6S6wGFzmpYX5LqUCQ+aigvIltQJa5qWF7CK3BRHg7df0PrcEX+Y=\n", "pZtLw20xg4I=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return HomeViewModel.this.new c(this.c, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = HomeViewModel.access$getRepository(HomeViewModel.this);
                ResponseMutableLiveData<Response> signLiveData = HomeViewModel.this.getSignLiveData();
                a aVar = new a(this.c, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, signLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("oitaQOVhfLfmOFNfsHh2sOEoU0qqZ3a35iNYWqp+drDhPV9YrTVw+LMlQ1ise3Y=\n", "wUo2LMUVE5c=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ DefaultRepository access$getRepository(HomeViewModel homeViewModel) {
        return homeViewModel.getRepository();
    }

    public final ResponseMutableLiveData<Response> getLoadCourseListLiveData() {
        return this.loadCourseListLiveData;
    }

    public final ResponseMutableLiveData<Response> getSignLiveData() {
        return this.signLiveData;
    }

    public final ResponseMutableLiveData<Response> getUserInfoLiveData() {
        return this.userInfoLiveData;
    }

    public final void loadCourseList(String str) {
        rt0.f(str, n72.a("Dg8j\n", "e31PQjLamM4=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new a(str, null), 2, null);
    }

    public final void requestForUserInfo(String str) {
        rt0.f(str, n72.a("KvS5\n", "X4bVjmmrgs8=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new b(str, null), 2, null);
    }

    public final void signWithCamera(String str) {
        rt0.f(str, n72.a("UQYR\n", "JHR9ssVA58I=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new c(str, null), 2, null);
    }
}
