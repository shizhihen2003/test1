package com.cofbro.qian.friend.search;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMConversation;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import defpackage.eg;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.su0;
import defpackage.u01;
import defpackage.ut0;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class SearchFriendViewModel extends BaseViewModel<SearchFriendRepository> {
    private final MutableLiveData<LCUser> loginIMLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<su0>> realConversationLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<LCIMConversation>> friendRequestLiveData = new MutableLiveData<>();

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("N2c=\n", "XhNbebm0D9U=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }
    }

    public static final class b extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ Function1 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, Function1 function1, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = str2;
            this.e = function1;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return SearchFriendViewModel.this.new b(this.c, this.d, this.e, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((b) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("qvcpfpPa2Z3u5CBhxsPTmun0IHTc3NOd7v8rZNzF05rp4Sxm247V0rv5MGbawNM=\n", "yZZFErOutr0=\n"));
            }
            oy1.b(obj);
            SearchFriendViewModel.access$getRepository(SearchFriendViewModel.this).loginLC(this.c, this.d, this.e);
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void invoke(LCObject lCObject) {
            rt0.f(lCObject, n72.a("7Oo=\n", "hZ6vcxPIYZo=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCObject) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {
        public static final d a = new d();

        public d() {
            super(1);
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("QQg=\n", "KHySiZSEuGw=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }
    }

    public static final /* synthetic */ SearchFriendRepository access$getRepository(SearchFriendViewModel searchFriendViewModel) {
        return searchFriendViewModel.getRepository();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void findFriend$default(SearchFriendViewModel searchFriendViewModel, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = a.a;
        }
        searchFriendViewModel.findFriend(map, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveFriendRelation$default(SearchFriendViewModel searchFriendViewModel, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = c.a;
        }
        searchFriendViewModel.saveFriendRelation(map, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void searchUser$default(SearchFriendViewModel searchFriendViewModel, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = d.a;
        }
        searchFriendViewModel.searchUser(map, function1);
    }

    public final void findFriend(HashMap<String, String> map, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(map, n72.a("2kWJSROKRNY=\n", "vzT8KH/HJaY=\n"));
        rt0.f(function1, n72.a("iR4qdOcK2DSV\n", "5nB5AYRpvUc=\n"));
        getRepository().searchInLC(n72.a("31wlpsF2upc=\n", "jTlJx7Uf1fk=\n"), map, function1);
    }

    public final MutableLiveData<List<LCIMConversation>> getFriendRequestLiveData() {
        return this.friendRequestLiveData;
    }

    public final MutableLiveData<LCUser> getLoginIMLiveData() {
        return this.loginIMLiveData;
    }

    public final MutableLiveData<List<su0>> getRealConversationLiveData() {
        return this.realConversationLiveData;
    }

    public final void loginLC(String str, String str2, Function1<? super LCUser, pi2> function1) {
        rt0.f(str, n72.a("ZFyUTxGUIq4=\n", "ES/xPX/1T8s=\n"));
        rt0.f(str2, n72.a("xGLiepXuP40=\n", "tAORCeKBTek=\n"));
        rt0.f(function1, n72.a("3HaWNQ+DYZjA\n", "sxjFQGzgBOs=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new b(str, str2, function1, null), 2, null);
    }

    public final void saveFriendRelation(HashMap<String, String> map, Function1<? super LCObject, pi2> function1) {
        rt0.f(map, n72.a("ZQkUFhDSSYg=\n", "AHhhd3yfKPg=\n"));
        rt0.f(function1, n72.a("4BardG3pv7L8\n", "j3j4AQ6K2sE=\n"));
        getRepository().saveInLC(n72.a("T4EgH7JVJ64=\n", "HeRMfsY8SMA=\n"), map, function1);
    }

    public final void searchUser(HashMap<String, String> map, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(map, n72.a("Qy1cLb9IW4E=\n", "JlwpTNMFOvE=\n"));
        rt0.f(function1, n72.a("fXWxLDSwOpdh\n", "EhviWVfTX+Q=\n"));
        getRepository().searchInLC(n72.a("M+5KRig=\n", "bLs5I1qYJN8=\n"), map, function1);
    }
}
