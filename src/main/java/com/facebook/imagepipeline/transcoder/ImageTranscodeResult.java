package com.facebook.imagepipeline.transcoder;

import defpackage.m72;
import defpackage.rt0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ImageTranscodeResult {
    private final int transcodeStatus;

    public ImageTranscodeResult(int i) {
        this.transcodeStatus = i;
    }

    public final int getTranscodeStatus() {
        return this.transcodeStatus;
    }

    public String toString() {
        m72 m72Var = m72.a;
        String str = String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.transcodeStatus)}, 1));
        rt0.e(str, "format(locale, format, *args)");
        return str;
    }
}
