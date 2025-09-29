package com.cofbro.qian.wrapper.did;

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
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class DoHomeworkViewModel extends BaseViewModel<DefaultRepository> {
    private final ResponseMutableLiveData<Response> submitHomeworkLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> attachFileLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> requireDownloadUrl = new ResponseMutableLiveData<>();

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ File d;

        /* renamed from: com.cofbro.qian.wrapper.did.DoHomeworkViewModel$a$a, reason: collision with other inner class name */
        public static final class C0078a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;
            public final /* synthetic */ File c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0078a(String str, File file, fx fxVar) {
                super(1, fxVar);
                this.b = str;
                this.c = file;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((C0078a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new C0078a(this.b, this.c, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("EYQrOEGrqjdVlyInFLKgMFKHIjIOraA3VYwpIg60oDBSki4gCf+meACKMiAIsaA=\n", "cuVHVGHfxRc=\n"));
                }
                oy1.b(obj);
                return pd1.a.h(this.b, this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, File file, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = file;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return DoHomeworkViewModel.this.new a(this.c, this.d, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = DoHomeworkViewModel.access$getRepository(DoHomeworkViewModel.this);
                ResponseMutableLiveData<Response> attachFileLiveData = DoHomeworkViewModel.this.getAttachFileLiveData();
                C0078a c0078a = new C0078a(this.c, this.d, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, attachFileLiveData, false, null, c0078a, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("fjoz0PAUjsQ6KTrPpQ2Ewz05Otq/EoTEOjIxyr8LhMM9LDbIuECCi280Ksi5DoQ=\n", "HVtfvNBg4eQ=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final class b extends fa2 implements Function1 {
        public int a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, fx fxVar) {
            super(1, fxVar);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(fx fxVar) {
            return ((b) create(fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final fx create(fx fxVar) {
            return new b(this.b, fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("CsEeajxPgwFO0hd1aVaJBknCF2BzSYkBTskccHNQiQZJ1xtydBuPThvPB3J1VYk=\n", "aaByBhw77CE=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.l(pd1Var.e(di2.a.j(this.b)));
        }
    }

    public static final class c extends fa2 implements Function2 {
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
                    throw new IllegalStateException(n72.a("ONTrO+4B/yJ8x+Ikuxj1JXvX4jGhB/UifNzpIaEe9SV7wu4jplXzbSna8iOnG/U=\n", "W7WHV851kAI=\n"));
                }
                oy1.b(obj);
                return pd1.a.g(this.b, this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = str2;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return DoHomeworkViewModel.this.new c(this.c, this.d, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = DoHomeworkViewModel.access$getRepository(DoHomeworkViewModel.this);
                ResponseMutableLiveData<Response> submitHomeworkLiveData = DoHomeworkViewModel.this.getSubmitHomeworkLiveData();
                a aVar = new a(this.c, this.d, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, submitHomeworkLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("SFOES+mr9S8MQI1UvLL/KAtQjUGmrf8vDFuGUaa0/ygLRYFTof/5YFldnVOgsf8=\n", "KzLoJ8nfmg8=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ DefaultRepository access$getRepository(DoHomeworkViewModel doHomeworkViewModel) {
        return doHomeworkViewModel.getRepository();
    }

    public final void attachFile(String str, File file) {
        rt0.f(str, n72.a("Vpow\n", "I+hcA48hby4=\n"));
        rt0.f(file, n72.a("+5OChQ==\n", "nfru4HAENMo=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new a(str, file, null), 2, null);
    }

    public final ResponseMutableLiveData<Response> getAttachFileLiveData() {
        return this.attachFileLiveData;
    }

    public final ResponseMutableLiveData<Response> getRequireDownloadUrl() {
        return this.requireDownloadUrl;
    }

    public final ResponseMutableLiveData<Response> getSubmitHomeworkLiveData() {
        return this.submitHomeworkLiveData;
    }

    public final Object requestForDownloadUrl(String str, fx fxVar) {
        Object objRequest$default = DefaultRepository.request$default(getRepository(), this.requireDownloadUrl, false, null, new b(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void submitHomework(String str, String str2) {
        rt0.f(str, n72.a("FRi9\n", "YGrRNFsCPo4=\n"));
        rt0.f(str2, n72.a("Z+AghQ==\n", "E4VY8XtDEBg=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new c(str, str2, null), 2, null);
    }
}
