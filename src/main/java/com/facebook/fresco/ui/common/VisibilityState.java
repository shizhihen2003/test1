package com.facebook.fresco.ui.common;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public enum VisibilityState {
    UNKNOWN(-1),
    VISIBLE(1),
    INVISIBLE(2);

    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final VisibilityState[] VALUES = values();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VisibilityState fromInt(int i) {
            for (VisibilityState visibilityState : VisibilityState.VALUES) {
                if (visibilityState.getValue() == i) {
                    return visibilityState;
                }
            }
            return null;
        }
    }

    VisibilityState(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
