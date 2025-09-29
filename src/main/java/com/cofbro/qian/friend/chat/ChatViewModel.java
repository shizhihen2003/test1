package com.cofbro.qian.friend.chat;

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
public final class ChatViewModel extends BaseViewModel<DefaultRepository> {
    private final ResponseMutableLiveData<Response> download = new ResponseMutableLiveData<>();

    public static final class a extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;

        /* renamed from: com.cofbro.qian.friend.chat.ChatViewModel$a$a, reason: collision with other inner class name */
        public static final class C0056a extends fa2 implements Function1 {
            public int a;
            public final /* synthetic */ String b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0056a(String str, fx fxVar) {
                super(1, fxVar);
                this.b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(fx fxVar) {
                return ((C0056a) create(fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final fx create(fx fxVar) {
                return new C0056a(this.b, fxVar);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("UgD/T3yfGw8WE/ZQKYYRCBED9kUzmREPFgj9VTOAEQgRFvpXNMsXQEMO5lc1hRE=\n", "MWGTI1zrdC8=\n"));
                }
                oy1.b(obj);
                pd1 pd1Var = pd1.a;
                return pd1Var.l(pd1Var.c(this.b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, fx fxVar) {
            super(2, fxVar);
            this.c = str;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return ChatViewModel.this.new a(this.c, fxVar);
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
                DefaultRepository defaultRepositoryAccess$getRepository = ChatViewModel.access$getRepository(ChatViewModel.this);
                ResponseMutableLiveData<Response> download = ChatViewModel.this.getDownload();
                C0056a c0056a = new C0056a(this.c, null);
                this.a = 1;
                if (DefaultRepository.request$default(defaultRepositoryAccess$getRepository, download, false, null, c0056a, this, 4, null) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("HBUG6atxpD5YBg/2/miuOV8WD+Pkd64+WB0E8+RurjlfAwPx4yWocQ0bH/Hia64=\n", "f3RqhYsFyx4=\n"));
                }
                oy1.b(obj);
            }
            return pi2.a;
        }
    }

    public static final /* synthetic */ DefaultRepository access$getRepository(ChatViewModel chatViewModel) {
        return chatViewModel.getRepository();
    }

    public final void download(String str) {
        rt0.f(str, n72.a("IOkX\n", "VZt75uZwbiU=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new a(str, null), 2, null);
    }

    public final ResponseMutableLiveData<Response> getDownload() {
        return this.download;
    }
}
