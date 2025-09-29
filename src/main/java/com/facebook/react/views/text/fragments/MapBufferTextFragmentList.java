package com.facebook.react.views.text.fragments;

import com.facebook.react.common.mapbuffer.MapBuffer;
import defpackage.rt0;

/* loaded from: classes2.dex */
public final class MapBufferTextFragmentList implements TextFragmentList {
    private final MapBuffer fragments;

    public MapBufferTextFragmentList(MapBuffer mapBuffer) {
        rt0.f(mapBuffer, "fragments");
        this.fragments = mapBuffer;
    }

    @Override // com.facebook.react.views.text.fragments.TextFragmentList
    public int getCount() {
        return this.fragments.getCount();
    }

    @Override // com.facebook.react.views.text.fragments.TextFragmentList
    public TextFragment getFragment(int i) {
        return new MapBufferTextFragment(this.fragments.getMapBuffer(i));
    }
}
