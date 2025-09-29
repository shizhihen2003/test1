package defpackage;

import android.graphics.Rect;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.i22;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public interface bm extends am {
    public static final bm a = new a();

    public class a implements bm {
        @Override // defpackage.bm
        public void a(i22.b bVar) {
        }

        @Override // defpackage.am
        public ListenableFuture b(boolean z) {
            return ri0.h(null);
        }

        @Override // defpackage.am
        public ListenableFuture c(float f) {
            return ri0.h(null);
        }

        @Override // defpackage.bm
        public void d(ov ovVar) {
        }

        @Override // defpackage.bm
        public ListenableFuture e(List list, int i, int i2) {
            return ri0.h(Collections.emptyList());
        }

        @Override // defpackage.am
        public ListenableFuture f() {
            return ri0.h(null);
        }

        @Override // defpackage.am
        public ListenableFuture g(float f) {
            return ri0.h(null);
        }

        @Override // defpackage.bm
        public Rect h() {
            return new Rect();
        }

        @Override // defpackage.bm
        public void i(int i) {
        }

        @Override // defpackage.bm
        public ov j() {
            return null;
        }

        @Override // defpackage.am
        public ListenableFuture k(gf0 gf0Var) {
            return ri0.h(sf0.b());
        }

        @Override // defpackage.bm
        public void l() {
        }
    }

    public static final class b extends Exception {
        public pk a;

        public b(pk pkVar) {
            this.a = pkVar;
        }
    }

    public interface c {
        void a();

        void b(List list);
    }

    void a(i22.b bVar);

    void d(ov ovVar);

    ListenableFuture e(List list, int i, int i2);

    Rect h();

    void i(int i);

    ov j();

    void l();
}
