package com.cofbro.qian.friend.login;

import cn.leancloud.LCObject;
import com.cofbro.hymvvmutils.base.BaseRepository;
import defpackage.n72;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.u01;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class IMLoginRepository extends BaseRepository {

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("ikw=\n", "4zh2Ahg86GE=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void searchInLc$default(IMLoginRepository iMLoginRepository, String str, HashMap map, String str2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = a.a;
        }
        iMLoginRepository.searchInLc(str, map, str2, function1);
    }

    public final void searchInLc(String str, HashMap<String, String> map, String str2, Function1<? super List<? extends LCObject>, pi2> function1) {
        rt0.f(str, n72.a("godAP24m61aE\n", "4eshTB1oijs=\n"));
        rt0.f(function1, n72.a("2nuJ9Z52XVrG\n", "tRXagP0VOCk=\n"));
        getLeanCloudUtils().searchInLC(str, map, str2, function1);
    }
}
