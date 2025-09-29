package cn.leancloud.sign;

import android.content.Context;

/* loaded from: classes.dex */
public class NativeSignHelper {
    static {
        System.loadLibrary("leancloud-core");
    }

    public static native String generateRequestAuth();

    public static native void initialize(Context context);

    public static native String version();
}
