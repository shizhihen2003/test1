package defpackage;

import com.alibaba.idst.nui.FileUtil;
import defpackage.vx;

/* loaded from: classes2.dex */
public class n21 implements t52 {
    @Override // defpackage.t52
    public Object a(w81 w81Var, nw1 nw1Var) {
        if (vx.a.BULLET == vx.a.c(nw1Var)) {
            return new gg(w81Var.e(), ((Integer) vx.b.c(nw1Var)).intValue());
        }
        return new ui1(w81Var.e(), String.valueOf(vx.c.c(nw1Var)) + FileUtil.FILE_EXTENSION_SEPARATOR + (char) 160);
    }
}
