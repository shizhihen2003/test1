package defpackage;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import com.google.common.util.concurrent.ListenableFuture;
import com.hyphenate.util.ImageUtils;
import defpackage.fo;
import defpackage.nh;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class eo {
    public static final Object o = new Object();
    public static final SparseArray p = new SparseArray();
    public final fo c;
    public final Executor d;
    public final Handler e;
    public final HandlerThread f;
    public sm g;
    public nm h;
    public oj2 i;
    public Context j;
    public final ListenableFuture k;
    public final Integer n;
    public final in a = new in();
    public final Object b = new Object();
    public a l = a.UNINITIALIZED;
    public ListenableFuture m = ri0.h(null);

    public enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public eo(Context context, fo.b bVar) {
        if (bVar != null) {
            this.c = bVar.getCameraXConfig();
        } else {
            fo.b bVarF = f(context);
            if (bVarF == null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            this.c = bVarF.getCameraXConfig();
        }
        Executor executorM = this.c.M(null);
        Handler handlerP = this.c.P(null);
        this.d = executorM == null ? new rm() : executorM;
        if (handlerP == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f = handlerThread;
            handlerThread.start();
            this.e = wk0.a(handlerThread.getLooper());
        } else {
            this.f = null;
            this.e = handlerP;
        }
        Integer num = (Integer) this.c.c(fo.G, null);
        this.n = num;
        i(num);
        this.k = k(context);
    }

    public static fo.b f(Context context) {
        ComponentCallbacks2 componentCallbacks2B = dx.b(context);
        if (componentCallbacks2B instanceof fo.b) {
            return (fo.b) componentCallbacks2B;
        }
        try {
            Context contextA = dx.a(context);
            Bundle bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) MetadataHolderService.class), ImageUtils.SCALE_IMAGE_WIDTH).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (fo.b) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
            b41.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            b41.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (ClassNotFoundException e2) {
            e = e2;
            b41.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (IllegalAccessException e3) {
            e = e3;
            b41.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InstantiationException e4) {
            e = e4;
            b41.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NoSuchMethodException e5) {
            e = e5;
            b41.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NullPointerException e6) {
            e = e6;
            b41.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InvocationTargetException e7) {
            e = e7;
            b41.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    public static void i(Integer num) {
        synchronized (o) {
            try {
                if (num == null) {
                    return;
                }
                rn1.c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray sparseArray = p;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + ((Integer) sparseArray.get(num.intValue())).intValue() : 1));
                p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void p() {
        SparseArray sparseArray = p;
        if (sparseArray.size() == 0) {
            b41.h();
            return;
        }
        if (sparseArray.get(3) != null) {
            b41.i(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            b41.i(4);
        } else if (sparseArray.get(5) != null) {
            b41.i(5);
        } else if (sparseArray.get(6) != null) {
            b41.i(6);
        }
    }

    public nm d() {
        nm nmVar = this.h;
        if (nmVar != null) {
            return nmVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public in e() {
        return this.a;
    }

    public oj2 g() {
        oj2 oj2Var = this.i;
        if (oj2Var != null) {
            return oj2Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public ListenableFuture h() {
        return this.k;
    }

    public final void j(final Executor executor, final long j, final Context context, final nh.a aVar) {
        executor.execute(new Runnable() { // from class: co
            @Override // java.lang.Runnable
            public final void run() throws bs0 {
                this.a.m(context, executor, aVar, j);
            }
        });
    }

    public final ListenableFuture k(final Context context) {
        ListenableFuture listenableFutureA;
        synchronized (this.b) {
            rn1.j(this.l == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.l = a.INITIALIZING;
            listenableFutureA = nh.a(new nh.c() { // from class: bo
                @Override // nh.c
                public final Object a(nh.a aVar) {
                    return this.a.n(context, aVar);
                }
            });
        }
        return listenableFutureA;
    }

    public final /* synthetic */ void l(Executor executor, long j, nh.a aVar) {
        j(executor, j, this.j, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void m(android.content.Context r8, final java.util.concurrent.Executor r9, final nh.a r10, final long r11) throws defpackage.bs0 {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo.m(android.content.Context, java.util.concurrent.Executor, nh$a, long):void");
    }

    public final /* synthetic */ Object n(Context context, nh.a aVar) {
        j(this.d, SystemClock.elapsedRealtime(), context, aVar);
        return "CameraX initInternal";
    }

    public final void o() {
        synchronized (this.b) {
            this.l = a.INITIALIZED;
        }
    }
}
