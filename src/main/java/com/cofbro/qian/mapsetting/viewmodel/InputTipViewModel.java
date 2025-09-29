package com.cofbro.qian.mapsetting.viewmodel;

import com.amap.api.services.help.Tip;
import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.qian.mapsetting.repository.InputTipRepository;
import defpackage.ys0;
import java.util.List;

/* loaded from: classes.dex */
public final class InputTipViewModel extends BaseViewModel<InputTipRepository> {
    private List<Tip> mCurrentTipList;
    private ys0 mIntipAdapter;

    public final List<Tip> getMCurrentTipList() {
        return this.mCurrentTipList;
    }

    public final ys0 getMIntipAdapter() {
        return this.mIntipAdapter;
    }

    public final void setMCurrentTipList(List<Tip> list) {
        this.mCurrentTipList = list;
    }

    public final void setMIntipAdapter(ys0 ys0Var) {
        this.mIntipAdapter = ys0Var;
    }
}
