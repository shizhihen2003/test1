package defpackage;

/* loaded from: classes.dex */
public class ij0 extends l60 {
    public ij0(fj0 fj0Var) {
        super(fj0Var);
    }

    @Override // defpackage.px1
    public Class a() {
        return fj0.class;
    }

    @Override // defpackage.px1
    public int getSize() {
        return ((fj0) this.a).i();
    }

    @Override // defpackage.l60, defpackage.as0
    public void initialize() {
        ((fj0) this.a).e().prepareToDraw();
    }

    @Override // defpackage.px1
    public void recycle() {
        ((fj0) this.a).stop();
        ((fj0) this.a).k();
    }
}
