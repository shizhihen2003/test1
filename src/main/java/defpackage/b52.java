package defpackage;

import defpackage.a52;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class b52 implements a52.b {
    public final a a;
    public HashSet b;

    public interface a {
        void a(int i, int i2, boolean z, boolean z2);

        Set getSelection();
    }

    public b52(a aVar) {
        this.a = aVar;
    }

    @Override // a52.b
    public void a(int i) {
        this.b = new HashSet();
        Set selection = this.a.getSelection();
        if (selection != null) {
            this.b.addAll(selection);
        }
        this.b.contains(Integer.valueOf(i));
        this.a.a(i, i, !this.b.contains(Integer.valueOf(i)), true);
    }

    @Override // a52.c
    public void b(int i, int i2, boolean z) {
        while (i <= i2) {
            d(i, i, z != this.b.contains(Integer.valueOf(i)));
            i++;
        }
    }

    @Override // a52.b
    public void c(int i) {
        this.b = null;
    }

    public final void d(int i, int i2, boolean z) {
        this.a.a(i, i2, z, false);
    }
}
