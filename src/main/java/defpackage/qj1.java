package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes.dex */
public class qj1 implements ParameterizedType {
    public final Type[] a;
    public final Type b;
    public final Type c;

    public qj1(Type[] typeArr, Type type, Type type2) {
        this.a = typeArr;
        this.b = type;
        this.c = type2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        qj1 qj1Var = (qj1) obj;
        if (!Arrays.equals(this.a, qj1Var.a)) {
            return false;
        }
        Type type = this.b;
        if (type == null ? qj1Var.b != null : !type.equals(qj1Var.b)) {
            return false;
        }
        Type type2 = this.c;
        Type type3 = qj1Var.c;
        return type2 != null ? type2.equals(type3) : type3 == null;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.c;
    }

    public int hashCode() {
        Type[] typeArr = this.a;
        int iHashCode = (typeArr != null ? Arrays.hashCode(typeArr) : 0) * 31;
        Type type = this.b;
        int iHashCode2 = (iHashCode + (type != null ? type.hashCode() : 0)) * 31;
        Type type2 = this.c;
        return iHashCode2 + (type2 != null ? type2.hashCode() : 0);
    }
}
