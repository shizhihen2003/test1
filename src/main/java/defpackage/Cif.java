package defpackage;

import com.facebook.hermes.intl.Constants;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: if, reason: invalid class name */
/* loaded from: classes.dex */
public class Cif implements zf1, vf1 {
    public static final Cif a = new Cif();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            c22Var.F(d22.WriteNullBooleanAsFalse);
        } else if (bool.booleanValue()) {
            c22Var.write("true");
        } else {
            c22Var.write(Constants.CASEFIRST_FALSE);
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        Boolean boolK;
        qu0 qu0Var = r00Var.f;
        try {
            if (qu0Var.A() == 6) {
                qu0Var.o(16);
                boolK = Boolean.TRUE;
            } else if (qu0Var.A() == 7) {
                qu0Var.o(16);
                boolK = Boolean.FALSE;
            } else if (qu0Var.A() == 2) {
                int iL = qu0Var.l();
                qu0Var.o(16);
                boolK = iL == 1 ? Boolean.TRUE : Boolean.FALSE;
            } else {
                Object objU = r00Var.u();
                if (objU == null) {
                    return null;
                }
                boolK = bh2.k(objU);
            }
            return type == AtomicBoolean.class ? new AtomicBoolean(boolK.booleanValue()) : boolK;
        } catch (Exception e) {
            throw new ou0("parseBoolean error, field : " + obj, e);
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 6;
    }
}
