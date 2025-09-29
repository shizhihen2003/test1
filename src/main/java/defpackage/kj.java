package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import defpackage.mn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class kj implements vm {
    public final String a;
    public final sl b;
    public final ij c;
    public ti e;
    public final a h;
    public final rr1 j;
    public final th k;
    public final bn l;
    public final Object d = new Object();
    public a f = null;
    public a g = null;
    public List i = null;

    public static class a extends MediatorLiveData {
        public LiveData a;
        public final Object b;

        public a(Object obj) {
            this.b = obj;
        }

        public void a(LiveData liveData) {
            LiveData liveData2 = this.a;
            if (liveData2 != null) {
                super.removeSource(liveData2);
            }
            this.a = liveData;
            super.addSource(liveData, new Observer() { // from class: jj
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.a.setValue(obj);
                }
            });
        }

        @Override // androidx.lifecycle.MediatorLiveData
        public void addSource(LiveData liveData, Observer observer) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.lifecycle.LiveData
        public Object getValue() {
            LiveData liveData = this.a;
            return liveData == null ? this.b : liveData.getValue();
        }
    }

    public kj(String str, bn bnVar) {
        String str2 = (String) rn1.g(str);
        this.a = str2;
        this.l = bnVar;
        sl slVarC = bnVar.c(str2);
        this.b = slVarC;
        this.c = new ij(this);
        this.j = hn.a(str, slVarC);
        this.k = new wh(str, slVarC);
        this.h = new a(mn.a(mn.b.CLOSED));
    }

    @Override // defpackage.vm
    public String a() {
        return this.a;
    }

    @Override // defpackage.um
    public LiveData b() {
        synchronized (this.d) {
            try {
                ti tiVar = this.e;
                if (tiVar == null) {
                    if (this.f == null) {
                        this.f = new a(0);
                    }
                    return this.f;
                }
                a aVar = this.f;
                if (aVar != null) {
                    return aVar;
                }
                return tiVar.L().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vm
    public Integer c() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        rn1.g(num);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            return iIntValue != 1 ? null : 1;
        }
        return 0;
    }

    @Override // defpackage.vm
    public void d(Executor executor, ok okVar) {
        synchronized (this.d) {
            try {
                ti tiVar = this.e;
                if (tiVar != null) {
                    tiVar.x(executor, okVar);
                    return;
                }
                if (this.i == null) {
                    this.i = new ArrayList();
                }
                this.i.add(new Pair(okVar, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.um
    public String e() {
        return o() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // defpackage.um
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int f(int r4) {
        /*
            r3 = this;
            int r0 = r3.n()
            int r4 = defpackage.gn.b(r4)
            java.lang.Integer r1 = r3.c()
            if (r1 == 0) goto L16
            int r1 = r1.intValue()
            r2 = 1
            if (r2 != r1) goto L16
            goto L17
        L16:
            r2 = 0
        L17:
            int r4 = defpackage.gn.a(r4, r0, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj.f(int):int");
    }

    @Override // defpackage.um
    public boolean g() {
        return re0.c(this.b);
    }

    @Override // defpackage.vm
    public rr1 h() {
        return this.j;
    }

    @Override // defpackage.um
    public LiveData i() {
        synchronized (this.d) {
            try {
                ti tiVar = this.e;
                if (tiVar == null) {
                    if (this.g == null) {
                        this.g = new a(dr2.h(this.b));
                    }
                    return this.g;
                }
                a aVar = this.g;
                if (aVar != null) {
                    return aVar;
                }
                return tiVar.N().j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.um
    public boolean j(gf0 gf0Var) {
        synchronized (this.d) {
            try {
                ti tiVar = this.e;
                if (tiVar == null) {
                    return false;
                }
                return tiVar.C().C(gf0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vm
    public void k(ok okVar) {
        synchronized (this.d) {
            try {
                ti tiVar = this.e;
                if (tiVar != null) {
                    tiVar.f0(okVar);
                    return;
                }
                List list = this.i;
                if (list == null) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == okVar) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ij l() {
        return this.c;
    }

    public sl m() {
        return this.b;
    }

    public int n() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        rn1.g(num);
        return num.intValue();
    }

    public int o() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        rn1.g(num);
        return num.intValue();
    }

    public void p(ti tiVar) {
        synchronized (this.d) {
            try {
                this.e = tiVar;
                a aVar = this.g;
                if (aVar != null) {
                    aVar.a(tiVar.N().j());
                }
                a aVar2 = this.f;
                if (aVar2 != null) {
                    aVar2.a(this.e.L().f());
                }
                List<Pair> list = this.i;
                if (list != null) {
                    for (Pair pair : list) {
                        this.e.x((Executor) pair.second, (ok) pair.first);
                    }
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        q();
    }

    public final void q() {
        r();
    }

    public final void r() {
        String str;
        int iO = o();
        if (iO == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iO == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iO == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iO == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iO != 4) {
            str = "Unknown value: " + iO;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        b41.e("Camera2CameraInfo", "Device Level: " + str);
    }

    public void s(LiveData liveData) {
        this.h.a(liveData);
    }
}
