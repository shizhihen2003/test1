package defpackage;

import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public abstract class wz {
    public static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    public static final vz b(fc fcVar) {
        return (vz) fcVar.getClass().getAnnotation(vz.class);
    }

    public static final int c(fc fcVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = fcVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(fcVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(fc fcVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String strC;
        rt0.f(fcVar, "<this>");
        vz vzVarB = b(fcVar);
        if (vzVarB == null) {
            return null;
        }
        a(1, vzVarB.v());
        int iC = c(fcVar);
        int i = iC < 0 ? -1 : vzVarB.l()[iC];
        String strB = wb1.a.b(fcVar);
        if (strB == null) {
            strC = vzVarB.c();
        } else {
            strC = strB + '/' + vzVarB.c();
        }
        return new StackTraceElement(strC, vzVarB.m(), vzVarB.f(), i);
    }
}
