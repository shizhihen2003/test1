package com.cofbro.qian.friend;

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
public final class FriendViewModel extends BaseViewModel<FriendRepository> {
    private final MutableLiveData<LCUser> loginIMLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<su0>> realConversationLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<LCIMConversation>> friendRequestLiveData = new MutableLiveData<>();

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("Y1E=\n", "CiXUk+nP8t4=\n"));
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
            return FriendViewModel.this.new b(this.c, this.d, this.e, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((b) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            ut0.c();
            if (this.a != 0) {
                throw new IllegalStateException(n72.a("fwHBiVGWWUw7EsiWBI9TSzwCyIMekFNMOwnDkx6JU0s8F8SRGcJVA24P2JEYjFM=\n", "HGCt5XHiNmw=\n"));
            }
            oy1.b(obj);
            FriendViewModel.access$getRepository(FriendViewModel.this).loginLC(this.c, this.d, this.e);
            return pi2.a;
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void invoke(LCObject lCObject) {
            rt0.f(lCObject, n72.a("zg8=\n", "p3valp+fBMI=\n"));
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
            rt0.f(list, n72.a("xBo=\n", "rW4FwJ21b+0=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }
    }

    public static final /* synthetic */ FriendRepository access$getRepository(FriendViewModel friendViewModel) {
        return friendViewModel.getRepository();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void findFriend$default(FriendViewModel friendViewModel, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = a.a;
        }
        friendViewModel.findFriend(map, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveFriendRelation$default(FriendViewModel friendViewModel, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = c.a;
        }
        friendViewModel.saveFriendRelation(map, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void searchUser$default(FriendViewModel friendViewModel, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = d.a;
        }
        friendViewModel.searchUser(map, function1);
    }

    public final void findFriend(HashMap<String, String> map, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(map, n72.a("IAOIs6KLVE8=\n", "RXL90s7GNT8=\n"));
        rt0.f(function1, n72.a("3+23P74WdFXD\n", "sIPkSt11ESY=\n"));
        getRepository().searchInLC(n72.a("rmBfaZhre48=\n", "/AUzCOwCFOE=\n"), map, function1);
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
        rt0.f(str, n72.a("77K+3NCIj0M=\n", "msHbrr7p4iY=\n"));
        rt0.f(str2, n72.a("1RmpdU4w+a0=\n", "pXjaBjlfi8k=\n"));
        rt0.f(function1, n72.a("paJA6rZRa3a5\n", "yswTn9UyDgU=\n"));
        eg.b(ViewModelKt.getViewModelScope(this), q40.b(), null, new b(str, str2, function1, null), 2, null);
    }

    public final void saveFriendRelation(HashMap<String, String> map, Function1<? super LCObject, pi2> function1) {
        rt0.f(map, n72.a("Dkl7Cu27tZ8=\n", "azgOa4H21O8=\n"));
        rt0.f(function1, n72.a("O47bGG6nz/Un\n", "VOCIbQ3EqoY=\n"));
        getRepository().saveInLC(n72.a("mqNOu9+UnQM=\n", "yMYi2qv98m0=\n"), map, function1);
    }

    public final void searchUser(HashMap<String, String> map, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(map, n72.a("+xDP3oNv1kA=\n", "nmG6v+8itzA=\n"));
        rt0.f(function1, n72.a("0Cw6AhB6GrHM\n", "v0Jpd3MZf8I=\n"));
        getRepository().searchInLC(n72.a("qu3EycE=\n", "9bi3rLMEbIQ=\n"), map, function1);
    }
}
