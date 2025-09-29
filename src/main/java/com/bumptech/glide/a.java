package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.b;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.c;
import defpackage.ay1;
import defpackage.b90;
import defpackage.ba1;
import defpackage.bx1;
import defpackage.ca1;
import defpackage.ck2;
import defpackage.d60;
import defpackage.df2;
import defpackage.ee;
import defpackage.ej0;
import defpackage.ex1;
import defpackage.f72;
import defpackage.fj0;
import defpackage.fj2;
import defpackage.fr0;
import defpackage.g72;
import defpackage.gj0;
import defpackage.gw1;
import defpackage.gx1;
import defpackage.h60;
import defpackage.h72;
import defpackage.hj0;
import defpackage.hj2;
import defpackage.ij2;
import defpackage.lr1;
import defpackage.mj0;
import defpackage.ml2;
import defpackage.nz;
import defpackage.om0;
import defpackage.p00;
import defpackage.p72;
import defpackage.pd;
import defpackage.q9;
import defpackage.qa0;
import defpackage.qg;
import defpackage.qi2;
import defpackage.qn1;
import defpackage.qx1;
import defpackage.r8;
import defpackage.rb2;
import defpackage.rg;
import defpackage.ri2;
import defpackage.rj1;
import defpackage.si2;
import defpackage.tc0;
import defpackage.td;
import defpackage.tg;
import defpackage.ud;
import defpackage.v91;
import defpackage.vd;
import defpackage.vg;
import defpackage.vs0;
import defpackage.vv;
import defpackage.vx1;
import defpackage.w5;
import defpackage.w91;
import defpackage.wd;
import defpackage.wd0;
import defpackage.wg;
import defpackage.wj0;
import defpackage.xg;
import defpackage.xx1;
import defpackage.y71;
import defpackage.z91;
import defpackage.zg;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class a implements ComponentCallbacks2 {
    public static volatile a p;
    public static volatile boolean q;
    public final b90 a;
    public final ee b;
    public final ba1 c;
    public final c d;
    public final gw1 e;
    public final r8 f;
    public final ex1 g;
    public final vv i;
    public final InterfaceC0041a m;
    public final List j = new ArrayList();
    public ca1 n = ca1.NORMAL;

    /* renamed from: com.bumptech.glide.a$a, reason: collision with other inner class name */
    public interface InterfaceC0041a {
        gx1 build();
    }

    public a(Context context, b90 b90Var, ba1 ba1Var, ee eeVar, r8 r8Var, ex1 ex1Var, vv vvVar, int i, InterfaceC0041a interfaceC0041a, Map map, List list, d dVar) {
        vx1 f72Var;
        vx1 tgVar;
        gw1 gw1Var;
        this.a = b90Var;
        this.b = eeVar;
        this.f = r8Var;
        this.c = ba1Var;
        this.g = ex1Var;
        this.i = vvVar;
        this.m = interfaceC0041a;
        Resources resources = context.getResources();
        gw1 gw1Var2 = new gw1();
        this.e = gw1Var2;
        gw1Var2.o(new p00());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            gw1Var2.o(new qa0());
        }
        List listG = gw1Var2.g();
        xg xgVar = new xg(context, listG, eeVar, r8Var);
        vx1 vx1VarH = ml2.h(eeVar);
        d60 d60Var = new d60(gw1Var2.g(), resources.getDisplayMetrics(), eeVar, r8Var);
        if (i2 < 28 || !dVar.a(b.c.class)) {
            rg rgVar = new rg(d60Var);
            f72Var = new f72(d60Var, r8Var);
            tgVar = rgVar;
        } else {
            f72Var = new vs0();
            tgVar = new tg();
        }
        if (i2 >= 28 && dVar.a(b.C0042b.class)) {
            gw1Var2.e("Animation", InputStream.class, Drawable.class, w5.f(listG, r8Var));
            gw1Var2.e("Animation", ByteBuffer.class, Drawable.class, w5.a(listG, r8Var));
        }
        xx1 xx1Var = new xx1(context);
        ay1.c cVar = new ay1.c(resources);
        ay1.d dVar2 = new ay1.d(resources);
        ay1.b bVar = new ay1.b(resources);
        ay1.a aVar = new ay1.a(resources);
        wd wdVar = new wd(r8Var);
        pd pdVar = new pd();
        gj0 gj0Var = new gj0();
        ContentResolver contentResolver = context.getContentResolver();
        gw1Var2.a(ByteBuffer.class, new vg()).a(InputStream.class, new g72(r8Var)).e("Bitmap", ByteBuffer.class, Bitmap.class, tgVar).e("Bitmap", InputStream.class, Bitmap.class, f72Var);
        if (ParcelFileDescriptorRewinder.c()) {
            gw1Var2.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new rj1(d60Var));
        }
        gw1Var2.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, vx1VarH).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, ml2.c(eeVar)).c(Bitmap.class, Bitmap.class, si2.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new qi2()).b(Bitmap.class, wdVar).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new td(resources, tgVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new td(resources, f72Var)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new td(resources, vx1VarH)).b(BitmapDrawable.class, new ud(eeVar, wdVar)).e("Animation", InputStream.class, fj0.class, new h72(listG, xgVar, r8Var)).e("Animation", ByteBuffer.class, fj0.class, xgVar).b(fj0.class, new hj0()).c(ej0.class, ej0.class, si2.a.a()).e("Bitmap", ej0.class, Bitmap.class, new mj0(eeVar)).d(Uri.class, Drawable.class, xx1Var).d(Uri.class, Bitmap.class, new qx1(xx1Var, eeVar)).p(new zg.a()).c(File.class, ByteBuffer.class, new wg.b()).c(File.class, InputStream.class, new wd0.e()).d(File.class, File.class, new tc0()).c(File.class, ParcelFileDescriptor.class, new wd0.b()).c(File.class, File.class, si2.a.a()).p(new c.a(r8Var));
        if (ParcelFileDescriptorRewinder.c()) {
            gw1Var = gw1Var2;
            gw1Var.p(new ParcelFileDescriptorRewinder.a());
        } else {
            gw1Var = gw1Var2;
        }
        Class cls = Integer.TYPE;
        gw1Var.c(cls, InputStream.class, cVar).c(cls, ParcelFileDescriptor.class, bVar).c(Integer.class, InputStream.class, cVar).c(Integer.class, ParcelFileDescriptor.class, bVar).c(Integer.class, Uri.class, dVar2).c(cls, AssetFileDescriptor.class, aVar).c(Integer.class, AssetFileDescriptor.class, aVar).c(cls, Uri.class, dVar2).c(String.class, InputStream.class, new nz.c()).c(Uri.class, InputStream.class, new nz.c()).c(String.class, InputStream.class, new p72.c()).c(String.class, ParcelFileDescriptor.class, new p72.b()).c(String.class, AssetFileDescriptor.class, new p72.a()).c(Uri.class, InputStream.class, new q9.c(context.getAssets())).c(Uri.class, AssetFileDescriptor.class, new q9.b(context.getAssets())).c(Uri.class, InputStream.class, new w91.a(context)).c(Uri.class, InputStream.class, new z91.a(context));
        if (i2 >= 29) {
            gw1Var.c(Uri.class, InputStream.class, new lr1.c(context));
            gw1Var.c(Uri.class, ParcelFileDescriptor.class, new lr1.b(context));
        }
        gw1Var.c(Uri.class, InputStream.class, new fj2.d(contentResolver)).c(Uri.class, ParcelFileDescriptor.class, new fj2.b(contentResolver)).c(Uri.class, AssetFileDescriptor.class, new fj2.a(contentResolver)).c(Uri.class, InputStream.class, new ij2.a()).c(URL.class, InputStream.class, new hj2.a()).c(Uri.class, File.class, new v91.a(context)).c(wj0.class, InputStream.class, new om0.a()).c(byte[].class, ByteBuffer.class, new qg.a()).c(byte[].class, InputStream.class, new qg.d()).c(Uri.class, Uri.class, si2.a.a()).c(Drawable.class, Drawable.class, si2.a.a()).d(Drawable.class, Drawable.class, new ri2()).q(Bitmap.class, BitmapDrawable.class, new vd(resources)).q(Bitmap.class, byte[].class, pdVar).q(Drawable.class, byte[].class, new h60(eeVar, pdVar, gj0Var)).q(fj0.class, byte[].class, gj0Var);
        vx1 vx1VarD = ml2.d(eeVar);
        gw1Var.d(ByteBuffer.class, Bitmap.class, vx1VarD);
        gw1Var.d(ByteBuffer.class, BitmapDrawable.class, new td(resources, vx1VarD));
        this.d = new c(context, r8Var, gw1Var, new fr0(), interfaceC0041a, map, list, b90Var, dVar, i);
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) throws IllegalAccessException, PackageManager.NameNotFoundException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (q) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        q = true;
        m(context, generatedAppGlideModule);
        q = false;
    }

    public static a c(Context context) {
        if (p == null) {
            GeneratedAppGlideModule generatedAppGlideModuleD = d(context.getApplicationContext());
            synchronized (a.class) {
                try {
                    if (p == null) {
                        a(context, generatedAppGlideModuleD);
                    }
                } finally {
                }
            }
        }
        return p;
    }

    public static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e) {
            q(e);
            return null;
        } catch (InstantiationException e2) {
            q(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            q(e3);
            return null;
        } catch (InvocationTargetException e4) {
            q(e4);
            return null;
        }
    }

    public static ex1 l(Context context) {
        qn1.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    public static void m(Context context, GeneratedAppGlideModule generatedAppGlideModule) throws IllegalAccessException, PackageManager.NameNotFoundException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        n(context, new b(), generatedAppGlideModule);
    }

    public static void n(Context context, b bVar, GeneratedAppGlideModule generatedAppGlideModule) throws IllegalAccessException, PackageManager.NameNotFoundException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Context applicationContext = context.getApplicationContext();
        List listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listEmptyList = new y71(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            generatedAppGlideModule.d();
            Iterator it = listEmptyList.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listEmptyList.iterator();
            if (it2.hasNext()) {
                df2.a(it2.next());
                new StringBuilder().append("Discovered GlideModule from manifest: ");
                throw null;
            }
        }
        bVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator it3 = listEmptyList.iterator();
        if (it3.hasNext()) {
            df2.a(it3.next());
            throw null;
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, bVar);
        }
        a aVarA = bVar.a(applicationContext);
        Iterator it4 = listEmptyList.iterator();
        if (it4.hasNext()) {
            df2.a(it4.next());
            try {
                gw1 gw1Var = aVarA.e;
                throw null;
            } catch (AbstractMethodError unused) {
                new StringBuilder().append("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ");
                throw null;
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.a(applicationContext, aVarA, aVarA.e);
        }
        applicationContext.registerComponentCallbacks(aVarA);
        p = aVarA;
    }

    public static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static bx1 t(Context context) {
        return l(context).l(context);
    }

    public static bx1 u(View view) {
        return l(view.getContext()).m(view);
    }

    public static bx1 v(Fragment fragment) {
        return l(fragment.getContext()).n(fragment);
    }

    public static bx1 w(FragmentActivity fragmentActivity) {
        return l(fragmentActivity).o(fragmentActivity);
    }

    public void b() {
        ck2.b();
        this.c.b();
        this.b.b();
        this.f.b();
    }

    public r8 e() {
        return this.f;
    }

    public ee f() {
        return this.b;
    }

    public vv g() {
        return this.i;
    }

    public Context h() {
        return this.d.getBaseContext();
    }

    public c i() {
        return this.d;
    }

    public gw1 j() {
        return this.e;
    }

    public ex1 k() {
        return this.g;
    }

    public void o(bx1 bx1Var) {
        synchronized (this.j) {
            try {
                if (this.j.contains(bx1Var)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.j.add(bx1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        r(i);
    }

    public boolean p(rb2 rb2Var) {
        synchronized (this.j) {
            try {
                Iterator it = this.j.iterator();
                while (it.hasNext()) {
                    if (((bx1) it.next()).A(rb2Var)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i) {
        ck2.b();
        synchronized (this.j) {
            try {
                Iterator it = this.j.iterator();
                while (it.hasNext()) {
                    ((bx1) it.next()).onTrimMemory(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.a(i);
        this.b.a(i);
        this.f.a(i);
    }

    public void s(bx1 bx1Var) {
        synchronized (this.j) {
            try {
                if (!this.j.contains(bx1Var)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.j.remove(bx1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
