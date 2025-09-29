package defpackage;

import android.util.ArrayMap;
import java.util.Map;

/* loaded from: classes.dex */
public class qc1 extends hb2 {
    public qc1(Map map) {
        super(map);
    }

    public static qc1 f() {
        return new qc1(new ArrayMap());
    }

    public static qc1 g(hb2 hb2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : hb2Var.d()) {
            arrayMap.put(str, hb2Var.c(str));
        }
        return new qc1(arrayMap);
    }

    public void e(hb2 hb2Var) {
        Map map;
        Map map2 = this.a;
        if (map2 == null || (map = hb2Var.a) == null) {
            return;
        }
        map2.putAll(map);
    }

    public void h(String str, Object obj) {
        this.a.put(str, obj);
    }
}
