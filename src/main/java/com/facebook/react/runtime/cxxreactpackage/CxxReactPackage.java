package com.facebook.react.runtime.cxxreactpackage;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.soloader.SoLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;

@UnstableReactNativeAPI
/* loaded from: classes2.dex */
public abstract class CxxReactPackage {
    private static final Companion Companion = new Companion(null);

    @DoNotStrip
    private HybridData mHybridData;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        SoLoader.loadLibrary("react_cxxreactpackage");
    }

    public CxxReactPackage(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }
}
