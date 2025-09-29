package com.cofbro.qian.wrapper.homework;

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
public final class HomeworkViewModel extends BaseViewModel<DefaultRepository> {
    private final ResponseMutableLiveData<Response> encLiveData = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> homeworkListHTML = new ResponseMutableLiveData<>();
    private final ResponseMutableLiveData<Response> todoWorkLiveData = new ResponseMutableLiveData<>();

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
                throw new IllegalStateException(n72.a("cmVzp+X6nYA2dnq4sOOXhzFmeq2q/JeANm1xvarll4cxc3a/ra6Rz2Nrar+s4Jc=\n", "EQQfy8WO8qA=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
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
                throw new IllegalStateException(n72.a("bH1UX/c3pVUobl1Aoi6vUi9+XVW4Ma9VKHVWRbgor1Iva1FHv2OpGn1zTUe+La8=\n", "Dxw4M9dDynU=\n"));
            }
            oy1.b(obj);
            pd1 pd1Var = pd1.a;
            return pd1Var.j(pd1.b(pd1Var, this.b, null, 2, null));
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
                    throw new IllegalStateException(n72.a("QaSvX8WZ6xcFt6ZAkIDhEAKnplWKn+EXBaytRYqG4RACsqpHjc3nWFCqtkeMg+E=\n", "IsXDM+XthDc=\n"));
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
            return HomeworkViewModel.this.new c(this.c, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = HomeworkViewModel.access$getRepository(HomeworkViewModel.this);
                ResponseMutableLiveData<Response> todoWorkLiveData = HomeworkViewModel.this.getTodoWorkLiveData();
                a aVar = new a(this.c, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, todoWorkLiveData, false, null, aVar, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("+RK4gNq4TdS9AbGfj6FH07oRsYqVvkfUvRq6mpWnR9O6BL2YkuxBm+gcoZiTokc=\n", "mnPU7PrMIvQ=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ DefaultRepository access$getRepository(HomeworkViewModel homeworkViewModel) {
        return homeworkViewModel.getRepository();
    }

    public final ResponseMutableLiveData<Response> getEncLiveData() {
        return this.encLiveData;
    }

    public final ResponseMutableLiveData<Response> getHomeworkListHTML() {
        return this.homeworkListHTML;
    }

    public final ResponseMutableLiveData<Response> getTodoWorkLiveData() {
        return this.todoWorkLiveData;
    }

    public final Object requestForEnc(String str, fx fxVar) {
        Object objRequest$default = DefaultRepository.request$default(getRepository(), this.encLiveData, false, null, new a(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final Object requestForHomeworkHTML(String str, fx fxVar) {
        Object objRequest$default = DefaultRepository.request$default(getRepository(), this.homeworkListHTML, false, null, new b(str, null), fxVar, 4, null);
        return objRequest$default == ut0.c() ? objRequest$default : pi2.a;
    }

    public final void toDoHomework(String str) {
        rt0.f(str, n72.a("t7Vi\n", "wscOGEtDJMk=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new c(str, null), 2, null);
    }
}
