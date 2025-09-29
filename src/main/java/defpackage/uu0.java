package defpackage;

import com.alibaba.idst.nui.FileUtil;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class uu0 implements vf1 {
    public static final uu0 a = new uu0();

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        int iA;
        ru0 ru0Var = (ru0) r00Var.o();
        String strB = ru0Var.b(r00Var.r());
        ru0Var.i();
        int iA2 = ru0Var.A();
        if (iA2 == 25) {
            String strB2 = ru0Var.b(r00Var.r());
            strB = (strB + FileUtil.FILE_EXTENSION_SEPARATOR) + strB2;
            ru0Var.i();
            iA2 = ru0Var.A();
        }
        wu0 wu0Var = new wu0(strB);
        if (iA2 != 10) {
            throw new ou0("illegal jsonp : " + ru0Var.d());
        }
        ru0Var.i();
        while (true) {
            wu0Var.b(r00Var.u());
            iA = ru0Var.A();
            if (iA != 16) {
                break;
            }
            ru0Var.i();
        }
        if (iA == 11) {
            ru0Var.i();
            if (ru0Var.A() == 24) {
                ru0Var.i();
            }
            return wu0Var;
        }
        throw new ou0("illegal jsonp : " + ru0Var.d());
    }

    @Override // defpackage.vf1
    public int c() {
        return 0;
    }
}
