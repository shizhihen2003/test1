package com.facebook.react.uimanager;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.proguard.annotations.DoNotStripAny;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.soloader.SoLoader;

@DoNotStripAny
/* loaded from: classes2.dex */
public class UIConstantsProviderManager {

    @DoNotStrip
    private final HybridData mHybridData;

    @DoNotStripAny
    public interface ConstantsForViewManagerProvider {
        NativeMap getConstantsForViewManager(String str);
    }

    @DoNotStripAny
    public interface ConstantsProvider {
        NativeMap getConstants();
    }

    @DoNotStripAny
    public interface DefaultEventTypesProvider {
        NativeMap getDefaultEventTypes();
    }

    static {
        staticInit();
    }

    public UIConstantsProviderManager(RuntimeExecutor runtimeExecutor, DefaultEventTypesProvider defaultEventTypesProvider, ConstantsForViewManagerProvider constantsForViewManagerProvider, ConstantsProvider constantsProvider) {
        this.mHybridData = initHybrid(runtimeExecutor, defaultEventTypesProvider, constantsForViewManagerProvider, constantsProvider);
        installJSIBindings();
    }

    private native HybridData initHybrid(RuntimeExecutor runtimeExecutor, DefaultEventTypesProvider defaultEventTypesProvider, ConstantsForViewManagerProvider constantsForViewManagerProvider, ConstantsProvider constantsProvider);

    private native void installJSIBindings();

    private static void staticInit() {
        SoLoader.loadLibrary("uimanagerjni");
    }
}
