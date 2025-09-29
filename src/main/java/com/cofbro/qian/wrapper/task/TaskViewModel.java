package com.cofbro.qian.wrapper.task;

import androidx.lifecycle.MutableLiveData;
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
import defpackage.u01;
import defpackage.ut0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class TaskViewModel extends BaseViewModel<TaskRepository> {
    private final ResponseMutableLiveData<Response> preSignLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> queryActiveTaskListLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> signTypeLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> signLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> signCodeLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> signTogetherLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> loginLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> analysisLiveData = new ResponseMutableLiveData<>();
    private final MutableLiveData<String> cookieSignLiveData = new MutableLiveData<>();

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
                throw new IllegalStateException(n72.a("BVnUwOuk0qlBSt3fvr3YrkZa3cqkotipQVHW2qS72K5GT9HYo/De5hRXzdiivtg=\n", "Zji4rMvQvYk=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
        }
    }

    public static final class b extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((b) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new b(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("1/45/YxLk3GT7TDi2VKZdpT9MPfDTZlxk/Y758NUmXaU6DzlxB+fPsbwIOXFUZk=\n", "tJ9Vkaw//FE=\n"));
            }
            oy1.b(obj);
            return pd1.a.j(this.b.length() == 0 ? pd1.b(pd1.a, this.c, null, 2, null) : pd1.a.a(this.c, this.b));
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void a(Response response) {
            rt0.f(response, n72.a("H4o=\n", "dv5vJvzlmeE=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Response) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {
        public static final d a = new d();

        public d() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("Y/E=\n", "CoUhwATk2eI=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class e extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, fx fxVar) {
            super(1, fxVar);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((e) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new e(this.b, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("u2uKmTvZ26r/eIOGbsDRrfhog5N039Gq/2OIg3TG0a34fY+Bc43X5aplk4Fyw9E=\n", "2Arm9RuttIo=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
        }
    }

    public static final class f extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, fx fxVar) {
            super(1, fxVar);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((f) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new f(this.b, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("JWamhn5kn+Bhda+ZK32V52Zlr4wxYpXgYW6knDF7ledmcKOeNjCTrzRov543fpU=\n", "RgfK6l4Q8MA=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
        }
    }

    public static final class g extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, fx fxVar) {
            super(1, fxVar);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((g) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new g(this.b, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("H7uw9HZdvexbqLnrI0S361y4uf45W7fsW7Oy7jlCt+tcrbXsPgmxow61qew/R7c=\n", "fNrcmFYp0sw=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
        }
    }

    public static final class h extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((h) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new h(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("cGVXOcaNbK00dl4mk5RmqjNmXjOJi2atNG1VI4mSZqozc1Ihjtlg4mFrTiGPl2Y=\n", "EwQ7Veb5A40=\n"));
            }
            oy1.b(obj);
            return pd1.a.j(this.b.length() == 0 ? pd1.b(pd1.a, this.c, null, 2, null) : pd1.a.a(this.c, this.b));
        }
    }

    public static final class i extends fa2 implements Function2 {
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
                    throw new IllegalStateException(n72.a("S7lwaNUNOzMPqnl3gBQxNAi6eWKaCzEzD7FycpoSMTQIr3VwnVk3fFq3aXCcFzE=\n", "KNgcBPV5VBM=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return TaskViewModel.this.new i(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((i) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                TaskRepository taskRepositoryAccess$getRepository = TaskViewModel.access$getRepository(TaskViewModel.this);
                ResponseMutableLiveData<Response> queryActiveTaskListLiveData = TaskViewModel.this.getQueryActiveTaskListLiveData();
                a aVar = new a(this.c, null);
                this.a = 1;
                if (TaskRepository.queryActiveTaskList$default(taskRepositoryAccess$getRepository, queryActiveTaskListLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("AO/W8HG5N71E/N/vJKA9ukPs3/o+vz29ROfU6j6mPbpD+dPoOe078hHhz+g4oz0=\n", "Y466nFHNWJ0=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class j extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((j) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new j(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("NeTCCgVU4l5x98sVUE3oWXbnywBKUuhecezAEEpL6Fl28scSTQDuESTq2xJMTug=\n", "VoWuZiUgjX4=\n"));
            }
            oy1.b(obj);
            return pd1.a.j(this.b.length() == 0 ? pd1.b(pd1.a, this.c, null, 2, null) : pd1.a.a(this.c, this.b));
        }
    }

    public static final class k extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, fx fxVar) {
            super(1, fxVar);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((k) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new k(this.b, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("3uVZvWUuweya9lCiMDfL653mULcqKMvsmu1bpyoxy+ud81ylLXrNo8/rQKUsNMs=\n", "vYQ10UVarsw=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
        }
    }

    public static final class l extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, String str2, fx fxVar) {
            super(1, fxVar);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((l) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new l(this.b, this.c, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("ta4LD8H3iwzxvQIQlO6BC/atAgWO8YEM8aYJFY7ogQv2uA4XiaOHQ6SgEheI7YE=\n", "1s9nY+GD5Cw=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1Var.a(this.b, this.c));
        }
    }

    public static final class m extends fa2 implements Function2 {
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
                    throw new IllegalStateException(n72.a("gvgadSyfNCfG6xNqeYY+IMH7E39jmT4nxvAYb2OAPiDB7h9tZMs4aJP2A21lhT4=\n", "4Zl2GQzrWwc=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.j(pd1Var.d(this.b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return TaskViewModel.this.new m(this.c, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((m) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                TaskRepository taskRepositoryAccess$getRepository = TaskViewModel.access$getRepository(TaskViewModel.this);
                ResponseMutableLiveData<Response> loginLiveData = TaskViewModel.this.getLoginLiveData();
                a aVar = new a(this.c, null);
                this.a = 1;
                if (TaskRepository.request$default(taskRepositoryAccess$getRepository, loginLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("4p95OeiXdVGmjHAmvY5/VqGccDOnkX9Rppd7I6eIf1ahiXwhoMN5HvORYCGhjX8=\n", "gf4VVcjjGnE=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ TaskRepository access$getRepository(TaskViewModel taskViewModel) {
        return taskViewModel.getRepository();
    }

    public static /* synthetic */ Object analysis2$default(TaskViewModel taskViewModel, String str, String str2, fx fxVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        return taskViewModel.analysis2(str, str2, fxVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void analysisForSignTogether$default(TaskViewModel taskViewModel, String str, String str2, Function1 function1, Function1 function12, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = c.a;
        }
        if ((i2 & 8) != 0) {
            function12 = d.a;
        }
        taskViewModel.analysisForSignTogether(str, str2, function1, function12);
    }

    public static /* synthetic */ Object preSign$default(TaskViewModel taskViewModel, String str, String str2, fx fxVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        return taskViewModel.preSign(str, str2, fxVar);
    }

    public static /* synthetic */ Object request$default(TaskViewModel taskViewModel, String str, String str2, fx fxVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        return taskViewModel.request(str, str2, fxVar);
    }

    public final Object analysis(String str, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), this.analysisLiveData, false, null, new a(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final Object analysis2(String str, String str2, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), new ResponseMutableLiveData(), false, null, new b(str2, str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void analysisForSignTogether(String str, String str2, Function1<? super Response, pi2> function1, Function1<? super String, pi2> function12) {
        rt0.f(str, n72.a("bgRG\n", "G3YqU1MZDLk=\n"));
        rt0.f(str2, n72.a("lpAxGEld1Q==\n", "9f9ecyA4puw=\n"));
        rt0.f(function1, n72.a("RTAEkA/spGdZ\n", "Kl5X5WyPwRQ=\n"));
        rt0.f(function12, n72.a("WTy/Gimb6WpT\n", "NlL5e0D3nBg=\n"));
        pd1 pd1Var = pd1.a;
        pd1Var.k(pd1Var.a(str, str2), function1, function12);
    }

    public final Object findSignType(String str, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), this.signTypeLiveData, false, null, new e(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final Object findSignType2(String str, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), new ResponseMutableLiveData(), false, null, new f(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final ResponseMutableLiveData<Response> getAnalysisLiveData() {
        return this.analysisLiveData;
    }

    public final MutableLiveData<String> getCookieSignLiveData() {
        return this.cookieSignLiveData;
    }

    public final ResponseMutableLiveData<Response> getLoginLiveData() {
        return this.loginLiveData;
    }

    public final ResponseMutableLiveData<Response> getQueryActiveTaskListLiveData() {
        return this.queryActiveTaskListLiveData;
    }

    public final Object getSignCode(String str, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), this.signCodeLiveData, false, null, new g(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final ResponseMutableLiveData<Response> getSignCodeLiveData() {
        return this.signCodeLiveData;
    }

    public final ResponseMutableLiveData<Response> getSignLiveData() {
        return this.signLiveData;
    }

    public final ResponseMutableLiveData<Response> getSignTogetherLiveData() {
        return this.signTogetherLiveData;
    }

    public final ResponseMutableLiveData<Response> getSignTypeLiveData() {
        return this.signTypeLiveData;
    }

    public final Object preSign(String str, String str2, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), this.preSignLiveData, false, null, new h(str2, str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void queryActiveTaskList(String str) {
        rt0.f(str, n72.a("M4Mn\n", "RvFLUOvk7tY=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new i(str, null), 2, null);
    }

    public final Object request(String str, String str2, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), new ResponseMutableLiveData(), false, null, new j(str2, str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final Object sign(String str, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), this.signLiveData, false, null, new k(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final Object signTogether(String str, String str2, fx fxVar) {
        Object objRequest$default = TaskRepository.request$default(getRepository(), this.signTogetherLiveData, false, null, new l(str, str2, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void tryLogin(String str) {
        rt0.f(str, n72.a("n/s+\n", "6olSPf6nADQ=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new m(str, null), 2, null);
    }

    public final void tryLoginWithCookies(String str) {
        rt0.f(str, n72.a("uk4MGnfr\n", "2SFjcR6OBE4=\n"));
        this.cookieSignLiveData.postValue(str);
    }
}
