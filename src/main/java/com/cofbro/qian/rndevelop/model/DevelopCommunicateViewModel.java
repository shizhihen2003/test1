package com.cofbro.qian.rndevelop.model;

import com.cofbro.hymvvmutils.base.BaseViewModel;
import com.cofbro.qian.rndevelop.data.Subscription;
import com.cofbro.qian.rndevelop.repository.DevelopCommunicateRepository;
import defpackage.nt;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class DevelopCommunicateViewModel extends BaseViewModel<DevelopCommunicateRepository> {
    private final LinkedList<Subscription> subscriptionLinkedList = new LinkedList<>();

    public final void clear() {
        this.subscriptionLinkedList.clear();
    }

    public final List<String> getSubscriptionList() {
        return nt.g();
    }
}
