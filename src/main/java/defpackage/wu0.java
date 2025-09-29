package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class wu0 implements cv0 {
    public static String c = "/**/";
    public String a;
    public final List b = new ArrayList();

    public wu0(String str) {
        this.a = str;
    }

    @Override // defpackage.cv0
    public void a(ev0 ev0Var, Object obj, Type type, int i) {
        c22 c22Var = ev0Var.k;
        int i2 = d22.BrowserSecure.a;
        if ((i & i2) != 0 || c22Var.h(i2)) {
            c22Var.write(c);
        }
        c22Var.write(this.a);
        c22Var.write(40);
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            if (i3 != 0) {
                c22Var.write(44);
            }
            ev0Var.x(this.b.get(i3));
        }
        c22Var.write(41);
    }

    public void b(Object obj) {
        this.b.add(obj);
    }

    public String toString() {
        return ju0.r(this);
    }
}
