package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.i;
import androidx.camera.core.m;
import androidx.camera.core.q;
import androidx.camera.core.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final class xn implements lk {
    public wm a;
    public final LinkedHashSet b;
    public final nm c;
    public final oj2 d;
    public final b e;
    public pm2 g;
    public final List f = new ArrayList();
    public List i = Collections.emptyList();
    public vl j = zl.a();
    public final Object m = new Object();
    public boolean n = true;
    public ov p = null;
    public List q = new ArrayList();

    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public static final class b {
        public final List a = new ArrayList();

        public b(LinkedHashSet linkedHashSet) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                this.a.add(((wm) it.next()).m().a());
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode() * 53;
        }
    }

    public static class c {
        public nj2 a;
        public nj2 b;

        public c(nj2 nj2Var, nj2 nj2Var2) {
            this.a = nj2Var;
            this.b = nj2Var2;
        }
    }

    public xn(LinkedHashSet linkedHashSet, nm nmVar, oj2 oj2Var) {
        this.a = (wm) linkedHashSet.iterator().next();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(linkedHashSet);
        this.b = linkedHashSet2;
        this.e = new b(linkedHashSet2);
        this.c = nmVar;
        this.d = oj2Var;
    }

    public static /* synthetic */ void F(Surface surface, SurfaceTexture surfaceTexture, q.f fVar) {
        surface.release();
        surfaceTexture.release();
    }

    public static /* synthetic */ void G(q qVar) throws ExecutionException, InterruptedException {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(qVar.l().getWidth(), qVar.l().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        qVar.v(surface, go.a(), new dw() { // from class: wn
            @Override // defpackage.dw
            public final void accept(Object obj) {
                xn.F(surface, surfaceTexture, (q.f) obj);
            }
        });
    }

    public static void L(List list, Collection collection) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            df2.a(it.next());
            throw null;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            r rVar = (r) it2.next();
            if (rVar instanceof m) {
                df2.a(map.get(1));
                ((m) rVar).X(null);
            }
        }
    }

    public static Matrix q(Rect rect, Size size) {
        rn1.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static b w(LinkedHashSet linkedHashSet) {
        return new b(linkedHashSet);
    }

    public final boolean A() {
        boolean z;
        synchronized (this.m) {
            z = true;
            if (this.j.v() != 1) {
                z = false;
            }
        }
        return z;
    }

    public final boolean B(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            r rVar = (r) it.next();
            if (E(rVar)) {
                z = true;
            } else if (D(rVar)) {
                z2 = true;
            }
        }
        return z && !z2;
    }

    public final boolean C(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            r rVar = (r) it.next();
            if (E(rVar)) {
                z2 = true;
            } else if (D(rVar)) {
                z = true;
            }
        }
        return z && !z2;
    }

    public final boolean D(r rVar) {
        return rVar instanceof i;
    }

    public final boolean E(r rVar) {
        return rVar instanceof m;
    }

    public void H(Collection collection) {
        synchronized (this.m) {
            u(new ArrayList(collection));
            if (A()) {
                this.q.removeAll(collection);
                try {
                    f(Collections.emptyList());
                } catch (a unused) {
                    throw new IllegalArgumentException("Failed to add extra fake Preview or ImageCapture use case!");
                }
            }
        }
    }

    public final void I() {
        synchronized (this.m) {
            try {
                if (this.p != null) {
                    this.a.h().d(this.p);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void J(List list) {
        synchronized (this.m) {
            this.i = list;
        }
    }

    public void K(pm2 pm2Var) {
        synchronized (this.m) {
            this.g = pm2Var;
        }
    }

    public final void M(Map map, Collection collection) {
        synchronized (this.m) {
            try {
                if (this.g != null) {
                    Integer numC = this.a.m().c();
                    boolean z = true;
                    if (numC == null) {
                        b41.k("CameraUseCaseAdapter", "The lens facing is null, probably an external.");
                    } else if (numC.intValue() != 0) {
                        z = false;
                    }
                    Map mapA = qm2.a(this.a.h().h(), z, this.g.a(), this.a.m().f(this.g.c()), this.g.d(), this.g.b(), map);
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        r rVar = (r) it.next();
                        rVar.J((Rect) rn1.g((Rect) mapA.get(rVar)));
                        rVar.H(q(this.a.h().h(), (Size) map.get(rVar)));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lk
    public am a() {
        return this.a.h();
    }

    @Override // defpackage.lk
    public um b() {
        return this.a.m();
    }

    public void c(vl vlVar) {
        synchronized (this.m) {
            if (vlVar == null) {
                try {
                    vlVar = zl.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!this.f.isEmpty() && !this.j.D().equals(vlVar.D())) {
                throw new IllegalStateException("Need to unbind all use cases before binding with extension enabled");
            }
            this.j = vlVar;
            this.a.c(vlVar);
        }
    }

    public void f(Collection collection) {
        synchronized (this.m) {
            try {
                ArrayList<r> arrayList = new ArrayList();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    r rVar = (r) it.next();
                    if (this.f.contains(rVar)) {
                        b41.a("CameraUseCaseAdapter", "Attempting to attach already attached UseCase");
                    } else {
                        arrayList.add(rVar);
                    }
                }
                List arrayList2 = new ArrayList(this.f);
                List listEmptyList = Collections.emptyList();
                List listEmptyList2 = Collections.emptyList();
                if (A()) {
                    arrayList2.removeAll(this.q);
                    arrayList2.addAll(arrayList);
                    listEmptyList = p(arrayList2, new ArrayList(this.q));
                    ArrayList arrayList3 = new ArrayList(listEmptyList);
                    arrayList3.removeAll(this.q);
                    arrayList.addAll(arrayList3);
                    listEmptyList2 = new ArrayList(this.q);
                    listEmptyList2.removeAll(listEmptyList);
                }
                Map mapY = y(arrayList, this.j.j(), this.d);
                try {
                    List arrayList4 = new ArrayList(this.f);
                    arrayList4.removeAll(listEmptyList2);
                    Map mapR = r(this.a.m(), arrayList, arrayList4, mapY);
                    M(mapR, collection);
                    L(this.i, collection);
                    this.q = listEmptyList;
                    u(listEmptyList2);
                    for (r rVar2 : arrayList) {
                        c cVar = (c) mapY.get(rVar2);
                        rVar2.x(this.a, cVar.a, cVar.b);
                        rVar2.L((Size) rn1.g((Size) mapR.get(rVar2)));
                    }
                    this.f.addAll(arrayList);
                    if (this.n) {
                        this.a.k(arrayList);
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((r) it2.next()).v();
                    }
                } catch (IllegalArgumentException e) {
                    throw new a(e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(boolean z) {
        this.a.j(z);
    }

    public void n() {
        synchronized (this.m) {
            try {
                if (!this.n) {
                    this.a.k(this.f);
                    I();
                    Iterator it = this.f.iterator();
                    while (it.hasNext()) {
                        ((r) it.next()).v();
                    }
                    this.n = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        synchronized (this.m) {
            bm bmVarH = this.a.h();
            this.p = bmVarH.j();
            bmVarH.l();
        }
    }

    public final List p(List list, List list2) {
        ArrayList arrayList = new ArrayList(list2);
        boolean zC = C(list);
        boolean zB = B(list);
        Iterator it = list2.iterator();
        r rVar = null;
        r rVar2 = null;
        while (it.hasNext()) {
            r rVar3 = (r) it.next();
            if (E(rVar3)) {
                rVar = rVar3;
            } else if (D(rVar3)) {
                rVar2 = rVar3;
            }
        }
        if (zC && rVar == null) {
            arrayList.add(t());
        } else if (!zC && rVar != null) {
            arrayList.remove(rVar);
        }
        if (zB && rVar2 == null) {
            arrayList.add(s());
        } else if (!zB && rVar2 != null) {
            arrayList.remove(rVar2);
        }
        return arrayList;
    }

    public final Map r(vm vmVar, List list, List list2, Map map) {
        ArrayList arrayList = new ArrayList();
        String strA = vmVar.a();
        HashMap map2 = new HashMap();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            arrayList.add(aa.a(this.c.a(strA, rVar.i(), rVar.c()), rVar.i(), rVar.c(), rVar.g().y(null)));
            map2.put(rVar, rVar.c());
        }
        if (!list.isEmpty()) {
            HashMap map3 = new HashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                r rVar2 = (r) it2.next();
                c cVar = (c) map.get(rVar2);
                map3.put(rVar2.r(vmVar, cVar.a, cVar.b), rVar2);
            }
            Map mapB = this.c.b(strA, arrayList, new ArrayList(map3.keySet()));
            for (Map.Entry entry : map3.entrySet()) {
                map2.put((r) entry.getValue(), (Size) mapB.get(entry.getKey()));
            }
        }
        return map2;
    }

    public final i s() {
        return new i.g().l("ImageCapture-Extra").e();
    }

    public final m t() {
        m mVarE = new m.a().k("Preview-Extra").e();
        mVarE.Y(new m.c() { // from class: vn
            @Override // androidx.camera.core.m.c
            public final void a(q qVar) throws ExecutionException, InterruptedException {
                xn.G(qVar);
            }
        });
        return mVarE;
    }

    public final void u(List list) {
        synchronized (this.m) {
            try {
                if (!list.isEmpty()) {
                    this.a.l(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        r rVar = (r) it.next();
                        if (this.f.contains(rVar)) {
                            rVar.A(this.a);
                        } else {
                            b41.c("CameraUseCaseAdapter", "Attempting to detach non-attached UseCase: " + rVar);
                        }
                    }
                    this.f.removeAll(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void v() {
        synchronized (this.m) {
            try {
                if (this.n) {
                    this.a.l(new ArrayList(this.f));
                    o();
                    this.n = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b x() {
        return this.e;
    }

    public final Map y(List list, oj2 oj2Var, oj2 oj2Var2) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            map.put(rVar, new c(rVar.h(false, oj2Var), rVar.h(true, oj2Var2)));
        }
        return map;
    }

    public List z() {
        ArrayList arrayList;
        synchronized (this.m) {
            arrayList = new ArrayList(this.f);
        }
        return arrayList;
    }
}
