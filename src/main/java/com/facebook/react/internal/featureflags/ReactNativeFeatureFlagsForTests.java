package com.facebook.react.internal.featureflags;

import defpackage.u01;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public final class ReactNativeFeatureFlagsForTests {
    public static final ReactNativeFeatureFlagsForTests INSTANCE = new ReactNativeFeatureFlagsForTests();

    /* renamed from: com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsForTests$setUp$1, reason: invalid class name */
    public static final class AnonymousClass1 extends u01 implements Function0<ReactNativeFeatureFlagsAccessor> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ReactNativeFeatureFlagsAccessor invoke() {
            return new ReactNativeFeatureFlagsLocalAccessor();
        }
    }

    private ReactNativeFeatureFlagsForTests() {
    }

    public final void setUp() {
        ReactNativeFeatureFlags.INSTANCE.setAccessorProvider$ReactAndroid_release(AnonymousClass1.INSTANCE);
    }
}
