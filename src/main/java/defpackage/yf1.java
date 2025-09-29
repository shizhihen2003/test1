package defpackage;

/* loaded from: classes2.dex */
public class yf1 extends xf1 {
    public final Object b = new Object();

    @Override // defpackage.xf1
    public Object a() {
        Object objA;
        synchronized (this.b) {
            objA = super.a();
        }
        return objA;
    }

    @Override // defpackage.xf1
    public void b() {
        synchronized (this.b) {
            super.b();
        }
    }

    @Override // defpackage.xf1
    public boolean d(Object obj) {
        boolean zD;
        synchronized (this.b) {
            zD = super.d(obj);
        }
        return zD;
    }
}
