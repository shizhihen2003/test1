package defpackage;

import java.io.Closeable;

/* loaded from: classes.dex */
public abstract class iv0 implements Cloneable, Closeable {
    public boolean a;
    public char c;
    public a d;
    public Boolean e;
    public int b = -1;
    public int f = 0;
    public boolean g = false;

    public enum a {
        Object,
        Array,
        Value
    }

    public static class b extends iv0 {
        public final String i;

        public b(String str) {
            this.i = str;
            f();
            g();
        }

        @Override // defpackage.iv0
        public final void b() {
            char cCharAt;
            int i = this.b;
            do {
                i++;
                if (i >= this.i.length() || (cCharAt = this.i.charAt(i)) == '\\') {
                    f();
                    while (true) {
                        char c = this.c;
                        if (c == '\\') {
                            f();
                            if (this.c == 'u') {
                                f();
                                f();
                                f();
                                f();
                                f();
                            } else {
                                f();
                            }
                        } else {
                            if (c == '\"') {
                                f();
                                return;
                            }
                            f();
                        }
                    }
                }
            } while (cCharAt != '\"');
            int i2 = i + 1;
            this.c = this.i.charAt(i2);
            this.b = i2;
        }

        @Override // defpackage.iv0
        public void f() {
            int i = this.b + 1;
            this.b = i;
            if (i < this.i.length()) {
                this.c = this.i.charAt(this.b);
            } else {
                this.c = (char) 0;
                this.a = true;
            }
        }
    }

    public static iv0 d(String str) {
        return new b(str);
    }

    public static final boolean e(char c) {
        return c == ' ' || c == '\t' || c == '\r' || c == '\n' || c == '\f' || c == '\b';
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv0.a():boolean");
    }

    public abstract void b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public abstract void f();

    public void g() {
        while (e(this.c)) {
            f();
        }
    }

    public boolean h() {
        Boolean bool = this.e;
        if (bool != null) {
            return bool.booleanValue();
        }
        while (a()) {
            g();
            this.f++;
            if (this.a) {
                this.e = Boolean.TRUE;
                return true;
            }
            if (!this.g) {
                this.e = Boolean.FALSE;
                return false;
            }
            g();
            if (this.a) {
                this.e = Boolean.TRUE;
                return true;
            }
        }
        this.e = Boolean.FALSE;
        return false;
    }
}
