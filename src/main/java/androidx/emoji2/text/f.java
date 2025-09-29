package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import defpackage.bb1;
import defpackage.cb1;
import defpackage.e80;
import defpackage.rn1;
import defpackage.tf2;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class f {
    public final bb1 a;
    public final char[] b;
    public final a c = new a(1024);
    public final Typeface d;

    public static class a {
        public final SparseArray a;
        public e80 b;

        public a() {
            this(1);
        }

        public a a(int i) {
            SparseArray sparseArray = this.a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i);
        }

        public final e80 b() {
            return this.b;
        }

        public void c(e80 e80Var, int i, int i2) {
            a aVarA = a(e80Var.b(i));
            if (aVarA == null) {
                aVarA = new a();
                this.a.put(e80Var.b(i), aVarA);
            }
            if (i2 > i) {
                aVarA.c(e80Var, i + 1, i2);
            } else {
                aVarA.b = e80Var;
            }
        }

        public a(int i) {
            this.a = new SparseArray(i);
        }
    }

    public f(Typeface typeface, bb1 bb1Var) {
        this.d = typeface;
        this.a = bb1Var;
        this.b = new char[bb1Var.k() * 2];
        a(bb1Var);
    }

    public static f b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            tf2.a("EmojiCompat.MetadataRepo.create");
            return new f(typeface, cb1.b(byteBuffer));
        } finally {
            tf2.b();
        }
    }

    public final void a(bb1 bb1Var) {
        int iK = bb1Var.k();
        for (int i = 0; i < iK; i++) {
            e80 e80Var = new e80(this, i);
            Character.toChars(e80Var.f(), this.b, i * 2);
            h(e80Var);
        }
    }

    public char[] c() {
        return this.b;
    }

    public bb1 d() {
        return this.a;
    }

    public int e() {
        return this.a.l();
    }

    public a f() {
        return this.c;
    }

    public Typeface g() {
        return this.d;
    }

    public void h(e80 e80Var) {
        rn1.h(e80Var, "emoji metadata cannot be null");
        rn1.b(e80Var.c() > 0, "invalid metadata codepoint length");
        this.c.c(e80Var, 0, e80Var.c() - 1);
    }
}
