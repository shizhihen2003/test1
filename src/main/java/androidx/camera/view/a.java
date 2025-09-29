package androidx.camera.view;

import androidx.arch.core.util.Function;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.MutableLiveData;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.b41;
import defpackage.cg1;
import defpackage.go;
import defpackage.nh;
import defpackage.ni0;
import defpackage.oi0;
import defpackage.ok;
import defpackage.ri0;
import defpackage.u9;
import defpackage.um;
import defpackage.vk;
import defpackage.vm;
import defpackage.wm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class a implements cg1.a {
    public final vm a;
    public final MutableLiveData b;
    public PreviewView.g c;
    public final c d;
    public ListenableFuture e;
    public boolean f = false;

    /* renamed from: androidx.camera.view.a$a, reason: collision with other inner class name */
    public class C0012a implements ni0 {
        public final /* synthetic */ List a;
        public final /* synthetic */ um b;

        public C0012a(List list, um umVar) {
            this.a = list;
            this.b = umVar;
        }

        @Override // defpackage.ni0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r2) {
            a.this.e = null;
        }

        @Override // defpackage.ni0
        public void onFailure(Throwable th) {
            a.this.e = null;
            if (this.a.isEmpty()) {
                return;
            }
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((vm) this.b).k((ok) it.next());
            }
            this.a.clear();
        }
    }

    public class b extends ok {
        public final /* synthetic */ nh.a a;
        public final /* synthetic */ um b;

        public b(nh.a aVar, um umVar) {
            this.a = aVar;
            this.b = umVar;
        }

        @Override // defpackage.ok
        public void b(vk vkVar) {
            this.a.c(null);
            ((vm) this.b).k(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(vm vmVar, MutableLiveData mutableLiveData, c cVar) {
        this.a = vmVar;
        this.b = mutableLiveData;
        this.d = cVar;
        synchronized (this) {
            this.c = (PreviewView.g) mutableLiveData.getValue();
        }
    }

    public final void e() {
        ListenableFuture listenableFuture = this.e;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
            this.e = null;
        }
    }

    public void f() {
        e();
    }

    public final /* synthetic */ ListenableFuture g(Void r1) {
        return this.d.i();
    }

    public final /* synthetic */ Void h(Void r1) {
        l(PreviewView.g.STREAMING);
        return null;
    }

    public final /* synthetic */ Object i(um umVar, List list, nh.a aVar) {
        b bVar = new b(aVar, umVar);
        list.add(bVar);
        ((vm) umVar).d(go.a(), bVar);
        return "waitForCaptureResult";
    }

    @Override // cg1.a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void a(wm.a aVar) {
        if (aVar == wm.a.CLOSING || aVar == wm.a.CLOSED || aVar == wm.a.RELEASING || aVar == wm.a.RELEASED) {
            l(PreviewView.g.IDLE);
            if (this.f) {
                this.f = false;
                e();
                return;
            }
            return;
        }
        if ((aVar == wm.a.OPENING || aVar == wm.a.OPEN || aVar == wm.a.PENDING_OPEN) && !this.f) {
            k(this.a);
            this.f = true;
        }
    }

    public final void k(um umVar) {
        l(PreviewView.g.IDLE);
        ArrayList arrayList = new ArrayList();
        oi0 oi0VarD = oi0.a(m(umVar, arrayList)).e(new u9() { // from class: eo1
            @Override // defpackage.u9
            public final ListenableFuture apply(Object obj) {
                return this.a.g((Void) obj);
            }
        }, go.a()).d(new Function() { // from class: fo1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.a.h((Void) obj);
            }
        }, go.a());
        this.e = oi0VarD;
        ri0.b(oi0VarD, new C0012a(arrayList, umVar), go.a());
    }

    public void l(PreviewView.g gVar) {
        synchronized (this) {
            try {
                if (this.c.equals(gVar)) {
                    return;
                }
                this.c = gVar;
                b41.a("StreamStateObserver", "Update Preview stream state to " + gVar);
                this.b.postValue(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ListenableFuture m(final um umVar, final List list) {
        return nh.a(new nh.c() { // from class: go1
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.i(umVar, list, aVar);
            }
        });
    }

    @Override // cg1.a
    public void onError(Throwable th) {
        f();
        l(PreviewView.g.IDLE);
    }
}
