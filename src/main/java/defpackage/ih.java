package defpackage;

/* loaded from: classes.dex */
public final class ih extends q8 {
    public int j;

    @Override // defpackage.e42, java.util.Map
    public void clear() {
        this.j = 0;
        super.clear();
    }

    @Override // defpackage.e42, java.util.Map
    public int hashCode() {
        if (this.j == 0) {
            this.j = super.hashCode();
        }
        return this.j;
    }

    @Override // defpackage.e42
    public void j(e42 e42Var) {
        this.j = 0;
        super.j(e42Var);
    }

    @Override // defpackage.e42
    public Object k(int i) {
        this.j = 0;
        return super.k(i);
    }

    @Override // defpackage.e42
    public Object l(int i, Object obj) {
        this.j = 0;
        return super.l(i, obj);
    }

    @Override // defpackage.e42, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.j = 0;
        return super.put(obj, obj2);
    }
}
