package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import defpackage.pi2;
import defpackage.rt0;
import defpackage.vv1;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class InitializerViewModelFactoryKt {
    public static final /* synthetic */ <VM extends ViewModel> void initializer(InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder, Function1<? super CreationExtras, ? extends VM> function1) {
        rt0.f(initializerViewModelFactoryBuilder, "<this>");
        rt0.f(function1, "initializer");
        rt0.j(4, "VM");
        initializerViewModelFactoryBuilder.addInitializer(vv1.b(ViewModel.class), function1);
    }

    public static final ViewModelProvider.Factory viewModelFactory(Function1<? super InitializerViewModelFactoryBuilder, pi2> function1) {
        rt0.f(function1, "builder");
        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
        function1.invoke(initializerViewModelFactoryBuilder);
        return initializerViewModelFactoryBuilder.build();
    }
}
