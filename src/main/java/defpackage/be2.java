package defpackage;

import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public class be2 extends kv0 {
    public be2(wj1 wj1Var, Class cls) {
        super(wj1Var, cls, cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    @Override // defpackage.kv0, defpackage.vf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(defpackage.r00 r17, java.lang.reflect.Type r18, java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be2.b(r00, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.kv0, defpackage.vf1
    public int c() {
        return 12;
    }

    public final Throwable s(String str, Throwable th, Class cls) throws SecurityException {
        Constructor<?> constructor = null;
        Constructor<?> constructor2 = null;
        Constructor<?> constructor3 = null;
        for (Constructor<?> constructor4 : cls.getConstructors()) {
            Class<?>[] parameterTypes = constructor4.getParameterTypes();
            if (parameterTypes.length == 0) {
                constructor3 = constructor4;
            } else if (parameterTypes.length == 1 && parameterTypes[0] == String.class) {
                constructor2 = constructor4;
            } else if (parameterTypes.length == 2 && parameterTypes[0] == String.class && parameterTypes[1] == Throwable.class) {
                constructor = constructor4;
            }
        }
        if (constructor != null) {
            return (Throwable) constructor.newInstance(str, th);
        }
        if (constructor2 != null) {
            return (Throwable) constructor2.newInstance(str);
        }
        if (constructor3 != null) {
            return (Throwable) constructor3.newInstance(new Object[0]);
        }
        return null;
    }
}
