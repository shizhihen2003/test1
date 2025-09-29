package defpackage;

/* loaded from: classes.dex */
public abstract class j42 implements px1 {
    public final Object a;

    public j42(Object obj) {
        this.a = qn1.d(obj);
    }

    @Override // defpackage.px1
    public Class a() {
        return this.a.getClass();
    }

    @Override // defpackage.px1
    public final Object get() {
        return this.a;
    }

    @Override // defpackage.px1
    public final int getSize() {
        return 1;
    }

    @Override // defpackage.px1
    public void recycle() {
    }
}
