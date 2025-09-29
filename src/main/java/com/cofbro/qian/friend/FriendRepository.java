package com.cofbro.qian.friend;

import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import com.cofbro.hymvvmutils.base.BaseRepository;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class FriendRepository extends BaseRepository {

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void invoke(LCObject lCObject) {
            rt0.f(lCObject, n72.a("G3k=\n", "cg3jlGAlSkk=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCObject) obj);
            return pi2.a;
        }
    }

    public static final class b extends u01 implements Function1 {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("qNk=\n", "wa3rrmPs6As=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveInLC$default(FriendRepository friendRepository, String str, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = a.a;
        }
        friendRepository.saveInLC(str, map, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void searchInLC$default(FriendRepository friendRepository, String str, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = b.a;
        }
        friendRepository.searchInLC(str, map, function1);
    }

    public final void loginLC(String str, String str2, Function1<? super LCUser, pi2> function1) {
        rt0.f(str, n72.a("0QYlbsdMAYQ=\n", "pHVAHKktbOE=\n"));
        rt0.f(str2, n72.a("BfWQgV3FR2Q=\n", "dZTj8iqqNQA=\n"));
        rt0.f(function1, n72.a("rsEJjLjzI6Cy\n", "wa9a+duQRtM=\n"));
        getLeanCloudUtils().login(str, str2, "", function1);
    }

    public final void saveInLC(String str, HashMap<String, String> map, Function1<? super LCObject, pi2> function1) {
        rt0.f(str, n72.a("NiXe0CEpTWAw\n", "VUm/o1JnLA0=\n"));
        rt0.f(map, n72.a("4UrVNocRHB8=\n", "hDugV+tcfW8=\n"));
        rt0.f(function1, n72.a("2PGpsmnMTgfE\n", "t5/6xwqvK3Q=\n"));
        getLeanCloudUtils().saveInLC(str, map, null, function1);
    }

    public final void searchInLC(String str, HashMap<String, String> map, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(str, n72.a("Sq4YYH24kuNM\n", "KcJ5Ew72844=\n"));
        rt0.f(map, n72.a("+1BEDNkV5A8=\n", "niExbbVYhX8=\n"));
        rt0.f(function1, n72.a("z16dR0wDqvTT\n", "oDDOMi9gz4c=\n"));
        getLeanCloudUtils().searchInLC(str, map, null, function1);
    }
}
