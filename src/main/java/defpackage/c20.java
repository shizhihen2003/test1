package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public final class c20 implements n12 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final Function2 d;

    public static final class a implements Iterator, jz0 {
        public int a = -1;
        public int b;
        public int c;
        public jt0 d;
        public int e;

        public a() {
            int iG = xr1.g(c20.this.b, 0, c20.this.a.length());
            this.b = iG;
            this.c = iG;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.c
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.a = r1
                r0 = 0
                r6.d = r0
                goto L9e
            Lc:
                c20 r0 = defpackage.c20.this
                int r0 = defpackage.c20.d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.e
                int r0 = r0 + r3
                r6.e = r0
                c20 r4 = defpackage.c20.this
                int r4 = defpackage.c20.d(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.c
                c20 r4 = defpackage.c20.this
                java.lang.CharSequence r4 = defpackage.c20.c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                jt0 r0 = new jt0
                int r1 = r6.b
                c20 r4 = defpackage.c20.this
                java.lang.CharSequence r4 = defpackage.c20.c(r4)
                int r4 = defpackage.a82.L(r4)
                r0.<init>(r1, r4)
                r6.d = r0
                r6.c = r2
                goto L9c
            L47:
                c20 r0 = defpackage.c20.this
                kotlin.jvm.functions.Function2 r0 = defpackage.c20.b(r0)
                c20 r4 = defpackage.c20.this
                java.lang.CharSequence r4 = defpackage.c20.c(r4)
                int r5 = r6.c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                mj1 r0 = (defpackage.mj1) r0
                if (r0 != 0) goto L77
                jt0 r0 = new jt0
                int r1 = r6.b
                c20 r4 = defpackage.c20.this
                java.lang.CharSequence r4 = defpackage.c20.c(r4)
                int r4 = defpackage.a82.L(r4)
                r0.<init>(r1, r4)
                r6.d = r0
                r6.c = r2
                goto L9c
            L77:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.b
                jt0 r4 = defpackage.vr1.j(r4, r2)
                r6.d = r4
                int r2 = r2 + r0
                r6.b = r2
                if (r0 != 0) goto L99
                r1 = r3
            L99:
                int r2 = r2 + r1
                r6.c = r2
            L9c:
                r6.a = r3
            L9e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c20.a.a():void");
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public jt0 next() {
            if (this.a == -1) {
                a();
            }
            if (this.a == 0) {
                throw new NoSuchElementException();
            }
            jt0 jt0Var = this.d;
            rt0.d(jt0Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.a = -1;
            return jt0Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                a();
            }
            return this.a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c20(CharSequence charSequence, int i, int i2, Function2 function2) {
        rt0.f(charSequence, "input");
        rt0.f(function2, "getNextMatch");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = function2;
    }

    @Override // defpackage.n12
    public Iterator iterator() {
        return new a();
    }
}
