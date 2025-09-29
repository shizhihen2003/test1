package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public class p8 extends oc0 {
    public final Type c;
    public int d;
    public vf1 e;

    public p8(wj1 wj1Var, Class cls, pc0 pc0Var) {
        super(cls, pc0Var);
        Type type = pc0Var.f;
        if (!(type instanceof ParameterizedType)) {
            this.c = Object.class;
            return;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            if (upperBounds.length == 1) {
                type2 = upperBounds[0];
            }
        }
        this.c = type2;
    }

    @Override // defpackage.oc0
    public int b() {
        return 14;
    }

    @Override // defpackage.oc0
    public void d(r00 r00Var, Object obj, Type type, Map map) {
        qu0 qu0Var = r00Var.f;
        int iA = qu0Var.A();
        if (iA == 8 || (iA == 4 && qu0Var.t().length() == 0)) {
            if (obj == null) {
                map.put(this.a.a, null);
                return;
            } else {
                i(obj, null);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        tj1 tj1VarI = r00Var.i();
        r00Var.O(tj1VarI, obj, this.a.a);
        k(r00Var, type, arrayList);
        r00Var.Q(tj1VarI);
        if (obj == null) {
            map.put(this.a.a, arrayList);
        } else {
            h(obj, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(defpackage.r00 r13, java.lang.reflect.Type r14, java.util.Collection r15) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p8.k(r00, java.lang.reflect.Type, java.util.Collection):void");
    }
}
