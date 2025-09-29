package com.facebook.react.internal.featureflags;

import com.facebook.proguard.annotations.DoNotStrip;

@DoNotStrip
/* loaded from: classes2.dex */
public interface ReactNativeFeatureFlagsProvider {
    @DoNotStrip
    boolean batchRenderingUpdatesInEventLoop();

    @DoNotStrip
    boolean commonTestFlag();

    @DoNotStrip
    boolean enableBackgroundExecutor();

    @DoNotStrip
    boolean enableCustomDrawOrderFabric();

    @DoNotStrip
    boolean enableFixForClippedSubviewsCrash();

    @DoNotStrip
    boolean enableMicrotasks();

    @DoNotStrip
    boolean enableSpannableBuildingUnification();

    @DoNotStrip
    boolean inspectorEnableCxxInspectorPackagerConnection();

    @DoNotStrip
    boolean inspectorEnableModernCDPRegistry();

    @DoNotStrip
    boolean useModernRuntimeScheduler();
}
