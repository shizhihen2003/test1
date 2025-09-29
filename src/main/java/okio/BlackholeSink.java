package okio;

import cn.leancloud.LCStatus;
import defpackage.rt0;
import java.io.EOFException;

/* loaded from: classes2.dex */
final class BlackholeSink implements Sink {
    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) throws EOFException {
        rt0.f(buffer, LCStatus.ATTR_SOURCE);
        buffer.skip(j);
    }
}
