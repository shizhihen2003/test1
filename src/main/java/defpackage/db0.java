package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class db0 {
    public static final Object a = new Object();
    public static final Map b = new HashMap();

    public static yl a(Object obj) {
        yl ylVar;
        synchronized (a) {
            ylVar = (yl) b.get(obj);
        }
        return ylVar == null ? yl.a : ylVar;
    }
}
