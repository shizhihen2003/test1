package okio;

import defpackage.rt0;
import java.util.zip.Deflater;

/* renamed from: okio.-DeflaterSinkExtensions, reason: invalid class name */
/* loaded from: classes2.dex */
public final class DeflaterSinkExtensions {
    public static final DeflaterSink deflate(Sink sink, Deflater deflater) {
        rt0.f(sink, "<this>");
        rt0.f(deflater, "deflater");
        return new DeflaterSink(sink, deflater);
    }

    public static /* synthetic */ DeflaterSink deflate$default(Sink sink, Deflater deflater, int i, Object obj) {
        if ((i & 1) != 0) {
            deflater = new Deflater();
        }
        rt0.f(sink, "<this>");
        rt0.f(deflater, "deflater");
        return new DeflaterSink(sink, deflater);
    }
}
