package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ed0 extends IOException {
    public final int a;
    public final Map b;
    public final Map c;

    public ed0(int i, Map map, Map map2) {
        super(td0.n("response code error: %d, \n request headers: %s \n response headers: %s", Integer.valueOf(i), map, map2));
        this.a = i;
        this.b = a(map);
        this.c = a(map);
    }

    public static Map a(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        return map2;
    }

    public int b() {
        return this.a;
    }
}
