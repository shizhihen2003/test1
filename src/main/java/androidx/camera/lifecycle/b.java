package androidx.camera.lifecycle;

import android.content.Context;
import androidx.arch.core.util.Function;
import androidx.camera.core.r;
import androidx.camera.lifecycle.b;
import androidx.lifecycle.LifecycleOwner;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.db0;
import defpackage.dx;
import defpackage.eo;
import defpackage.fo;
import defpackage.go;
import defpackage.lk;
import defpackage.ln;
import defpackage.nh;
import defpackage.ni0;
import defpackage.oi0;
import defpackage.pm2;
import defpackage.ri0;
import defpackage.rj2;
import defpackage.rn1;
import defpackage.tm;
import defpackage.u9;
import defpackage.vl;
import defpackage.wm;
import defpackage.xn;
import defpackage.zd2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class b {
    public static final b h = new b();
    public ListenableFuture c;
    public eo f;
    public Context g;
    public final Object a = new Object();
    public fo.b b = null;
    public ListenableFuture d = ri0.h(null);
    public final LifecycleCameraRepository e = new LifecycleCameraRepository();

    public class a implements ni0 {
        public final /* synthetic */ nh.a a;
        public final /* synthetic */ eo b;

        public a(nh.a aVar, eo eoVar) {
            this.a = aVar;
            this.b = eoVar;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r2) {
            this.a.c(this.b);
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            this.a.f(th);
        }
    }

    public static ListenableFuture h(final Context context) {
        rn1.g(context);
        return ri0.o(h.i(context), new Function() { // from class: to1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return b.k(context, (eo) obj);
            }
        }, go.a());
    }

    public static /* synthetic */ b k(Context context, eo eoVar) {
        b bVar = h;
        bVar.n(eoVar);
        bVar.o(dx.a(context));
        return bVar;
    }

    public static /* synthetic */ ListenableFuture l(eo eoVar, Void r1) {
        return eoVar.h();
    }

    public lk d(LifecycleOwner lifecycleOwner, ln lnVar, rj2 rj2Var) {
        return e(lifecycleOwner, lnVar, rj2Var.c(), rj2Var.a(), (r[]) rj2Var.b().toArray(new r[0]));
    }

    public lk e(LifecycleOwner lifecycleOwner, ln lnVar, pm2 pm2Var, List list, r... rVarArr) {
        vl vlVar;
        vl vlVarA;
        zd2.a();
        ln.a aVarC = ln.a.c(lnVar);
        int length = rVarArr.length;
        int i = 0;
        while (true) {
            vlVar = null;
            if (i >= length) {
                break;
            }
            ln lnVarE = rVarArr[i].g().E(null);
            if (lnVarE != null) {
                Iterator it = lnVarE.c().iterator();
                while (it.hasNext()) {
                    aVarC.a((tm) it.next());
                }
            }
            i++;
        }
        LinkedHashSet linkedHashSetA = aVarC.b().a(this.f.e().a());
        if (linkedHashSetA.isEmpty()) {
            throw new IllegalArgumentException("Provided camera selector unable to resolve a camera for the given use case");
        }
        LifecycleCamera lifecycleCameraC = this.e.c(lifecycleOwner, xn.w(linkedHashSetA));
        Collection<LifecycleCamera> collectionE = this.e.e();
        for (r rVar : rVarArr) {
            for (LifecycleCamera lifecycleCamera : collectionE) {
                if (lifecycleCamera.o(rVar) && lifecycleCamera != lifecycleCameraC) {
                    throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", rVar));
                }
            }
        }
        if (lifecycleCameraC == null) {
            lifecycleCameraC = this.e.b(lifecycleOwner, new xn(linkedHashSetA, this.f.d(), this.f.g()));
        }
        Iterator it2 = lnVar.c().iterator();
        while (it2.hasNext()) {
            tm tmVar = (tm) it2.next();
            if (tmVar.getIdentifier() != tm.a && (vlVarA = db0.a(tmVar.getIdentifier()).a(lifecycleCameraC.b(), this.g)) != null) {
                if (vlVar != null) {
                    throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                }
                vlVar = vlVarA;
            }
        }
        lifecycleCameraC.c(vlVar);
        if (rVarArr.length == 0) {
            return lifecycleCameraC;
        }
        this.e.a(lifecycleCameraC, pm2Var, list, Arrays.asList(rVarArr));
        return lifecycleCameraC;
    }

    public lk f(LifecycleOwner lifecycleOwner, ln lnVar, r... rVarArr) {
        return e(lifecycleOwner, lnVar, null, Collections.emptyList(), rVarArr);
    }

    public List g() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f.e().a().iterator();
        while (it.hasNext()) {
            arrayList.add(((wm) it.next()).b());
        }
        return arrayList;
    }

    public final ListenableFuture i(Context context) {
        synchronized (this.a) {
            try {
                ListenableFuture listenableFuture = this.c;
                if (listenableFuture != null) {
                    return listenableFuture;
                }
                final eo eoVar = new eo(context, this.b);
                ListenableFuture listenableFutureA = nh.a(new nh.c() { // from class: uo1
                    @Override // nh.c
                    public final Object a(nh.a aVar) {
                        return this.a.m(eoVar, aVar);
                    }
                });
                this.c = listenableFutureA;
                return listenableFutureA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean j(r rVar) {
        Iterator it = this.e.e().iterator();
        while (it.hasNext()) {
            if (((LifecycleCamera) it.next()).o(rVar)) {
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ Object m(final eo eoVar, nh.a aVar) {
        synchronized (this.a) {
            ri0.b(oi0.a(this.d).e(new u9() { // from class: vo1
                @Override // defpackage.u9
                public final ListenableFuture apply(Object obj) {
                    return b.l(eoVar, (Void) obj);
                }
            }, go.a()), new a(aVar, eoVar), go.a());
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    public final void n(eo eoVar) {
        this.f = eoVar;
    }

    public final void o(Context context) {
        this.g = context;
    }

    public void p() {
        zd2.a();
        this.e.k();
    }
}
