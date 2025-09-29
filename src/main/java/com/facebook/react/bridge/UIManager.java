package com.facebook.react.bridge;

import android.view.View;
import com.facebook.infer.annotation.ThreadConfined;

/* loaded from: classes.dex */
public interface UIManager extends PerformanceCounter {
    @ThreadConfined(ThreadConfined.UI)
    @Deprecated
    <T extends View> int addRootView(T t, WritableMap writableMap);

    void addUIManagerEventListener(UIManagerListener uIManagerListener);

    void dispatchCommand(int i, int i2, ReadableArray readableArray);

    void dispatchCommand(int i, String str, ReadableArray readableArray);

    <T> T getEventDispatcher();

    void initialize();

    void invalidate();

    void receiveEvent(int i, int i2, String str, WritableMap writableMap);

    @Deprecated
    void receiveEvent(int i, String str, WritableMap writableMap);

    void removeUIManagerEventListener(UIManagerListener uIManagerListener);

    @Deprecated
    String resolveCustomDirectEventName(String str);

    View resolveView(int i);

    void sendAccessibilityEvent(int i, int i2);

    <T extends View> int startSurface(T t, String str, WritableMap writableMap, int i, int i2);

    void stopSurface(int i);

    @ThreadConfined(ThreadConfined.UI)
    void synchronouslyUpdateViewOnUIThread(int i, ReadableMap readableMap);

    @ThreadConfined(ThreadConfined.UI)
    void updateRootLayoutSpecs(int i, int i2, int i3, int i4, int i5);
}
