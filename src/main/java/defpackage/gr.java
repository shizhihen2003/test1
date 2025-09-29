package defpackage;

import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class gr extends er {
    public final int a;
    public final int b;
    public boolean c;
    public int d;

    public gr(char c, char c2, int i) {
        this.a = i;
        this.b = c2;
        boolean z = true;
        if (i <= 0 ? rt0.h(c, c2) < 0 : rt0.h(c, c2) > 0) {
            z = false;
        }
        this.c = z;
        this.d = z ? c : c2;
    }

    @Override // defpackage.er
    public char a() {
        int i = this.d;
        if (i != this.b) {
            this.d = this.a + i;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }
}
