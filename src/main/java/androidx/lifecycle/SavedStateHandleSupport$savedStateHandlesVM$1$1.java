package androidx.lifecycle;

import androidx.lifecycle.viewmodel.CreationExtras;
import defpackage.rt0;
import defpackage.u01;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class SavedStateHandleSupport$savedStateHandlesVM$1$1 extends u01 implements Function1<CreationExtras, SavedStateHandlesVM> {
    public static final SavedStateHandleSupport$savedStateHandlesVM$1$1 INSTANCE = new SavedStateHandleSupport$savedStateHandlesVM$1$1();

    public SavedStateHandleSupport$savedStateHandlesVM$1$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final SavedStateHandlesVM invoke(CreationExtras creationExtras) {
        rt0.f(creationExtras, "$this$initializer");
        return new SavedStateHandlesVM();
    }
}
