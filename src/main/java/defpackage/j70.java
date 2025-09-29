package defpackage;

/* loaded from: classes.dex */
public class j70 implements dw {
    public dw a;

    public void a(dw dwVar) {
        this.a = dwVar;
    }

    @Override // defpackage.dw
    public void accept(Object obj) {
        rt0.d(this.a, "Listener is not set.");
        this.a.accept(obj);
    }
}
