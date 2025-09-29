package com.facebook.react.flipper;

import android.content.Context;
import com.facebook.react.ReactInstanceManager;
import defpackage.rt0;

/* loaded from: classes2.dex */
public final class ReactNativeFlipper {
    public static final ReactNativeFlipper INSTANCE = new ReactNativeFlipper();

    private ReactNativeFlipper() {
    }

    public static final void initializeFlipper(Context context, ReactInstanceManager reactInstanceManager) {
        rt0.f(context, "context");
        rt0.f(reactInstanceManager, "reactInstanceManager");
    }
}
