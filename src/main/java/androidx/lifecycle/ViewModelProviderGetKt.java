package androidx.lifecycle;

import androidx.lifecycle.viewmodel.CreationExtras;
import cn.leancloud.LCStatus;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class ViewModelProviderGetKt {
    public static final CreationExtras defaultCreationExtras(ViewModelStoreOwner viewModelStoreOwner) {
        rt0.f(viewModelStoreOwner, LCStatus.ATTR_OWNER);
        return viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) viewModelStoreOwner).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
    }

    public static final /* synthetic */ <VM extends ViewModel> VM get(ViewModelProvider viewModelProvider) {
        rt0.f(viewModelProvider, "<this>");
        rt0.j(4, "VM");
        return (VM) viewModelProvider.get(ViewModel.class);
    }
}
