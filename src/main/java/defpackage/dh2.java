package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import defpackage.ey1;
import defpackage.fg0;
import defpackage.gg0;

/* loaded from: classes.dex */
public abstract class dh2 {
    public static final jh2 a;
    public static final s61 b;

    public static class a extends gg0.c {
        public ey1.e a;

        public a(ey1.e eVar) {
            this.a = eVar;
        }

        @Override // gg0.c
        public void a(int i) {
            ey1.e eVar = this.a;
            if (eVar != null) {
                eVar.c(i);
            }
        }

        @Override // gg0.c
        public void b(Typeface typeface) {
            ey1.e eVar = this.a;
            if (eVar != null) {
                eVar.d(typeface);
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new ih2();
        } else if (i >= 28) {
            a = new hh2();
        } else if (i >= 26) {
            a = new gh2();
        } else if (fh2.j()) {
            a = new fh2();
        } else {
            a = new eh2();
        }
        b = new s61(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i) {
        if (context != null) {
            return Typeface.create(typeface, i);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, gg0.b[] bVarArr, int i) {
        return a.b(context, cancellationSignal, bVarArr, i);
    }

    public static Typeface c(Context context, fg0.b bVar, Resources resources, int i, String str, int i2, int i3, ey1.e eVar, Handler handler, boolean z) {
        Typeface typefaceA;
        if (bVar instanceof fg0.e) {
            fg0.e eVar2 = (fg0.e) bVar;
            Typeface typefaceG = g(eVar2.c());
            if (typefaceG != null) {
                if (eVar != null) {
                    eVar.callbackSuccessAsync(typefaceG, handler);
                }
                return typefaceG;
            }
            typefaceA = gg0.c(context, eVar2.b(), i3, !z ? eVar != null : eVar2.a() != 0, z ? eVar2.d() : -1, ey1.e.getHandler(handler), new a(eVar));
        } else {
            typefaceA = a.a(context, (fg0.c) bVar, resources, i3);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.callbackSuccessAsync(typefaceA, handler);
                } else {
                    eVar.callbackFailAsync(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            b.d(e(resources, i, str, i2, i3), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface d(Context context, Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceD = a.d(context, resources, i, str, i3);
        if (typefaceD != null) {
            b.d(e(resources, i, str, i2, i3), typefaceD);
        }
        return typefaceD;
    }

    public static String e(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface f(Resources resources, int i, String str, int i2, int i3) {
        return (Typeface) b.c(e(resources, i, str, i2, i3));
    }

    public static Typeface g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }
}
