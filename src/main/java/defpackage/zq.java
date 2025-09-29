package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class zq {
    public static final vq a(int i, qf qfVar, Function1 function1) {
        if (i == -2) {
            return new k8(qfVar == qf.SUSPEND ? vq.h.a() : 1, qfVar, function1);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? (i == 1 && qfVar == qf.DROP_OLDEST) ? new qv(function1) : new k8(i, qfVar, function1) : new h21(function1) : qfVar == qf.SUSPEND ? new pw1(function1) : new k8(1, qfVar, function1);
        }
        if (qfVar == qf.SUSPEND) {
            return new qv(function1);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    }

    public static /* synthetic */ vq b(int i, qf qfVar, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            qfVar = qf.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return a(i, qfVar, function1);
    }
}
