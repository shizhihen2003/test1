package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class uv1 implements zf1, vf1 {
    public static final uv1 a = new uv1();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        ev0Var.x(obj instanceof AtomicReference ? ((AtomicReference) obj).get() : ((Reference) obj).get());
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Object objG = r00Var.G(parameterizedType.getActualTypeArguments()[0]);
        Type rawType = parameterizedType.getRawType();
        if (rawType == AtomicReference.class) {
            return new AtomicReference(objG);
        }
        if (rawType == WeakReference.class) {
            return new WeakReference(objG);
        }
        if (rawType == SoftReference.class) {
            return new SoftReference(objG);
        }
        throw new UnsupportedOperationException(rawType.toString());
    }

    @Override // defpackage.vf1
    public int c() {
        return 12;
    }
}
