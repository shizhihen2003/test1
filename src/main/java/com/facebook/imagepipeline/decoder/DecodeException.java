package com.facebook.imagepipeline.decoder;

import com.facebook.imagepipeline.image.EncodedImage;
import defpackage.rt0;

/* loaded from: classes.dex */
public final class DecodeException extends RuntimeException {
    private final EncodedImage encodedImage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecodeException(String str, EncodedImage encodedImage) {
        super(str);
        rt0.f(encodedImage, "encodedImage");
        this.encodedImage = encodedImage;
    }

    public final EncodedImage getEncodedImage() {
        return this.encodedImage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecodeException(String str, Throwable th, EncodedImage encodedImage) {
        super(str, th);
        rt0.f(encodedImage, "encodedImage");
        this.encodedImage = encodedImage;
    }
}
