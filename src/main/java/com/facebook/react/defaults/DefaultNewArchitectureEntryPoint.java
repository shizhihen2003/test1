package com.facebook.react.defaults;

import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.config.ReactFeatureFlags;
import defpackage.mj1;
import defpackage.tg2;

/* loaded from: classes.dex */
public final class DefaultNewArchitectureEntryPoint {
    public static final DefaultNewArchitectureEntryPoint INSTANCE = new DefaultNewArchitectureEntryPoint();
    private static boolean privateBridgelessEnabled;
    private static boolean privateConcurrentReactEnabled;
    private static boolean privateFabricEnabled;
    private static boolean privateTurboModulesEnabled;

    private DefaultNewArchitectureEntryPoint() {
    }

    public static final boolean getBridgelessEnabled() {
        return privateBridgelessEnabled;
    }

    public static /* synthetic */ void getBridgelessEnabled$annotations() {
    }

    public static final boolean getConcurrentReactEnabled() {
        return privateConcurrentReactEnabled;
    }

    public static /* synthetic */ void getConcurrentReactEnabled$annotations() {
    }

    public static final boolean getFabricEnabled() {
        return privateFabricEnabled;
    }

    public static /* synthetic */ void getFabricEnabled$annotations() {
    }

    public static final boolean getTurboModulesEnabled() {
        return privateTurboModulesEnabled;
    }

    public static /* synthetic */ void getTurboModulesEnabled$annotations() {
    }

    public static final void load() {
        load$default(false, false, false, 7, null);
    }

    public static /* synthetic */ void load$default(boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        load(z, z2, z3);
    }

    @VisibleForTesting
    public final mj1 isConfigurationValid(boolean z, boolean z2, boolean z3) {
        return (!z2 || z) ? (!z3 || (z && z2)) ? tg2.a(Boolean.TRUE, "") : tg2.a(Boolean.FALSE, "bridgelessEnabled=true requires (turboModulesEnabled=true AND fabricEnabled=true) - Please update your DefaultNewArchitectureEntryPoint.load() parameters.") : tg2.a(Boolean.FALSE, "fabricEnabled=true requires turboModulesEnabled=true (is now false) - Please update your DefaultNewArchitectureEntryPoint.load() parameters.");
    }

    public static final void load(boolean z) {
        load$default(z, false, false, 6, null);
    }

    public static final void load(boolean z, boolean z2) {
        load$default(z, z2, false, 4, null);
    }

    public static final void load(boolean z, boolean z2, boolean z3) {
        mj1 mj1VarIsConfigurationValid = INSTANCE.isConfigurationValid(z, z2, z3);
        boolean zBooleanValue = ((Boolean) mj1VarIsConfigurationValid.a()).booleanValue();
        String str = (String) mj1VarIsConfigurationValid.b();
        if (zBooleanValue) {
            ReactFeatureFlags.useTurboModules = z;
            ReactFeatureFlags.enableFabricRenderer = z2;
            ReactFeatureFlags.unstable_useFabricInterop = z2;
            ReactFeatureFlags.enableBridgelessArchitecture = z3;
            ReactFeatureFlags.useNativeViewConfigsInBridgelessMode = z2 && z3;
            ReactFeatureFlags.unstable_useTurboModuleInterop = z3;
            ReactFeatureFlags.enableFabricPendingEventQueue = z2;
            privateFabricEnabled = z2;
            privateTurboModulesEnabled = z;
            privateConcurrentReactEnabled = z2;
            privateBridgelessEnabled = z3;
            DefaultSoLoader.Companion.maybeLoadSoLibrary();
            return;
        }
        throw new IllegalStateException(str.toString());
    }
}
