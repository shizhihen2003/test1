package defpackage;

import defpackage.c91;

/* loaded from: classes2.dex */
public abstract class d91 {

    public class a extends d91 {
        public final /* synthetic */ c91.b a;
        public final /* synthetic */ w81 b;

        public a(c91.b bVar, w81 w81Var) {
            this.a = bVar;
            this.b = w81Var;
        }

        @Override // defpackage.d91
        public c91 a() {
            return this.a.a(this.b, new ow1());
        }
    }

    public static d91 b(c91.b bVar, w81 w81Var) {
        return new a(bVar, w81Var);
    }

    public abstract c91 a();
}
