package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class js0 implements is0 {
    public final List a;
    public final Map b;

    public js0(List list, Map map) {
        this.a = list;
        this.b = map;
    }

    @Override // defpackage.is0
    public b21 a(String str) {
        return (b21) this.b.get(str);
    }

    @Override // defpackage.is0
    public List b() {
        return this.a;
    }
}
