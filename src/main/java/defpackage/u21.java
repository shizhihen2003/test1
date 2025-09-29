package defpackage;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import defpackage.cg1;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class u21 implements cg1 {
    public final MutableLiveData a = new MutableLiveData();
    public final Map b = new HashMap();

    public static final class a implements Observer {
        public final AtomicBoolean a = new AtomicBoolean(true);
        public final cg1.a b;
        public final Executor c;

        public a(Executor executor, cg1.a aVar) {
            this.c = executor;
            this.b = aVar;
        }

        public void b() {
            this.a.set(false);
        }

        public final /* synthetic */ void c(b bVar) {
            if (this.a.get()) {
                if (bVar.a()) {
                    this.b.a(bVar.d());
                } else {
                    rn1.g(bVar.c());
                    this.b.onError(bVar.c());
                }
            }
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onChanged(final b bVar) {
            this.c.execute(new Runnable() { // from class: t21
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(bVar);
                }
            });
        }
    }

    public static final class b {
        public final Object a;
        public final Throwable b;

        public b(Object obj, Throwable th) {
            this.a = obj;
            this.b = th;
        }

        public static b b(Object obj) {
            return new b(obj, null);
        }

        public boolean a() {
            return this.b == null;
        }

        public Throwable c() {
            return this.b;
        }

        public Object d() {
            if (a()) {
                return this.a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[Result: <");
            if (a()) {
                str = "Value: " + this.a;
            } else {
                str = "Error: " + this.b;
            }
            sb.append(str);
            sb.append(">]");
            return sb.toString();
        }
    }

    @Override // defpackage.cg1
    public void a(Executor executor, cg1.a aVar) {
        synchronized (this.b) {
            try {
                final a aVar2 = (a) this.b.get(aVar);
                if (aVar2 != null) {
                    aVar2.b();
                }
                final a aVar3 = new a(executor, aVar);
                this.b.put(aVar, aVar3);
                go.d().execute(new Runnable() { // from class: s21
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.e(aVar2, aVar3);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.cg1
    public void b(cg1.a aVar) {
        synchronized (this.b) {
            try {
                final a aVar2 = (a) this.b.remove(aVar);
                if (aVar2 != null) {
                    aVar2.b();
                    go.d().execute(new Runnable() { // from class: r21
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.f(aVar2);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void e(a aVar, a aVar2) {
        if (aVar != null) {
            this.a.removeObserver(aVar);
        }
        this.a.observeForever(aVar2);
    }

    public final /* synthetic */ void f(a aVar) {
        this.a.removeObserver(aVar);
    }

    public void g(Object obj) {
        this.a.postValue(b.b(obj));
    }
}
