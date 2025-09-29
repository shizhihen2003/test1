package com.cofbro.hymvvmutils.lean;

import androidx.lifecycle.MutableLiveData;
import cn.leancloud.LCFile;
import cn.leancloud.LCObject;
import cn.leancloud.LCQuery;
import cn.leancloud.LCUser;
import cn.leancloud.ops.BaseOperation;
import cn.leancloud.types.LCNull;
import com.cofbro.hymvvmutils.base.DataState;
import com.cofbro.hymvvmutils.base.LoadingState;
import com.cofbro.hymvvmutils.base.UtilsKt;
import com.hyphenate.chat.MessageEncoder;
import defpackage.a11;
import defpackage.af2;
import defpackage.f11;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class LeanCloudUtils {
    public static final Companion Companion = new Companion(null);
    private static boolean isUseLeanCloud;
    private final a11 leanCloudLiveData$delegate = f11.a(LeanCloudUtils$leanCloudLiveData$2.INSTANCE);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void init(boolean z) {
            LeanCloudUtils.isUseLeanCloud = z;
        }

        public final boolean isUsed() {
            return LeanCloudUtils.isUseLeanCloud;
        }
    }

    public final class ObserverImpl<T> implements Observer<T> {
        private final String msg;
        private final Function1<T, pi2> onSuccess;
        final /* synthetic */ LeanCloudUtils this$0;

        /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$ObserverImpl$1, reason: invalid class name */
        public static final class AnonymousClass1 extends u01 implements Function1<T, pi2> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t) {
                rt0.f(t, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ pi2 invoke(Object obj) {
                invoke2((AnonymousClass1) obj);
                return pi2.a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ObserverImpl(LeanCloudUtils leanCloudUtils, String str, Function1<? super T, pi2> function1) {
            rt0.f(function1, "onSuccess");
            this.this$0 = leanCloudUtils;
            this.msg = str;
            this.onSuccess = function1;
        }

        public final Function1<T, pi2> getOnSuccess() {
            return this.onSuccess;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            rt0.f(th, "e");
            af2.i(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            rt0.f(t, "t");
            this.this$0.getLeanCloudLiveData().postValue(new LoadingState(this.msg, DataState.STATE_SUCCESS));
            this.onSuccess.invoke(t);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            rt0.f(disposable, "d");
        }

        public /* synthetic */ ObserverImpl(LeanCloudUtils leanCloudUtils, String str, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(leanCloudUtils, str, (i & 2) != 0 ? AnonymousClass1.INSTANCE : function1);
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$login$1, reason: invalid class name */
    public static final class AnonymousClass1 extends u01 implements Function1<LCUser, pi2> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCUser lCUser) {
            rt0.f(lCUser, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCUser lCUser) {
            invoke2(lCUser);
            return pi2.a;
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$login$2, reason: invalid class name */
    public static final class AnonymousClass2 extends u01 implements Function1<LCUser, pi2> {
        final /* synthetic */ Function1<LCUser, pi2> $onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super LCUser, pi2> function1) {
            super(1);
            this.$onSuccess = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCUser lCUser) {
            invoke2(lCUser);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCUser lCUser) {
            rt0.f(lCUser, "it");
            this.$onSuccess.invoke(lCUser);
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$register$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01281 extends u01 implements Function1<LCUser, pi2> {
        public static final C01281 INSTANCE = new C01281();

        public C01281() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCUser lCUser) {
            rt0.f(lCUser, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCUser lCUser) {
            invoke2(lCUser);
            return pi2.a;
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$register$2, reason: invalid class name and case insensitive filesystem */
    public static final class C01292 extends u01 implements Function1<LCUser, pi2> {
        final /* synthetic */ Function1<LCUser, pi2> $onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01292(Function1<? super LCUser, pi2> function1) {
            super(1);
            this.$onSuccess = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCUser lCUser) {
            invoke2(lCUser);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCUser lCUser) {
            rt0.f(lCUser, "it");
            this.$onSuccess.invoke(lCUser);
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$resetPassword$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01301 extends u01 implements Function1<LCNull, pi2> {
        final /* synthetic */ Function0<pi2> $onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01301(Function0<pi2> function0) {
            super(1);
            this.$onSuccess = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCNull lCNull) {
            invoke2(lCNull);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCNull lCNull) {
            rt0.f(lCNull, "it");
            this.$onSuccess.invoke();
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$saveFileInLC$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01311 extends u01 implements Function1<LCFile, pi2> {
        public static final C01311 INSTANCE = new C01311();

        public C01311() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCFile lCFile) {
            rt0.f(lCFile, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCFile lCFile) {
            invoke2(lCFile);
            return pi2.a;
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$saveFileInLC$2, reason: invalid class name and case insensitive filesystem */
    public static final class C01322 extends u01 implements Function1<LCFile, pi2> {
        final /* synthetic */ Function1<LCFile, pi2> $onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01322(Function1<? super LCFile, pi2> function1) {
            super(1);
            this.$onSuccess = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCFile lCFile) {
            invoke2(lCFile);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCFile lCFile) {
            rt0.f(lCFile, "it");
            StringBuilder sb = new StringBuilder();
            sb.append("saveFileInLC: file-> ");
            sb.append(lCFile.getUrl());
            this.$onSuccess.invoke(lCFile);
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$saveInLC$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01331 extends u01 implements Function1<LCObject, pi2> {
        public static final C01331 INSTANCE = new C01331();

        public C01331() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCObject lCObject) {
            rt0.f(lCObject, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCObject lCObject) {
            invoke2(lCObject);
            return pi2.a;
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$saveInLC$3, reason: invalid class name */
    public static final class AnonymousClass3 extends u01 implements Function1<LCObject, pi2> {
        final /* synthetic */ Function1<LCObject, pi2> $onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super LCObject, pi2> function1) {
            super(1);
            this.$onSuccess = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCObject lCObject) {
            invoke2(lCObject);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCObject lCObject) {
            rt0.f(lCObject, "it");
            this.$onSuccess.invoke(lCObject);
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$saveInLC$4, reason: invalid class name */
    public static final class AnonymousClass4 extends u01 implements Function1<LCObject, pi2> {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCObject lCObject) {
            rt0.f(lCObject, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCObject lCObject) {
            invoke2(lCObject);
            return pi2.a;
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$saveInLC$5, reason: invalid class name */
    public static final class AnonymousClass5 extends u01 implements Function1<LCObject, pi2> {
        final /* synthetic */ Function1<LCObject, pi2> $onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function1<? super LCObject, pi2> function1) {
            super(1);
            this.$onSuccess = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCObject lCObject) {
            invoke2(lCObject);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCObject lCObject) {
            rt0.f(lCObject, "it");
            this.$onSuccess.invoke(lCObject);
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$searchInLC$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01341 extends u01 implements Function1<List<? extends LCObject>, pi2> {
        public static final C01341 INSTANCE = new C01341();

        public C01341() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends LCObject> list) {
            rt0.f(list, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(List<? extends LCObject> list) {
            invoke2(list);
            return pi2.a;
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$searchInLC$3, reason: invalid class name and case insensitive filesystem */
    public static final class C01353 extends u01 implements Function1<List<? extends LCObject>, pi2> {
        final /* synthetic */ Function1<List<? extends LCObject>, pi2> $onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01353(Function1<? super List<? extends LCObject>, pi2> function1) {
            super(1);
            this.$onSuccess = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(List<? extends LCObject> list) {
            invoke2(list);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends LCObject> list) {
            rt0.f(list, "it");
            this.$onSuccess.invoke(list);
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$updateInLC$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01361 extends u01 implements Function1<LCObject, pi2> {
        public static final C01361 INSTANCE = new C01361();

        public C01361() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCObject lCObject) {
            rt0.f(lCObject, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCObject lCObject) {
            invoke2(lCObject);
            return pi2.a;
        }
    }

    /* renamed from: com.cofbro.hymvvmutils.lean.LeanCloudUtils$updateInLC$3, reason: invalid class name and case insensitive filesystem */
    public static final class C01373 extends u01 implements Function1<LCObject, pi2> {
        final /* synthetic */ Function1<LCObject, pi2> $onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C01373(Function1<? super LCObject, pi2> function1) {
            super(1);
            this.$onSuccess = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ pi2 invoke(LCObject lCObject) {
            invoke2(lCObject);
            return pi2.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LCObject lCObject) {
            rt0.f(lCObject, "it");
            this.$onSuccess.invoke(lCObject);
        }
    }

    private final void checkIsUsed() {
        Companion.isUsed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void login$default(LeanCloudUtils leanCloudUtils, String str, String str2, String str3, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        leanCloudUtils.login(str, str2, str3, function1);
    }

    public static /* synthetic */ void register$default(LeanCloudUtils leanCloudUtils, String str, String str2, String str3, boolean z, String str4, Function1 function1, int i, Object obj) {
        if ((i & 32) != 0) {
            function1 = C01281.INSTANCE;
        }
        leanCloudUtils.register(str, str2, str3, z, str4, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveFileInLC$default(LeanCloudUtils leanCloudUtils, String str, String str2, String str3, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = C01311.INSTANCE;
        }
        leanCloudUtils.saveFileInLC(str, str2, str3, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveInLC$default(LeanCloudUtils leanCloudUtils, String str, HashMap map, String str2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = C01331.INSTANCE;
        }
        leanCloudUtils.saveInLC(str, map, str2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void searchInLC$default(LeanCloudUtils leanCloudUtils, String str, HashMap map, String str2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = C01341.INSTANCE;
        }
        leanCloudUtils.searchInLC(str, map, str2, function1);
    }

    public static /* synthetic */ void updateInLC$default(LeanCloudUtils leanCloudUtils, String str, String str2, String str3, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 16) != 0) {
            function1 = C01361.INSTANCE;
        }
        leanCloudUtils.updateInLC(str, str2, str3, map, function1);
    }

    public final void attachOn(String str, List<LCFile> list, HashMap<String, String> map) {
        rt0.f(str, LCObject.KEY_CLASSNAME);
        rt0.f(list, "files");
        rt0.f(map, "map");
        LCObject lCObject = new LCObject(str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            lCObject.put(entry.getKey(), entry.getValue());
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            lCObject.add("attachments", (LCFile) it.next());
        }
        lCObject.save();
    }

    public final MutableLiveData<LoadingState> getLeanCloudLiveData() {
        return (MutableLiveData) this.leanCloudLiveData$delegate.getValue();
    }

    public final boolean isLogin() {
        return LCUser.getCurrentUser() != null;
    }

    public final void login(String str, String str2, String str3, Function1<? super LCUser, pi2> function1) {
        rt0.f(str, "username");
        rt0.f(str2, UtilsKt.SP_PASSWORD);
        rt0.f(str3, "msg");
        rt0.f(function1, "onSuccess");
        checkIsUsed();
        getLeanCloudLiveData().postValue(new LoadingState(null, DataState.STATE_LOADING));
        LCUser.logIn(str, str2).subscribe(new ObserverImpl(this, str3, new AnonymousClass2(function1)));
    }

    public final void logout() {
        LCUser.logOut();
    }

    public final void register(String str, String str2, String str3, boolean z, String str4, Function1<? super LCUser, pi2> function1) {
        rt0.f(str, "username");
        rt0.f(str2, UtilsKt.SP_PASSWORD);
        rt0.f(str3, "email");
        rt0.f(str4, "msg");
        rt0.f(function1, "onSuccess");
        checkIsUsed();
        getLeanCloudLiveData().postValue(new LoadingState(null, DataState.STATE_LOADING));
        LCUser lCUser = new LCUser();
        lCUser.setUsername(str);
        lCUser.setPassword(str2);
        lCUser.setEmail(str3);
        lCUser.put("isTeacher", Boolean.valueOf(z));
        lCUser.signUpInBackground().subscribe(new ObserverImpl(this, str4, new C01292(function1)));
    }

    public final void resetPassword(String str, String str2, Function0<pi2> function0) {
        rt0.f(str, "email");
        rt0.f(str2, "msg");
        rt0.f(function0, "onSuccess");
        checkIsUsed();
        getLeanCloudLiveData().postValue(new LoadingState(null, DataState.STATE_LOADING));
        LCUser.requestPasswordResetInBackground(str).subscribe(new ObserverImpl(this, str2, new C01301(function0)));
    }

    public final void saveFileInLC(String str, String str2, String str3, Function1<? super LCFile, pi2> function1) {
        rt0.f(str, MessageEncoder.ATTR_FILENAME);
        rt0.f(str2, BaseOperation.KEY_PATH);
        rt0.f(function1, "onSuccess");
        LCFile.withAbsoluteLocalPath(str, str2).saveInBackground().subscribe(new ObserverImpl(this, str3, new C01322(function1)));
    }

    public final <T> void saveInLC(String str, HashMap<String, T> map, String str2, Function1<? super LCObject, pi2> function1) {
        rt0.f(str, LCObject.KEY_CLASSNAME);
        rt0.f(map, "map");
        rt0.f(function1, "onSuccess");
        checkIsUsed();
        getLeanCloudLiveData().postValue(new LoadingState(null, DataState.STATE_LOADING));
        LCObject lCObject = new LCObject(str);
        for (Map.Entry<String, T> entry : map.entrySet()) {
            lCObject.put(entry.getKey(), entry.getValue());
        }
        lCObject.saveInBackground().subscribe(new ObserverImpl(this, str2, new AnonymousClass3(function1)));
    }

    public final void searchInLC(String str, HashMap<String, String> map, String str2, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(str, LCObject.KEY_CLASSNAME);
        rt0.f(function1, "onSuccess");
        checkIsUsed();
        getLeanCloudLiveData().postValue(new LoadingState(null, DataState.STATE_LOADING));
        LCQuery lCQuery = new LCQuery(str);
        lCQuery.orderByDescending("createdAt");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                lCQuery.whereEqualTo(entry.getKey(), entry.getValue());
            }
        }
        lCQuery.findInBackground().subscribe(new ObserverImpl(this, str2, new C01353(function1)));
    }

    public final void updateInLC(String str, String str2, String str3, HashMap<String, String> map, Function1<? super LCObject, pi2> function1) {
        rt0.f(str, LCObject.KEY_CLASSNAME);
        rt0.f(str2, "objectId");
        rt0.f(str3, "msg");
        rt0.f(map, "map");
        rt0.f(function1, "onSuccess");
        checkIsUsed();
        getLeanCloudLiveData().postValue(new LoadingState(null, DataState.STATE_LOADING));
        LCObject lCObjectCreateWithoutData = LCObject.createWithoutData(str, str2);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            lCObjectCreateWithoutData.put(entry.getKey(), entry.getValue());
        }
        lCObjectCreateWithoutData.saveInBackground().subscribe(new ObserverImpl(this, str3, new C01373(function1)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveInLC$default(LeanCloudUtils leanCloudUtils, LCObject lCObject, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = AnonymousClass4.INSTANCE;
        }
        leanCloudUtils.saveInLC(lCObject, str, function1);
    }

    public final void saveInLC(LCObject lCObject, String str, Function1<? super LCObject, pi2> function1) {
        rt0.f(lCObject, "lcObject");
        rt0.f(function1, "onSuccess");
        checkIsUsed();
        getLeanCloudLiveData().postValue(new LoadingState(null, DataState.STATE_LOADING));
        lCObject.saveInBackground().subscribe(new ObserverImpl(this, str, new AnonymousClass5(function1)));
    }
}
