package defpackage;

import android.util.Rational;

/* loaded from: classes.dex */
public final class pm2 {
    public int a;
    public Rational b;
    public int c;
    public int d;

    public static final class a {
        public final Rational b;
        public final int c;
        public int a = 1;
        public int d = 0;

        public a(Rational rational, int i) {
            this.b = rational;
            this.c = i;
        }

        public pm2 a() {
            rn1.h(this.b, "The crop aspect ratio must be set.");
            return new pm2(this.a, this.b, this.c, this.d);
        }

        public a b(int i) {
            this.d = i;
            return this;
        }

        public a c(int i) {
            this.a = i;
            return this;
        }
    }

    public pm2(int i, Rational rational, int i2, int i3) {
        this.a = i;
        this.b = rational;
        this.c = i2;
        this.d = i3;
    }

    public Rational a() {
        return this.b;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.a;
    }
}
