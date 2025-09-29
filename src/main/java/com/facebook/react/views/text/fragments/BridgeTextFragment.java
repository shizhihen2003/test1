package com.facebook.react.views.text.fragments;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.text.TextAttributeProps;
import defpackage.rt0;

/* loaded from: classes2.dex */
public final class BridgeTextFragment implements TextFragment {
    private final ReadableMap fragment;

    public BridgeTextFragment(ReadableMap readableMap) {
        rt0.f(readableMap, "fragment");
        this.fragment = readableMap;
    }

    @Override // com.facebook.react.views.text.fragments.TextFragment
    public double getHeight() {
        return this.fragment.getDouble("height");
    }

    @Override // com.facebook.react.views.text.fragments.TextFragment
    public int getReactTag() {
        return this.fragment.getInt("reactTag");
    }

    @Override // com.facebook.react.views.text.fragments.TextFragment
    public String getString() {
        return this.fragment.getString("string");
    }

    @Override // com.facebook.react.views.text.fragments.TextFragment
    public TextAttributeProps getTextAttributeProps() {
        TextAttributeProps textAttributePropsFromReadableMap = TextAttributeProps.fromReadableMap(new ReactStylesDiffMap(this.fragment.getMap("textAttributes")));
        rt0.e(textAttributePropsFromReadableMap, "fromReadableMap(...)");
        return textAttributePropsFromReadableMap;
    }

    @Override // com.facebook.react.views.text.fragments.TextFragment
    public double getWidth() {
        return this.fragment.getDouble("width");
    }

    @Override // com.facebook.react.views.text.fragments.TextFragment
    public boolean hasIsAttachment() {
        return this.fragment.hasKey(ViewProps.IS_ATTACHMENT);
    }

    @Override // com.facebook.react.views.text.fragments.TextFragment
    public boolean hasReactTag() {
        return this.fragment.hasKey("reactTag");
    }

    @Override // com.facebook.react.views.text.fragments.TextFragment
    public boolean isAttachment() {
        return this.fragment.getBoolean(ViewProps.IS_ATTACHMENT);
    }
}
