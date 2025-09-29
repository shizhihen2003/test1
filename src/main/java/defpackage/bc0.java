package defpackage;

import defpackage.my1;

/* loaded from: classes2.dex */
public abstract class bc0 {
    public static final boolean a = false;

    static {
        Object objA;
        try {
            my1.a aVar = my1.a;
            objA = my1.a(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            my1.a aVar2 = my1.a;
            objA = my1.a(oy1.a(th));
        }
        my1.d(objA);
    }

    public static final boolean a() {
        return a;
    }
}
