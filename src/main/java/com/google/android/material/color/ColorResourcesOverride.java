package com.google.android.material.color;

import android.content.Context;
import android.os.Build;
import defpackage.ag;
import java.util.Map;

/* loaded from: classes2.dex */
interface ColorResourcesOverride {
    static ColorResourcesOverride getInstance() {
        int i = Build.VERSION.SDK_INT;
        if (30 <= i && i <= 33) {
            return ResourcesLoaderColorResourcesOverride.getInstance();
        }
        if (ag.d()) {
            return ResourcesLoaderColorResourcesOverride.getInstance();
        }
        return null;
    }

    boolean applyIfPossible(Context context, Map<Integer, Integer> map);
}
