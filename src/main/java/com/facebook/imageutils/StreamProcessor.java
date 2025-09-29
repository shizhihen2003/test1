package com.facebook.imageutils;

import defpackage.rt0;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class StreamProcessor {
    public static final StreamProcessor INSTANCE = new StreamProcessor();

    private StreamProcessor() {
    }

    public static final int readPackedInt(InputStream inputStream, int i, boolean z) throws IOException {
        int i2;
        rt0.f(inputStream, "stream");
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                throw new IOException("no more bytes");
            }
            if (z) {
                i2 = (i5 & JfifUtil.MARKER_FIRST_BYTE) << (i4 * 8);
            } else {
                i3 <<= 8;
                i2 = i5 & JfifUtil.MARKER_FIRST_BYTE;
            }
            i3 |= i2;
        }
        return i3;
    }
}
