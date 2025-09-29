package defpackage;

import android.graphics.PointF;
import cn.leancloud.im.v2.Conversation;
import defpackage.e50;
import defpackage.zy0;

/* loaded from: classes.dex */
public class f50 implements mk2 {
    public static final f50 a = new f50();
    public static final zy0.a b = zy0.a.a("t", "f", "s", "j", Conversation.TRANSIENT, "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // defpackage.mk2
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e50 a(zy0 zy0Var, float f) {
        e50.a aVar = e50.a.CENTER;
        zy0Var.d();
        e50.a aVar2 = aVar;
        String strN = null;
        String strN2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fK = 0.0f;
        float fK2 = 0.0f;
        float fK3 = 0.0f;
        float fK4 = 0.0f;
        int iL = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zI = true;
        while (zy0Var.h()) {
            switch (zy0Var.r(b)) {
                case 0:
                    strN = zy0Var.n();
                    break;
                case 1:
                    strN2 = zy0Var.n();
                    break;
                case 2:
                    fK = (float) zy0Var.k();
                    break;
                case 3:
                    int iL2 = zy0Var.l();
                    aVar2 = e50.a.CENTER;
                    if (iL2 <= aVar2.ordinal() && iL2 >= 0) {
                        aVar2 = e50.a.values()[iL2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case 4:
                    iL = zy0Var.l();
                    break;
                case 5:
                    fK2 = (float) zy0Var.k();
                    break;
                case 6:
                    fK3 = (float) zy0Var.k();
                    break;
                case 7:
                    iD = cz0.d(zy0Var);
                    break;
                case 8:
                    iD2 = cz0.d(zy0Var);
                    break;
                case 9:
                    fK4 = (float) zy0Var.k();
                    break;
                case 10:
                    zI = zy0Var.i();
                    break;
                case 11:
                    zy0Var.b();
                    PointF pointF3 = new PointF(((float) zy0Var.k()) * f, ((float) zy0Var.k()) * f);
                    zy0Var.e();
                    pointF = pointF3;
                    break;
                case 12:
                    zy0Var.b();
                    PointF pointF4 = new PointF(((float) zy0Var.k()) * f, ((float) zy0Var.k()) * f);
                    zy0Var.e();
                    pointF2 = pointF4;
                    break;
                default:
                    zy0Var.s();
                    zy0Var.t();
                    break;
            }
        }
        zy0Var.f();
        return new e50(strN, strN2, fK, aVar2, iL, fK2, fK3, iD, iD2, fK4, zI, pointF, pointF2);
    }
}
