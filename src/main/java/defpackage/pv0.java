package defpackage;

import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class pv0 implements vf1 {
    public static final pv0 a = new pv0();

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        if (!(type instanceof GenericArrayType)) {
            return (!(type instanceof Class) || type == Object.class || type == Serializable.class || type == Cloneable.class || type == Closeable.class || type == Comparable.class) ? r00Var.y(obj) : r00Var.G(type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        if (genericComponentType instanceof TypeVariable) {
            genericComponentType = ((TypeVariable) genericComponentType).getBounds()[0];
        }
        ArrayList arrayList = new ArrayList();
        r00Var.z(genericComponentType, arrayList);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) bh2.h0(genericComponentType), arrayList.size());
        arrayList.toArray(objArr);
        return objArr;
    }

    @Override // defpackage.vf1
    public int c() {
        return 12;
    }
}
