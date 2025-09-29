package defpackage;

import android.graphics.PointF;
import defpackage.mc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class az1 implements j32, mc.b {
    public final x51 a;
    public final String b;
    public final mc c;
    public b32 d;

    public az1(x51 x51Var, oc ocVar, zy1 zy1Var) {
        this.a = x51Var;
        this.b = zy1Var.c();
        mc mcVarA = zy1Var.b().a();
        this.c = mcVarA;
        ocVar.j(mcVarA);
        mcVarA.a(this);
    }

    public static int f(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    public static int g(int i, int i2) {
        return i - (f(i, i2) * i2);
    }

    @Override // mc.b
    public void a() {
        this.a.invalidateSelf();
    }

    @Override // defpackage.fw
    public void c(List list, List list2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @Override // defpackage.j32
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.b32 d(defpackage.b32 r19) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az1.d(b32):b32");
    }

    public mc h() {
        return this.c;
    }

    public final b32 j(b32 b32Var) {
        List listA = b32Var.a();
        boolean zD = b32Var.d();
        int size = listA.size() - 1;
        int i = 0;
        while (size >= 0) {
            ry ryVar = (ry) listA.get(size);
            ry ryVar2 = (ry) listA.get(g(size - 1, listA.size()));
            PointF pointFC = (size != 0 || zD) ? ryVar2.c() : b32Var.b();
            i = (((size != 0 || zD) ? ryVar2.b() : pointFC).equals(pointFC) && ryVar.a().equals(pointFC) && !(!b32Var.d() && size == 0 && size == listA.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        b32 b32Var2 = this.d;
        if (b32Var2 == null || b32Var2.a().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new ry());
            }
            this.d = new b32(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.d.e(zD);
        return this.d;
    }
}
