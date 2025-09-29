package defpackage;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class tk0 implements zf1, vf1 {
    public static tk0 a = new tk0();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        if (obj instanceof Multimap) {
            ev0Var.x(((Multimap) obj).asMap());
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
        }
        if (type != ArrayListMultimap.class) {
            return null;
        }
        ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
        for (Map.Entry entry : r00Var.E().entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Collection) {
                arrayListMultimapCreate.putAll(entry.getKey(), (List) value);
            } else {
                arrayListMultimapCreate.put(entry.getKey(), value);
            }
        }
        return arrayListMultimapCreate;
    }

    @Override // defpackage.vf1
    public int c() {
        return 0;
    }
}
