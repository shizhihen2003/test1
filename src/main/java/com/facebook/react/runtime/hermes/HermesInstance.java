package com.facebook.react.runtime.hermes;

import com.facebook.jni.HybridData;
import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.react.fabric.ReactNativeConfig;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.facebook.soloader.SoLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class HermesInstance extends JSRuntimeFactory {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @DoNotStrip
        public final HybridData initHybrid(Object obj) {
            return HermesInstance.initHybrid(obj);
        }
    }

    static {
        SoLoader.loadLibrary("hermesinstancejni");
    }

    public HermesInstance(ReactNativeConfig reactNativeConfig) {
        super(initHybrid(reactNativeConfig));
    }

    @DoNotStrip
    public static final native HybridData initHybrid(Object obj);

    public HermesInstance() {
        this(null);
    }
}
