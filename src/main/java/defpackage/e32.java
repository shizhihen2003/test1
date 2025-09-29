package defpackage;

import android.graphics.Path;
import cn.leancloud.im.v2.Conversation;
import defpackage.zy0;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class e32 {
    public static final zy0.a a = zy0.a.a("nm", Conversation.CREATOR, "o", "fillEnabled", "r", "hd");

    public static d32 a(zy0 zy0Var, w41 w41Var) {
        v4 v4Var = null;
        String strN = null;
        s4 s4VarC = null;
        boolean zI = false;
        boolean zI2 = false;
        int iL = 1;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                s4VarC = i5.c(zy0Var, w41Var);
            } else if (iR == 2) {
                v4Var = i5.h(zy0Var, w41Var);
            } else if (iR == 3) {
                zI = zy0Var.i();
            } else if (iR == 4) {
                iL = zy0Var.l();
            } else if (iR != 5) {
                zy0Var.s();
                zy0Var.t();
            } else {
                zI2 = zy0Var.i();
            }
        }
        if (v4Var == null) {
            v4Var = new v4(Collections.singletonList(new h01(100)));
        }
        return new d32(strN, zI, iL == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, s4VarC, v4Var, zI2);
    }
}
