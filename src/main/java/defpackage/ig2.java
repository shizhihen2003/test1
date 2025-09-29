package defpackage;

/* loaded from: classes.dex */
public abstract class ig2 implements Cloneable {
    public fg2 a = me1.b();

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ig2 clone() {
        try {
            return (ig2) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final fg2 b() {
        return this.a;
    }
}
