package defpackage;

import defpackage.b0;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class h21 extends n {
    public h21(Function1 function1) {
        super(function1);
    }

    @Override // defpackage.n
    public final boolean F() {
        return true;
    }

    @Override // defpackage.n
    public final boolean G() {
        return true;
    }

    @Override // defpackage.n
    public void J(Object obj, ts tsVar) {
        ji2 ji2VarC = null;
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                ji2 ji2VarC2 = null;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    j12 j12Var = (j12) arrayList.get(size);
                    if (j12Var instanceof b0.a) {
                        Function1 function1 = this.a;
                        ji2VarC2 = function1 != null ? vh1.c(function1, ((b0.a) j12Var).d, ji2VarC2) : null;
                    } else {
                        j12Var.A(tsVar);
                    }
                }
                ji2VarC = ji2VarC2;
            } else {
                j12 j12Var2 = (j12) obj;
                if (j12Var2 instanceof b0.a) {
                    Function1 function12 = this.a;
                    if (function12 != null) {
                        ji2VarC = vh1.c(function12, ((b0.a) j12Var2).d, null);
                    }
                } else {
                    j12Var2.A(tsVar);
                }
            }
        }
        if (ji2VarC != null) {
            throw ji2VarC;
        }
    }

    @Override // defpackage.b0
    public final boolean q() {
        return false;
    }

    @Override // defpackage.b0
    public final boolean r() {
        return false;
    }

    @Override // defpackage.b0
    public Object u(Object obj) {
        gv1 gv1VarW;
        do {
            Object objU = super.u(obj);
            ha2 ha2Var = o.b;
            if (objU == ha2Var) {
                return ha2Var;
            }
            if (objU != o.c) {
                if (objU instanceof ts) {
                    return objU;
                }
                throw new IllegalStateException(("Invalid offerInternal result " + objU).toString());
            }
            gv1VarW = w(obj);
            if (gv1VarW == null) {
                return ha2Var;
            }
        } while (!(gv1VarW instanceof ts));
        return gv1VarW;
    }
}
