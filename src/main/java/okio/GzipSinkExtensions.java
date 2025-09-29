package okio;

import defpackage.rt0;

/* renamed from: okio.-GzipSinkExtensions, reason: invalid class name */
/* loaded from: classes2.dex */
public final class GzipSinkExtensions {
    public static final GzipSink gzip(Sink sink) {
        rt0.f(sink, "<this>");
        return new GzipSink(sink);
    }
}
