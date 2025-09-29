package defpackage;

import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public class uf1 implements zf1, vf1 {
    public static final uf1 a = new uf1();

    @Override // defpackage.zf1
    public final void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        c22 c22Var = ev0Var.k;
        Object[] objArr = (Object[]) obj;
        if (obj == null) {
            c22Var.F(d22.WriteNullListAsEmpty);
            return;
        }
        int length = objArr.length;
        int i2 = length - 1;
        if (i2 == -1) {
            c22Var.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        x12 x12Var = ev0Var.r;
        ev0Var.u(x12Var, obj, obj2, 0);
        try {
            c22Var.append('[');
            if (c22Var.i(d22.PrettyFormat)) {
                ev0Var.q();
                ev0Var.t();
                for (int i3 = 0; i3 < length; i3++) {
                    if (i3 != 0) {
                        c22Var.write(44);
                        ev0Var.t();
                    }
                    ev0Var.B(objArr[i3], Integer.valueOf(i3));
                }
                ev0Var.j();
                ev0Var.t();
                c22Var.write(93);
                ev0Var.r = x12Var;
                return;
            }
            Class<?> cls = null;
            zf1 zf1VarO = null;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj3 = objArr[i4];
                if (obj3 == null) {
                    c22Var.append("null,");
                } else {
                    if (ev0Var.i(obj3)) {
                        ev0Var.A(obj3);
                    } else {
                        Class<?> cls2 = obj3.getClass();
                        if (cls2 == cls) {
                            zf1VarO.a(ev0Var, obj3, Integer.valueOf(i4), null, 0);
                        } else {
                            zf1VarO = ev0Var.o(cls2);
                            zf1VarO.a(ev0Var, obj3, Integer.valueOf(i4), null, 0);
                            cls = cls2;
                        }
                    }
                    c22Var.append(',');
                }
            }
            Object obj4 = objArr[i2];
            if (obj4 == null) {
                c22Var.append("null]");
            } else {
                if (ev0Var.i(obj4)) {
                    ev0Var.A(obj4);
                } else {
                    ev0Var.B(obj4, Integer.valueOf(i2));
                }
                c22Var.append(']');
            }
            ev0Var.r = x12Var;
        } catch (Throwable th) {
            ev0Var.r = x12Var;
            throw th;
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        Class<?> clsP;
        Type type2;
        qu0 qu0Var = r00Var.f;
        int iA = qu0Var.A();
        Type type3 = null;
        if (iA == 8) {
            qu0Var.o(16);
            return null;
        }
        if (iA == 4 || iA == 26) {
            byte[] bArrR = qu0Var.r();
            qu0Var.o(16);
            if (bArrR.length != 0 || type == byte[].class) {
                return bArrR;
            }
            return null;
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            if (genericComponentType instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable) genericComponentType;
                Type type4 = r00Var.i().e;
                if (type4 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type4;
                    Type rawType = parameterizedType.getRawType();
                    if (rawType instanceof Class) {
                        TypeVariable[] typeParameters = ((Class) rawType).getTypeParameters();
                        for (int i = 0; i < typeParameters.length; i++) {
                            if (typeParameters[i].getName().equals(typeVariable.getName())) {
                                type3 = parameterizedType.getActualTypeArguments()[i];
                            }
                        }
                    }
                    if (type3 instanceof Class) {
                        clsP = (Class) type3;
                        type2 = genericComponentType;
                    } else {
                        clsP = Object.class;
                        type2 = genericComponentType;
                    }
                } else {
                    clsP = bh2.P(typeVariable.getBounds()[0]);
                    type2 = genericComponentType;
                }
            } else {
                clsP = bh2.P(genericComponentType);
                type2 = genericComponentType;
            }
        } else {
            Class<?> componentType = ((Class) type).getComponentType();
            clsP = componentType;
            type2 = componentType;
        }
        ku0 ku0Var = new ku0();
        r00Var.A(type2, ku0Var, obj);
        return e(r00Var, clsP, ku0Var);
    }

    @Override // defpackage.vf1
    public int c() {
        return 14;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(defpackage.r00 r12, java.lang.Class r13, defpackage.ku0 r14) throws java.lang.ArrayIndexOutOfBoundsException, java.lang.IllegalArgumentException, java.lang.NegativeArraySizeException {
        /*
            r11 = this;
            r0 = 0
            if (r14 != 0) goto L4
            return r0
        L4:
            int r1 = r14.size()
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r13, r1)
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r1) goto L65
            java.lang.Object r5 = r14.get(r4)
            if (r5 != r14) goto L1a
            java.lang.reflect.Array.set(r2, r4, r2)
            goto L62
        L1a:
            boolean r6 = r13.isArray()
            if (r6 == 0) goto L31
            boolean r6 = r13.isInstance(r5)
            if (r6 == 0) goto L27
            goto L2d
        L27:
            ku0 r5 = (defpackage.ku0) r5
            java.lang.Object r5 = r11.e(r12, r13, r5)
        L2d:
            java.lang.reflect.Array.set(r2, r4, r5)
            goto L62
        L31:
            boolean r6 = r5 instanceof defpackage.ku0
            if (r6 == 0) goto L54
            r6 = r5
            ku0 r6 = (defpackage.ku0) r6
            int r7 = r6.size()
            r8 = r3
            r9 = r8
        L3e:
            if (r8 >= r7) goto L4d
            java.lang.Object r10 = r6.get(r8)
            if (r10 != r14) goto L4a
            r6.set(r4, r2)
            r9 = 1
        L4a:
            int r8 = r8 + 1
            goto L3e
        L4d:
            if (r9 == 0) goto L54
            java.lang.Object[] r6 = r6.toArray()
            goto L55
        L54:
            r6 = r0
        L55:
            if (r6 != 0) goto L5f
            wj1 r6 = r12.h()
            java.lang.Object r6 = defpackage.bh2.f(r5, r13, r6)
        L5f:
            java.lang.reflect.Array.set(r2, r4, r6)
        L62:
            int r4 = r4 + 1
            goto Le
        L65:
            r14.C(r2)
            r14.B(r13)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf1.e(r00, java.lang.Class, ku0):java.lang.Object");
    }
}
