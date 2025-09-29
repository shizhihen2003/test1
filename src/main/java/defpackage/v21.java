package defpackage;

import com.bumptech.glide.load.data.a;
import defpackage.e00;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class v21 {
    public final Class a;
    public final ym1 b;
    public final List c;
    public final String d;

    public v21(Class cls, Class cls2, Class cls3, List list, ym1 ym1Var) {
        this.a = cls;
        this.b = ym1Var;
        this.c = (List) qn1.c(list);
        this.d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public px1 a(a aVar, ji1 ji1Var, int i, int i2, e00.a aVar2) {
        List list = (List) qn1.d(this.b.acquire());
        try {
            return b(aVar, ji1Var, i, i2, aVar2, list);
        } finally {
            this.b.release(list);
        }
    }

    public final px1 b(a aVar, ji1 ji1Var, int i, int i2, e00.a aVar2, List list) throws rj0 {
        int size = this.c.size();
        px1 px1VarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                px1VarA = ((e00) this.c.get(i3)).a(aVar, i, i2, ji1Var, aVar2);
            } catch (rj0 e) {
                list.add(e);
            }
            if (px1VarA != null) {
                break;
            }
        }
        if (px1VarA != null) {
            return px1VarA;
        }
        throw new rj0(this.d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.c.toArray()) + '}';
    }
}
