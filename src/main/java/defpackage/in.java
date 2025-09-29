package defpackage;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class in {
    public final Object a = new Object();
    public final Map b = new LinkedHashMap();
    public final Set c = new HashSet();

    public LinkedHashSet a() {
        LinkedHashSet linkedHashSet;
        synchronized (this.a) {
            linkedHashSet = new LinkedHashSet(this.b.values());
        }
        return linkedHashSet;
    }

    public void b(sm smVar) {
        synchronized (this.a) {
            try {
                for (String str : smVar.a()) {
                    b41.a("CameraRepository", "Added camera: " + str);
                    this.b.put(str, smVar.b(str));
                }
            } catch (rn e) {
                throw new bs0(e);
            }
        }
    }
}
