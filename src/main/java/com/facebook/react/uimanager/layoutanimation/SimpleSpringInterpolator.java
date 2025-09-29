package com.facebook.react.uimanager.layoutanimation;

import android.view.animation.Interpolator;
import com.facebook.infer.annotation.Nullsafe;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

@Nullsafe(Nullsafe.Mode.LOCAL)
/* loaded from: classes2.dex */
class SimpleSpringInterpolator implements Interpolator {
    private static final float FACTOR = 0.5f;
    public static final String PARAM_SPRING_DAMPING = "springDamping";
    private final float mSpringDamping;

    public SimpleSpringInterpolator() {
        this.mSpringDamping = FACTOR;
    }

    public static float getSpringDamping(ReadableMap readableMap) {
        return readableMap.getType(PARAM_SPRING_DAMPING).equals(ReadableType.Number) ? (float) readableMap.getDouble(PARAM_SPRING_DAMPING) : FACTOR;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return (float) ((Math.pow(2.0d, (-10.0f) * f) * Math.sin((((f - (r4 / 4.0f)) * 3.141592653589793d) * 2.0d) / this.mSpringDamping)) + 1.0d);
    }

    public SimpleSpringInterpolator(float f) {
        this.mSpringDamping = f;
    }
}
