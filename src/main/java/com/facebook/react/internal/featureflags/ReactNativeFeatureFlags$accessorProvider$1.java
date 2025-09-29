package com.facebook.react.internal.featureflags;

import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public final class ReactNativeFeatureFlags$accessorProvider$1 extends u01 implements Function0<ReactNativeFeatureFlagsCxxAccessor> {
    public static final ReactNativeFeatureFlags$accessorProvider$1 INSTANCE = new ReactNativeFeatureFlags$accessorProvider$1();

    public ReactNativeFeatureFlags$accessorProvider$1() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ReactNativeFeatureFlagsCxxAccessor invoke() {
        return new ReactNativeFeatureFlagsCxxAccessor();
    }
}
