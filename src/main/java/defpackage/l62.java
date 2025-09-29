package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* loaded from: classes2.dex */
public class l62 implements e20 {
    public final char a;
    public int b = 0;
    public LinkedList c = new LinkedList();

    public l62(char c) {
        this.a = c;
    }

    @Override // defpackage.e20
    public int a(f20 f20Var, f20 f20Var2) {
        return g(f20Var.length()).a(f20Var, f20Var2);
    }

    @Override // defpackage.e20
    public void b(kc2 kc2Var, kc2 kc2Var2, int i) {
        g(i).b(kc2Var, kc2Var2, i);
    }

    @Override // defpackage.e20
    public char c() {
        return this.a;
    }

    @Override // defpackage.e20
    public int d() {
        return this.b;
    }

    @Override // defpackage.e20
    public char e() {
        return this.a;
    }

    public void f(e20 e20Var) {
        int iD = e20Var.d();
        ListIterator listIterator = this.c.listIterator();
        while (listIterator.hasNext()) {
            int iD2 = ((e20) listIterator.next()).d();
            if (iD > iD2) {
                listIterator.previous();
                listIterator.add(e20Var);
                return;
            } else if (iD == iD2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + iD);
            }
        }
        this.c.add(e20Var);
        this.b = iD;
    }

    public final e20 g(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            e20 e20Var = (e20) it.next();
            if (e20Var.d() <= i) {
                return e20Var;
            }
        }
        return (e20) this.c.getFirst();
    }
}
