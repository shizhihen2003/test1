package defpackage;

import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class hb2 {
    public static final hb2 b = new hb2(new ArrayMap());
    public final Map a;

    public hb2(Map map) {
        this.a = map;
    }

    public static hb2 a() {
        return b;
    }

    public static hb2 b(hb2 hb2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : hb2Var.d()) {
            arrayMap.put(str, hb2Var.c(str));
        }
        return new hb2(arrayMap);
    }

    public Object c(String str) {
        return this.a.get(str);
    }

    public Set d() {
        return this.a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
