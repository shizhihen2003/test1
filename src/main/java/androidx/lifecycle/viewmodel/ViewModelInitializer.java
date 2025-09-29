package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import defpackage.rt0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class ViewModelInitializer<T extends ViewModel> {
    private final Class<T> clazz;
    private final Function1<CreationExtras, T> initializer;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelInitializer(Class<T> cls, Function1<? super CreationExtras, ? extends T> function1) {
        rt0.f(cls, "clazz");
        rt0.f(function1, "initializer");
        this.clazz = cls;
        this.initializer = function1;
    }

    public final Class<T> getClazz$lifecycle_viewmodel_release() {
        return this.clazz;
    }

    public final Function1<CreationExtras, T> getInitializer$lifecycle_viewmodel_release() {
        return this.initializer;
    }
}
