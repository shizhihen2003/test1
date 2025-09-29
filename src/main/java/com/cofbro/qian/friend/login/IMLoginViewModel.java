package com.cofbro.qian.friend.login;

import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import defpackage.af2;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class IMLoginViewModel extends BaseViewModel<IMLoginRepository> {

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void invoke(LCUser lCUser) {
            rt0.f(lCUser, n72.a("+fA=\n", "kITBe4tXZL4=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCUser) obj);
            return pi2.a;
        }
    }

    public static final class b implements Observer {
        public final /* synthetic */ Function1 a;

        public b(Function1 function1) {
            this.a = function1;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(LCUser lCUser) {
            rt0.f(lCUser, n72.a("fA==\n", "CLcnasFk72Q=\n"));
            this.a.invoke(lCUser);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("Tw==\n", "Kk65Z492kpc=\n"));
            af2.g(th.getMessage());
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("/Q==\n", "mfjkkIzGArM=\n"));
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("zLo=\n", "pc7m6OTmZPM=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }
    }

    public static final class d implements Observer {
        @Override // io.reactivex.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(LCObject lCObject) {
            rt0.f(lCObject, n72.a("nQ==\n", "6TcE/A7/978=\n"));
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("uA==\n", "3SZzXuOXM8Q=\n"));
            af2.g(th.getMessage());
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("mw==\n", "/4dEQOs7cJI=\n"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void register$default(IMLoginViewModel iMLoginViewModel, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = a.a;
        }
        iMLoginViewModel.register(str, str2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void searchInvitationCode$default(IMLoginViewModel iMLoginViewModel, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = c.a;
        }
        iMLoginViewModel.searchInvitationCode(str, function1);
    }

    public final void register(String str, String str2, Function1<? super LCUser, pi2> function1) {
        rt0.f(str, n72.a("dFuIeWL/+9g=\n", "ASjtCwyelr0=\n"));
        rt0.f(str2, n72.a("xSwjfFTSLzc=\n", "tU1QDyO9XVM=\n"));
        rt0.f(function1, n72.a("w7ahwh5a+kvf\n", "rNjyt305nzg=\n"));
        LCUser lCUser = new LCUser();
        lCUser.setUsername(str);
        lCUser.setPassword(str2);
        lCUser.signUpInBackground().subscribe(new b(function1));
    }

    public final void searchInvitationCode(String str, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(str, n72.a("Ql9mXyZVjytEX1NZNlE=\n", "KzEQNlI0+0I=\n"));
        rt0.f(function1, n72.a("11ID+puiv7zL\n", "uDxQj/jB2s8=\n"));
        HashMap<String, String> map = new HashMap<>();
        map.put(n72.a("wuHdO3c0zsjE4eg9ZzA=\n", "q4+rUgNVuqE=\n"), str);
        getRepository().searchInLc(n72.a("K1XI/C1h71w=\n", "Yju8mV8PjjA=\n"), map, null, function1);
    }

    public final void updateInvitationCode(LCObject lCObject) {
        rt0.f(lCObject, n72.a("8LxHWzHyk4I=\n", "nN8IOVuX8PY=\n"));
        lCObject.saveInBackground().subscribe(new d());
    }
}
