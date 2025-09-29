package com.facebook.react.internal.interop;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import defpackage.rt0;

/* loaded from: classes2.dex */
public final class InteropEvent extends Event<InteropEvent> {
    private final WritableMap eventData;
    private final String eventName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteropEvent(String str, WritableMap writableMap, int i, int i2) {
        super(i, i2);
        rt0.f(str, "eventName");
        this.eventName = str;
        this.eventData = writableMap;
    }

    public final WritableMap eventData() {
        return this.eventData;
    }

    public final String eventName() {
        return this.eventName;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public WritableMap getEventData() {
        return this.eventData;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return this.eventName;
    }
}
