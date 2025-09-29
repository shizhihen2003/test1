package defpackage;

/* loaded from: classes.dex */
public abstract class uj0 {

    public class a implements b {
        public volatile Object a;
        public final /* synthetic */ b b;

        public a(b bVar) {
            this.b = bVar;
        }

        @Override // uj0.b
        public Object get() {
            if (this.a == null) {
                synchronized (this) {
                    try {
                        if (this.a == null) {
                            this.a = qn1.d(this.b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.a;
        }
    }

    public interface b {
        Object get();
    }

    public static b a(b bVar) {
        return new a(bVar);
    }
}
