package com.facebook.react.views.text.fragments;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import defpackage.rt0;

/* loaded from: classes2.dex */
public final class BridgeTextFragmentList implements TextFragmentList {
    private final ReadableArray fragments;

    public BridgeTextFragmentList(ReadableArray readableArray) {
        rt0.f(readableArray, "fragments");
        this.fragments = readableArray;
    }

    @Override // com.facebook.react.views.text.fragments.TextFragmentList
    public int getCount() {
        return this.fragments.size();
    }

    @Override // com.facebook.react.views.text.fragments.TextFragmentList
    public TextFragment getFragment(int i) {
        ReadableMap map = this.fragments.getMap(i);
        rt0.e(map, "getMap(...)");
        return new BridgeTextFragment(map);
    }
}
