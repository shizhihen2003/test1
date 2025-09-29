package defpackage;

import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public enum iy {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[iy.values().length];
            iArr[iy.DEFAULT.ordinal()] = 1;
            iArr[iy.ATOMIC.ordinal()] = 2;
            iArr[iy.UNDISPATCHED.ordinal()] = 3;
            iArr[iy.LAZY.ordinal()] = 4;
            a = iArr;
        }
    }

    public final void b(Function2 function2, Object obj, fx fxVar) throws Throwable {
        int i = a.a[ordinal()];
        if (i == 1) {
            qo.d(function2, obj, fxVar, null, 4, null);
            return;
        }
        if (i == 2) {
            jx.a(function2, obj, fxVar);
        } else if (i == 3) {
            mi2.a(function2, obj, fxVar);
        } else if (i != 4) {
            throw new ne1();
        }
    }

    public final boolean c() {
        return this == LAZY;
    }
}
