package com.cofbro.qian.friend.search;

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
public final class SearchFriendRepository extends BaseRepository {

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void invoke(LCObject lCObject) {
            rt0.f(lCObject, n72.a("8OI=\n", "mZYdiKPTrwE=\n"));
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
            rt0.f(list, n72.a("DEM=\n", "ZTenD6i6OMc=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveInLC$default(SearchFriendRepository searchFriendRepository, String str, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = a.a;
        }
        searchFriendRepository.saveInLC(str, map, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void searchInLC$default(SearchFriendRepository searchFriendRepository, String str, HashMap map, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = b.a;
        }
        searchFriendRepository.searchInLC(str, map, function1);
    }

    public final void loginLC(String str, String str2, Function1<? super LCUser, pi2> function1) {
        rt0.f(str, n72.a("GNAityZYQzE=\n", "baNHxUg5LlQ=\n"));
        rt0.f(str2, n72.a("eDIKW9qzF3w=\n", "CFN5KK3cZRg=\n"));
        rt0.f(function1, n72.a("CLptnafDOp4U\n", "Z9Q+6MSgX+0=\n"));
        getLeanCloudUtils().login(str, str2, "", function1);
    }

    public final void saveInLC(String str, HashMap<String, String> map, Function1<? super LCObject, pi2> function1) {
        rt0.f(str, n72.a("woEPiZWJI83E\n", "oe1u+ubHQqA=\n"));
        rt0.f(map, n72.a("b7eSdTYGIdE=\n", "CsbnFFpLQKE=\n"));
        rt0.f(function1, n72.a("s0EK3mLlF7Kv\n", "3C9ZqwGGcsE=\n"));
        getLeanCloudUtils().saveInLC(str, map, null, function1);
    }

    public final void searchInLC(String str, HashMap<String, String> map, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(str, n72.a("AfFNtwJSNowH\n", "Yp0sxHEcV+E=\n"));
        rt0.f(map, n72.a("3E1F2eatrSQ=\n", "uTwwuIrgzFQ=\n"));
        rt0.f(function1, n72.a("FX39PHeO0OYJ\n", "ehOuSRTttZU=\n"));
        getLeanCloudUtils().searchInLC(str, map, null, function1);
    }
}
