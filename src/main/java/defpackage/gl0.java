package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public abstract class gl0 implements bl0 {
    public byte[] a;
    public TreeMap b = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    @Override // defpackage.fl0
    public Iterator c() {
        return Collections.unmodifiableSet(this.b.keySet()).iterator();
    }

    @Override // defpackage.bl0
    public void d(String str, String str2) {
        this.b.put(str, str2);
    }

    @Override // defpackage.fl0
    public boolean f(String str) {
        return this.b.containsKey(str);
    }

    @Override // defpackage.fl0
    public byte[] getContent() {
        return this.a;
    }

    @Override // defpackage.fl0
    public String j(String str) {
        String str2 = (String) this.b.get(str);
        return str2 == null ? "" : str2;
    }
}
