package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import defpackage.eg0;
import defpackage.gg0;

/* loaded from: classes.dex */
public class oh {
    public final gg0.c a;
    public final Handler b;

    public class a implements Runnable {
        public final /* synthetic */ gg0.c a;
        public final /* synthetic */ Typeface b;

        public a(gg0.c cVar, Typeface typeface) {
            this.a = cVar;
            this.b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ gg0.c a;
        public final /* synthetic */ int b;

        public b(gg0.c cVar, int i) {
            this.a = cVar;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
        }
    }

    public oh(gg0.c cVar, Handler handler) {
        this.a = cVar;
        this.b = handler;
    }

    public final void a(int i) {
        this.b.post(new b(this.a, i));
    }

    public void b(eg0.e eVar) {
        if (eVar.a()) {
            c(eVar.a);
        } else {
            a(eVar.b);
        }
    }

    public final void c(Typeface typeface) {
        this.b.post(new a(this.a, typeface));
    }
}
