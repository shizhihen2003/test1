package com.cofbro.qian.feedback.feed.ai;

import androidx.lifecycle.MutableLiveData;
import cn.leancloud.LCCloud;
import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.qian.utils.DefaultRepository;
import defpackage.gn0;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class SmartFeedViewModel extends BaseViewModel<DefaultRepository> {
    private long lastUpdateTime;
    private int aiRequestCount = -1;
    private final HashMap<String, String> dicParameters = new HashMap<>();
    private MutableLiveData<String> msg = new MutableLiveData<>(n72.a("4OvV0l/0\n", "BFZ1N/pJey8=\n"));

    public static final class a implements Observer {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Function1 b;

        public a(Function1 function1, Function1 function12) {
            this.a = function1;
            this.b = function12;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("fg==\n", "GwXQ0gVznoo=\n"));
            this.a.invoke(String.valueOf(th.getMessage()));
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            rt0.f(obj, n72.a("7A==\n", "mHhItMJZBMM=\n"));
            this.b.invoke(obj.toString());
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("3Q==\n", "uVTcyPtdDuM=\n"));
        }
    }

    public static final class b extends u01 implements Function0 {
        public final /* synthetic */ Function0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m17invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m17invoke() {
            this.a.invoke();
        }
    }

    public static final class c extends u01 implements Function0 {
        public final /* synthetic */ String b;
        public final /* synthetic */ Function1 c;
        public final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Function1 function1, Function1 function12) {
            super(0);
            this.b = str;
            this.c = function1;
            this.d = function12;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m18invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m18invoke() {
            SmartFeedViewModel.this.requestToAi(this.b, this.c, this.d);
        }
    }

    public static final class d extends u01 implements Function1 {
        public final /* synthetic */ Function1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function1 function1) {
            super(1);
            this.a = function1;
        }

        public final void a(String str) {
            rt0.f(str, n72.a("6B4=\n", "gWrx02hqk04=\n"));
            this.a.invoke(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class e implements Observer {
        public final /* synthetic */ Function0 a;
        public final /* synthetic */ Function1 b;
        public final /* synthetic */ Function0 c;

        public e(Function0 function0, Function1 function1, Function0 function02) {
            this.a = function0;
            this.b = function1;
            this.c = function02;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(LCObject lCObject) {
            rt0.f(lCObject, n72.a("aQ==\n", "HfSQFAjzcdY=\n"));
            this.c.invoke();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, n72.a("/g==\n", "m10jVw9mIDc=\n"));
            this.b.invoke(String.valueOf(th.getMessage()));
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, n72.a("Og==\n", "XsK3Z9YbFRE=\n"));
            this.a.invoke();
        }
    }

    private final long queryLastUpdateTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LCUser lCUserH = gn0.a.h();
        try {
            return Long.parseLong(String.valueOf(lCUserH != null ? lCUserH.get(n72.a("84hiyeeS0krrnQ==\n", "hvgGqJP3hiM=\n")) : null));
        } catch (Exception unused) {
            return jCurrentTimeMillis;
        }
    }

    private final int queryUserAiChatCount() {
        LCUser lCUserH = gn0.a.h();
        try {
            return Integer.parseInt(String.valueOf(lCUserH != null ? lCUserH.get(n72.a("/PjdQQpV+bLo/+o=\n", "nZGeKWshut0=\n")) : null));
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestToAi(String str, Function1<? super String, pi2> function1, Function1<? super String, pi2> function12) {
        LCCloud.callFunctionInBackground(str, this.dicParameters).subscribe(new a(function12, function1));
    }

    private final void updateAiChatCount(Function0<pi2> function0, Function0<pi2> function02, Function1<? super String, pi2> function1) {
        LCUser lCUserH = gn0.a.h();
        if (lCUserH != null) {
            int i = this.aiRequestCount - 1;
            this.aiRequestCount = i;
            lCUserH.put(n72.a("XUhH1yf/iQhJT3A=\n", "PCEEv0aLymc=\n"), String.valueOf(i));
            lCUserH.put(n72.a("ZYZMo7HmgxR9kw==\n", "EPYowsWD130=\n"), String.valueOf(System.currentTimeMillis()));
            Observable<? extends LCObject> observableSaveInBackground = lCUserH.saveInBackground();
            if (observableSaveInBackground != null) {
                observableSaveInBackground.subscribe(new e(function0, function1, function02));
            }
        }
    }

    public final boolean checkRequestRestricted() {
        if (this.aiRequestCount == -1) {
            this.aiRequestCount = queryUserAiChatCount();
            this.lastUpdateTime = queryLastUpdateTime();
            if (System.currentTimeMillis() - this.lastUpdateTime >= 86400000) {
                this.aiRequestCount = 15;
            }
        }
        return this.aiRequestCount > 0;
    }

    public final int getAiRequestCount() {
        return this.aiRequestCount;
    }

    public final HashMap<String, String> getDicParameters() {
        return this.dicParameters;
    }

    public final MutableLiveData<String> getMsg() {
        return this.msg;
    }

    public final void setAiRequestCount(int i) {
        this.aiRequestCount = i;
    }

    public final void setMsg(MutableLiveData<String> mutableLiveData) {
        rt0.f(mutableLiveData, n72.a("MeAV6kjajQ==\n", "DZNwnmXlszM=\n"));
        this.msg = mutableLiveData;
    }

    public final void startAiChat(String str, Function0<pi2> function0, Function1<? super String, pi2> function1, Function1<? super String, pi2> function12) {
        rt0.f(str, n72.a("zE1xDSwcGIPM\n", "qSMWZEJSee4=\n"));
        rt0.f(function0, n72.a("41xRutSW\n", "jDIC37ryjhA=\n"));
        rt0.f(function1, n72.a("e9Dj1D6qcKZn2w==\n", "FL6xsU3aH8g=\n"));
        rt0.f(function12, n72.a("KusMwSHxUg==\n", "RYVJs1OeICo=\n"));
        if (checkRequestRestricted()) {
            updateAiChatCount(new b(function0), new c(str, function1, function12), new d(function12));
        } else {
            function12.invoke(n72.a("HxdgKWlboqFaTEp+FUXB6HwQNldtFsy7FBZTJlJErIxvTWx1vZAra5nYsCFBcg==\n", "+6rfzv3zRA0=\n"));
        }
    }
}
