package com.facebook.imageutils;

import android.graphics.ColorSpace;
import defpackage.mj1;

/* loaded from: classes.dex */
public final class ImageMetaData {
    private final ColorSpace colorSpace;
    private final mj1 dimensions;

    public ImageMetaData(int i, int i2, ColorSpace colorSpace) {
        this.colorSpace = colorSpace;
        this.dimensions = (i == -1 || i2 == -1) ? null : new mj1(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final ColorSpace getColorSpace() {
        return this.colorSpace;
    }

    public final mj1 getDimensions() {
        return this.dimensions;
    }
}
