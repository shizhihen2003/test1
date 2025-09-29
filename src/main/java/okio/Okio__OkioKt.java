package okio;

import cn.leancloud.command.BlacklistCommandPacket;
import defpackage.ea0;
import defpackage.rt0;
import java.io.Closeable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
final /* synthetic */ class Okio__OkioKt {
    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    public static final BufferedSource buffer(Source source) {
        rt0.f(source, "<this>");
        return new RealBufferedSource(source);
    }

    public static final <T extends Closeable, R> R use(T t, Function1<? super T, ? extends R> function1) throws Throwable {
        R rInvoke;
        rt0.f(function1, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        Throwable th = null;
        try {
            rInvoke = function1.invoke(t);
        } catch (Throwable th2) {
            th = th2;
            rInvoke = null;
        }
        if (t != null) {
            try {
                t.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    ea0.a(th, th3);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        rt0.c(rInvoke);
        return rInvoke;
    }

    public static final BufferedSink buffer(Sink sink) {
        rt0.f(sink, "<this>");
        return new RealBufferedSink(sink);
    }
}
