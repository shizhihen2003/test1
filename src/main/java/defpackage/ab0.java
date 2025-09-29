package defpackage;

/* loaded from: classes.dex */
public class ab0 {
    public final Object a = new Object();
    public final sl b;
    public int c;

    public ab0(sl slVar, int i) {
        this.b = slVar;
        this.c = i;
    }

    public int a() {
        int i;
        synchronized (this.a) {
            i = this.c;
        }
        return i;
    }

    public void b(int i) {
        synchronized (this.a) {
            this.c = i;
        }
    }
}
