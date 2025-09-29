package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import defpackage.uj0;
import defpackage.uv;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class t42 {
    public static volatile t42 d;
    public final c a;
    public final Set b = new HashSet();
    public boolean c;

    public class a implements uj0.b {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // uj0.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.a.getSystemService("connectivity");
        }
    }

    public class b implements uv.a {
        public b() {
        }

        @Override // uv.a
        public void a(boolean z) {
            ArrayList arrayList;
            synchronized (t42.this) {
                arrayList = new ArrayList(t42.this.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((uv.a) it.next()).a(z);
            }
        }
    }

    public interface c {
        boolean a();

        void unregister();
    }

    public static final class d implements c {
        public boolean a;
        public final uv.a b;
        public final uj0.b c;
        public final ConnectivityManager.NetworkCallback d = new a();

        public class a extends ConnectivityManager.NetworkCallback {

            /* renamed from: t42$d$a$a, reason: collision with other inner class name */
            public class RunnableC0109a implements Runnable {
                public final /* synthetic */ boolean a;

                public RunnableC0109a(boolean z) {
                    this.a = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.a);
                }
            }

            public a() {
            }

            public void a(boolean z) {
                ck2.b();
                d dVar = d.this;
                boolean z2 = dVar.a;
                dVar.a = z;
                if (z2 != z) {
                    dVar.b.a(z);
                }
            }

            public final void b(boolean z) {
                ck2.v(new RunnableC0109a(z));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                b(false);
            }
        }

        public d(uj0.b bVar, uv.a aVar) {
            this.c = bVar;
            this.b = aVar;
        }

        @Override // t42.c
        public boolean a() {
            this.a = ((ConnectivityManager) this.c.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.c.get()).registerDefaultNetworkCallback(this.d);
                return true;
            } catch (RuntimeException unused) {
                return false;
            }
        }

        @Override // t42.c
        public void unregister() {
            ((ConnectivityManager) this.c.get()).unregisterNetworkCallback(this.d);
        }
    }

    public t42(Context context) {
        this.a = new d(uj0.a(new a(context)), new b());
    }

    public static t42 a(Context context) {
        if (d == null) {
            synchronized (t42.class) {
                try {
                    if (d == null) {
                        d = new t42(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public final void b() {
        if (this.c || this.b.isEmpty()) {
            return;
        }
        this.c = this.a.a();
    }

    public final void c() {
        if (this.c && this.b.isEmpty()) {
            this.a.unregister();
            this.c = false;
        }
    }

    public synchronized void d(uv.a aVar) {
        this.b.add(aVar);
        b();
    }

    public synchronized void e(uv.a aVar) {
        this.b.remove(aVar);
        c();
    }
}
