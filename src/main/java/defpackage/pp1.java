package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class pp1 {
    public static final fv1 a(ey eyVar, wx wxVar, int i, qf qfVar, iy iyVar, Function1 function1, Function2 function2) throws Throwable {
        qp1 qp1Var = new qp1(xx.e(eyVar, wxVar), zq.b(i, qfVar, null, 4, null));
        if (function1 != null) {
            qp1Var.V(function1);
        }
        qp1Var.A0(iyVar, qp1Var, function2);
        return qp1Var;
    }

    public static /* synthetic */ fv1 b(ey eyVar, wx wxVar, int i, qf qfVar, iy iyVar, Function1 function1, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wxVar = p80.a;
        }
        wx wxVar2 = wxVar;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            qfVar = qf.SUSPEND;
        }
        qf qfVar2 = qfVar;
        if ((i2 & 8) != 0) {
            iyVar = iy.DEFAULT;
        }
        iy iyVar2 = iyVar;
        if ((i2 & 16) != 0) {
            function1 = null;
        }
        return a(eyVar, wxVar2, i3, qfVar2, iyVar2, function1, function2);
    }
}
