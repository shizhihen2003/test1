package androidx.lifecycle;

import cn.leancloud.LCStatus;
import defpackage.pi2;
import defpackage.rt0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class LiveDataKt {
    public static final <T> Observer<T> observe(LiveData<T> liveData, LifecycleOwner lifecycleOwner, final Function1<? super T, pi2> function1) {
        rt0.f(liveData, "<this>");
        rt0.f(lifecycleOwner, LCStatus.ATTR_OWNER);
        rt0.f(function1, "onChanged");
        Observer<T> observer = new Observer() { // from class: androidx.lifecycle.LiveDataKt$observe$wrappedObserver$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                function1.invoke(t);
            }
        };
        liveData.observe(lifecycleOwner, observer);
        return observer;
    }
}
