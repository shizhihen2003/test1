package com.cofbro.qian.profile;

import cn.leancloud.LCUser;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.qian.utils.DefaultRepository;
import defpackage.gn0;
import defpackage.hh;
import defpackage.j41;
import defpackage.n72;

/* loaded from: classes.dex */
public final class ProfileViewModel extends BaseViewModel<DefaultRepository> {
    private j41 logoutDialog;
    private final String uid;

    public ProfileViewModel() {
        String str = (String) hh.a.d().get(n72.a("PizF\n", "S0Wh0BHyx0Y=\n"));
        this.uid = str == null ? "" : str;
    }

    public final LCUser getIMUser() {
        return gn0.a.h();
    }

    public final j41 getLogoutDialog() {
        return this.logoutDialog;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void setLogoutDialog(j41 j41Var) {
        this.logoutDialog = j41Var;
    }
}
