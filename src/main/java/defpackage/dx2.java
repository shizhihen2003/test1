package defpackage;

import defpackage.lx2;
import java.util.Map;

/* loaded from: classes.dex */
public final class dx2 extends lx2 {
    public byte[] l;
    public Map m;

    public dx2(byte[] bArr, Map map) {
        this.l = bArr;
        this.m = map;
        f(lx2.a.SINGLE);
        h(lx2.c.HTTPS);
    }

    @Override // defpackage.lx2
    public final Map q() {
        return null;
    }

    @Override // defpackage.lx2
    public final Map s() {
        return this.m;
    }

    @Override // defpackage.lx2
    public final String t() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // defpackage.lx2
    public final byte[] u() {
        return this.l;
    }
}
