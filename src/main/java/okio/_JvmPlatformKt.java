package okio;

import cn.leancloud.command.BlacklistCommandPacket;
import defpackage.gs0;
import defpackage.nr;
import defpackage.rt0;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public final class _JvmPlatformKt {
    public static final byte[] asUtf8ToByteArray(String str) {
        rt0.f(str, "<this>");
        byte[] bytes = str.getBytes(nr.b);
        rt0.e(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* renamed from: synchronized, reason: not valid java name */
    public static final <R> R m202synchronized(Object obj, Function0<? extends R> function0) {
        R rInvoke;
        rt0.f(obj, "lock");
        rt0.f(function0, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        synchronized (obj) {
            try {
                rInvoke = function0.invoke();
                gs0.b(1);
            } catch (Throwable th) {
                gs0.b(1);
                gs0.a(1);
                throw th;
            }
        }
        gs0.a(1);
        return rInvoke;
    }

    public static final String toUtf8String(byte[] bArr) {
        rt0.f(bArr, "<this>");
        return new String(bArr, nr.b);
    }
}
