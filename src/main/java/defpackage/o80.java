package defpackage;

/* loaded from: classes2.dex */
public final class o80 implements rr0 {
    public final boolean a;

    public o80(boolean z) {
        this.a = z;
    }

    @Override // defpackage.rr0
    public boolean a() {
        return this.a;
    }

    @Override // defpackage.rr0
    public pe1 d() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(a() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
