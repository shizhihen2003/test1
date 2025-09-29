package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* loaded from: classes3.dex */
public abstract class yc1 implements a41, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;

    @Override // defpackage.a41
    public abstract String getName();

    public Object readResolve() throws ObjectStreamException {
        return c41.j(getName());
    }
}
