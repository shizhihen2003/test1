package androidx.lifecycle;

import cn.leancloud.LCStatus;
import defpackage.rt0;

/* loaded from: classes.dex */
public interface DefaultLifecycleObserver extends LifecycleObserver {
    default void onCreate(LifecycleOwner lifecycleOwner) {
        rt0.f(lifecycleOwner, LCStatus.ATTR_OWNER);
    }

    default void onDestroy(LifecycleOwner lifecycleOwner) {
        rt0.f(lifecycleOwner, LCStatus.ATTR_OWNER);
    }

    default void onPause(LifecycleOwner lifecycleOwner) {
        rt0.f(lifecycleOwner, LCStatus.ATTR_OWNER);
    }

    default void onResume(LifecycleOwner lifecycleOwner) {
        rt0.f(lifecycleOwner, LCStatus.ATTR_OWNER);
    }

    default void onStart(LifecycleOwner lifecycleOwner) {
        rt0.f(lifecycleOwner, LCStatus.ATTR_OWNER);
    }

    default void onStop(LifecycleOwner lifecycleOwner) {
        rt0.f(lifecycleOwner, LCStatus.ATTR_OWNER);
    }
}
