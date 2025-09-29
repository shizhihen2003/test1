package defpackage;

/* loaded from: classes.dex */
public abstract class w62 {

    public static class b extends w62 {
        public volatile boolean a;

        public b() {
            super();
        }

        @Override // defpackage.w62
        public void b(boolean z) {
            this.a = z;
        }

        @Override // defpackage.w62
        public void c() {
            if (this.a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public w62() {
    }

    public static w62 a() {
        return new b();
    }

    public abstract void b(boolean z);

    public abstract void c();
}
