package defpackage;

import cn.leancloud.command.SessionControlPacket;
import com.alibaba.idst.nui.Constants;
import defpackage.lx2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class lw2 extends ev2 {
    public byte[] l;
    public String m;

    public lw2(byte[] bArr, String str) {
        this.m = Constants.ModeFullCloud;
        this.l = (byte[]) bArr.clone();
        this.m = str;
        f(lx2.a.SINGLE);
        h(lx2.c.HTTP);
    }

    @Override // defpackage.lx2
    public final boolean p() {
        return false;
    }

    @Override // defpackage.lx2
    public final Map q() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.l.length));
        return map;
    }

    @Override // defpackage.lx2
    public final Map s() {
        return null;
    }

    @Override // defpackage.lx2
    public final String t() {
        String strU = mv2.u(vv2.b);
        String str = this.m;
        byte[] bArrO = mv2.o(vv2.a);
        byte[] bArr = new byte[bArrO.length + 50];
        System.arraycopy(this.l, 0, bArr, 0, 50);
        System.arraycopy(bArrO, 0, bArr, 50, bArrO.length);
        return String.format(strU, Constants.ModeFullCloud, str, Constants.ModeFullCloud, SessionControlPacket.SessionControlOp.OPEN, fv2.b(bArr));
    }

    @Override // defpackage.lx2
    public final byte[] u() {
        return this.l;
    }
}
