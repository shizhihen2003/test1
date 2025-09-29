package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class e00 {
    public final Class a;
    public final List b;
    public final dy1 c;
    public final ym1 d;
    public final String e;

    public interface a {
        px1 a(px1 px1Var);
    }

    public e00(Class cls, Class cls2, Class cls3, List list, dy1 dy1Var, ym1 ym1Var) {
        this.a = cls;
        this.b = list;
        this.c = dy1Var;
        this.d = ym1Var;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public px1 a(com.bumptech.glide.load.data.a aVar, int i, int i2, ji1 ji1Var, a aVar2) {
        return this.c.a(aVar2.a(b(aVar, i, i2, ji1Var)), ji1Var);
    }

    public final px1 b(com.bumptech.glide.load.data.a aVar, int i, int i2, ji1 ji1Var) {
        List list = (List) qn1.d(this.d.acquire());
        try {
            return c(aVar, i, i2, ji1Var, list);
        } finally {
            this.d.release(list);
        }
    }

    public final px1 c(com.bumptech.glide.load.data.a aVar, int i, int i2, ji1 ji1Var, List list) throws rj0 {
        int size = this.b.size();
        px1 px1VarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            vx1 vx1Var = (vx1) this.b.get(i3);
            try {
                if (vx1Var.a(aVar.a(), ji1Var)) {
                    px1VarB = vx1Var.b(aVar.a(), i, i2, ji1Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to decode data for ");
                    sb.append(vx1Var);
                }
                list.add(e);
            }
            if (px1VarB != null) {
                break;
            }
        }
        if (px1VarB != null) {
            return px1VarB;
        }
        throw new rj0(this.e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
