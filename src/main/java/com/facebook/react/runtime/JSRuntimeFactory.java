package com.facebook.react.runtime;

import com.facebook.infer.annotation.Nullsafe;
import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.soloader.SoLoader;

@Nullsafe(Nullsafe.Mode.LOCAL)
/* loaded from: classes2.dex */
public abstract class JSRuntimeFactory {

    @DoNotStrip
    private final HybridData mHybridData;

    static {
        SoLoader.loadLibrary("rninstance");
    }

    public JSRuntimeFactory(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
