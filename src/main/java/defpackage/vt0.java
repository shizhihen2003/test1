package defpackage;

/* loaded from: classes2.dex */
public class vt0 extends Exception {
    private static final long serialVersionUID = 3731842424390998726L;
    public final int a;

    public vt0(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public vt0(int i, String str) {
        super(str);
        this.a = i;
    }

    public vt0(int i, Throwable th) {
        super(th);
        this.a = i;
    }
}
