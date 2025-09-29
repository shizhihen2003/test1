package defpackage;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public abstract class tr1 {
    public static final a a = new a(null);
    public static final tr1 b = km1.a.b();

    public static final class a extends tr1 implements Serializable {

        /* renamed from: tr1$a$a, reason: collision with other inner class name */
        public static final class C0111a implements Serializable {
            public static final C0111a a = new C0111a();
            private static final long serialVersionUID = 0;

            private final Object readResolve() {
                return tr1.a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Object writeReplace() {
            return C0111a.a;
        }

        @Override // defpackage.tr1
        public int b(int i) {
            return tr1.b.b(i);
        }

        @Override // defpackage.tr1
        public int c() {
            return tr1.b.c();
        }

        @Override // defpackage.tr1
        public int d(int i) {
            return tr1.b.d(i);
        }

        @Override // defpackage.tr1
        public int e(int i, int i2) {
            return tr1.b.e(i, i2);
        }

        public a() {
        }
    }

    public abstract int b(int i);

    public abstract int c();

    public int d(int i) {
        return e(0, i);
    }

    public int e(int i, int i2) {
        int iC;
        int i3;
        int iB;
        ur1.c(i, i2);
        int i4 = i2 - i;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iB = b(ur1.d(i4));
            } else {
                do {
                    iC = c() >>> 1;
                    i3 = iC % i4;
                } while ((iC - i3) + (i4 - 1) < 0);
                iB = i3;
            }
            return i + iB;
        }
        while (true) {
            int iC2 = c();
            if (i <= iC2 && iC2 < i2) {
                return iC2;
            }
        }
    }
}
