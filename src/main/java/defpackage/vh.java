package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class vh {
    public final uh a;
    public final Set b;

    public vh(uh uhVar) {
        this.a = uhVar;
        this.b = uhVar != null ? new HashSet(uhVar.a()) : Collections.emptySet();
    }
}
