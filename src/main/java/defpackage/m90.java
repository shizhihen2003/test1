package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class m90 extends v implements k90, Serializable {
    public final Enum[] a;

    public m90(Enum[] enumArr) {
        rt0.f(enumArr, "entries");
        this.a = enumArr;
    }

    private final Object writeReplace() {
        return new n90(this.a);
    }

    @Override // defpackage.p, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return d((Enum) obj);
        }
        return false;
    }

    public boolean d(Enum r3) {
        rt0.f(r3, "element");
        return ((Enum) c9.u(this.a, r3.ordinal())) == r3;
    }

    @Override // defpackage.v, java.util.List
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Enum get(int i) {
        v.Companion.b(i, this.a.length);
        return this.a[i];
    }

    public int g(Enum r3) {
        rt0.f(r3, "element");
        int iOrdinal = r3.ordinal();
        if (((Enum) c9.u(this.a, iOrdinal)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.p
    public int getSize() {
        return this.a.length;
    }

    public int h(Enum r2) {
        rt0.f(r2, "element");
        return indexOf(r2);
    }

    @Override // defpackage.v, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return g((Enum) obj);
        }
        return -1;
    }

    @Override // defpackage.v, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return h((Enum) obj);
        }
        return -1;
    }
}
