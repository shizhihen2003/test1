package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import defpackage.gg0;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public abstract class eg0 {
    public static final s61 a = new s61(16);
    public static final ExecutorService b = yw1.a("fonts-androidx", 10, 10000);
    public static final Object c = new Object();
    public static final e42 d = new e42();

    public class a implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ cg0 c;
        public final /* synthetic */ int d;

        public a(String str, Context context, cg0 cg0Var, int i) {
            this.a = str;
            this.b = context;
            this.c = cg0Var;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return eg0.c(this.a, this.b, this.c, this.d);
        }
    }

    public class b implements dw {
        public final /* synthetic */ oh a;

        public b(oh ohVar) {
            this.a = ohVar;
        }

        @Override // defpackage.dw
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.a.b(eVar);
        }
    }

    public class c implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ cg0 c;
        public final /* synthetic */ int d;

        public c(String str, Context context, cg0 cg0Var, int i) {
            this.a = str;
            this.b = context;
            this.c = cg0Var;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return eg0.c(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    public class d implements dw {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // defpackage.dw
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (eg0.c) {
                try {
                    e42 e42Var = eg0.d;
                    ArrayList arrayList = (ArrayList) e42Var.get(this.a);
                    if (arrayList == null) {
                        return;
                    }
                    e42Var.remove(this.a);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((dw) arrayList.get(i)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class e {
        public final Typeface a;
        public final int b;

        public e(int i) {
            this.a = null;
            this.b = i;
        }

        public boolean a() {
            return this.b == 0;
        }

        public e(Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }

    public static String a(cg0 cg0Var, int i) {
        return cg0Var.d() + "-" + i;
    }

    public static int b(gg0.a aVar) {
        int i = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        gg0.b[] bVarArrB = aVar.b();
        if (bVarArrB != null && bVarArrB.length != 0) {
            i = 0;
            for (gg0.b bVar : bVarArrB) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i;
    }

    public static e c(String str, Context context, cg0 cg0Var, int i) {
        s61 s61Var = a;
        Typeface typeface = (Typeface) s61Var.c(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            gg0.a aVarE = bg0.e(context, cg0Var, null);
            int iB = b(aVarE);
            if (iB != 0) {
                return new e(iB);
            }
            Typeface typefaceB = dh2.b(context, null, aVarE.b(), i);
            if (typefaceB == null) {
                return new e(-3);
            }
            s61Var.d(str, typefaceB);
            return new e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    public static Typeface d(Context context, cg0 cg0Var, int i, Executor executor, oh ohVar) {
        String strA = a(cg0Var, i);
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            ohVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(ohVar);
        synchronized (c) {
            try {
                e42 e42Var = d;
                ArrayList arrayList = (ArrayList) e42Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                e42Var.put(strA, arrayList2);
                c cVar = new c(strA, context, cg0Var, i);
                if (executor == null) {
                    executor = b;
                }
                yw1.b(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface e(Context context, cg0 cg0Var, oh ohVar, int i, int i2) {
        String strA = a(cg0Var, i);
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            ohVar.b(new e(typeface));
            return typeface;
        }
        if (i2 == -1) {
            e eVarC = c(strA, context, cg0Var, i);
            ohVar.b(eVarC);
            return eVarC.a;
        }
        try {
            e eVar = (e) yw1.c(b, new a(strA, context, cg0Var, i), i2);
            ohVar.b(eVar);
            return eVar.a;
        } catch (InterruptedException unused) {
            ohVar.b(new e(-3));
            return null;
        }
    }
}
