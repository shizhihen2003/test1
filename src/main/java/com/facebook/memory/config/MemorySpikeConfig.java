package com.facebook.memory.config;

/* loaded from: classes.dex */
public final class MemorySpikeConfig {
    public static final MemorySpikeConfig INSTANCE = new MemorySpikeConfig();
    private static boolean _avoidObjectsHashCode;

    private MemorySpikeConfig() {
    }

    public static final boolean avoidObjectsHashCode() {
        return _avoidObjectsHashCode;
    }

    public static final void setAvoidObjectsHashCode(boolean z) {
        _avoidObjectsHashCode = z;
    }
}
