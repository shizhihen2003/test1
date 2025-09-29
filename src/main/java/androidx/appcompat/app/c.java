package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.c;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import com.facebook.hermes.intl.Constants;
import defpackage.ag;
import defpackage.c2;
import defpackage.f2;
import defpackage.i31;
import defpackage.pk2;
import defpackage.s6;
import defpackage.x8;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class c {
    public static d.a a = new d.a(new d.b());
    public static int b = -100;
    public static i31 c = null;
    public static i31 d = null;
    public static Boolean e = null;
    public static boolean f = false;
    public static final x8 g = new x8();
    public static final Object i = new Object();
    public static final Object j = new Object();

    public static class a {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    public static class b {
        public static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    public static void F(c cVar) {
        synchronized (i) {
            G(cVar);
        }
    }

    public static void G(c cVar) {
        synchronized (i) {
            try {
                Iterator it = g.iterator();
                while (it.hasNext()) {
                    c cVar2 = (c) ((WeakReference) it.next()).get();
                    if (cVar2 == cVar || cVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void I(boolean z) {
        pk2.c(z);
    }

    public static void M(int i2) {
        if ((i2 == -1 || i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) && b != i2) {
            b = i2;
            e();
        }
    }

    public static void S(final Context context) {
        if (v(context)) {
            if (ag.c()) {
                if (f) {
                    return;
                }
                a.execute(new Runnable() { // from class: v6
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.w(context);
                    }
                });
                return;
            }
            synchronized (j) {
                try {
                    i31 i31Var = c;
                    if (i31Var == null) {
                        if (d == null) {
                            d = i31.b(d.b(context));
                        }
                        if (d.e()) {
                        } else {
                            c = d;
                        }
                    } else if (!i31Var.equals(d)) {
                        i31 i31Var2 = c;
                        d = i31Var2;
                        d.a(context, i31Var2.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void b(c cVar) {
        synchronized (i) {
            G(cVar);
            g.add(new WeakReference(cVar));
        }
    }

    public static void e() {
        synchronized (i) {
            try {
                Iterator it = g.iterator();
                while (it.hasNext()) {
                    c cVar = (c) ((WeakReference) it.next()).get();
                    if (cVar != null) {
                        cVar.d();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static c h(Activity activity, s6 s6Var) {
        return new AppCompatDelegateImpl(activity, s6Var);
    }

    public static c i(Dialog dialog, s6 s6Var) {
        return new AppCompatDelegateImpl(dialog, s6Var);
    }

    public static i31 k() {
        if (ag.c()) {
            Object objP = p();
            if (objP != null) {
                return i31.h(b.a(objP));
            }
        } else {
            i31 i31Var = c;
            if (i31Var != null) {
                return i31Var;
            }
        }
        return i31.d();
    }

    public static int m() {
        return b;
    }

    public static Object p() {
        Context contextL;
        Iterator it = g.iterator();
        while (it.hasNext()) {
            c cVar = (c) ((WeakReference) it.next()).get();
            if (cVar != null && (contextL = cVar.l()) != null) {
                return contextL.getSystemService(Constants.LOCALE);
            }
        }
        return null;
    }

    public static i31 r() {
        return c;
    }

    public static boolean v(Context context) {
        if (e == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.a(context).metaData;
                if (bundle != null) {
                    e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                e = Boolean.FALSE;
            }
        }
        return e.booleanValue();
    }

    public static /* synthetic */ void w(Context context) {
        d.c(context);
        f = true;
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C(Bundle bundle);

    public abstract void D();

    public abstract void E();

    public abstract boolean H(int i2);

    public abstract void J(int i2);

    public abstract void K(View view);

    public abstract void L(View view, ViewGroup.LayoutParams layoutParams);

    public void N(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void O(Toolbar toolbar);

    public abstract void P(int i2);

    public abstract void Q(CharSequence charSequence);

    public abstract f2 R(f2.a aVar);

    public abstract void c(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean d();

    public void f(Context context) {
    }

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract View j(int i2);

    public abstract Context l();

    public abstract c2 n();

    public abstract int o();

    public abstract MenuInflater q();

    public abstract androidx.appcompat.app.a s();

    public abstract void t();

    public abstract void u();

    public abstract void x(Configuration configuration);

    public abstract void y(Bundle bundle);

    public abstract void z();
}
