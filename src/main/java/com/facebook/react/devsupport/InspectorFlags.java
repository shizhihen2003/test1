package com.facebook.react.devsupport;

import com.facebook.infer.annotation.Nullsafe;
import com.facebook.proguard.annotations.DoNotStrip;

@DoNotStrip
@Nullsafe(Nullsafe.Mode.LOCAL)
/* loaded from: classes.dex */
public class InspectorFlags {
    static {
        DevSupportSoLoader.staticInit();
    }

    private InspectorFlags() {
    }

    @DoNotStrip
    public static native boolean getEnableCxxInspectorPackagerConnection();

    @DoNotStrip
    public static native boolean getEnableModernCDPRegistry();
}
