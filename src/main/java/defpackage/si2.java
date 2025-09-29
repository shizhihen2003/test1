package defpackage;

import defpackage.jz;
import defpackage.rb1;

/* loaded from: classes.dex */
public class si2 implements rb1 {
    public static final si2 a = new si2();

    public static class a implements sb1 {
        public static final a a = new a();

        public static a a() {
            return a;
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return si2.c();
        }
    }

    public static class b implements jz {
        public final Object a;

        public b(Object obj) {
            this.a = obj;
        }

        @Override // defpackage.jz
        public Class a() {
            return this.a.getClass();
        }

        @Override // defpackage.jz
        public void b() {
        }

        @Override // defpackage.jz
        public void c(po1 po1Var, jz.a aVar) {
            aVar.f(this.a);
        }

        @Override // defpackage.jz
        public void cancel() {
        }

        @Override // defpackage.jz
        public mz e() {
            return mz.LOCAL;
        }
    }

    public static si2 c() {
        return a;
    }

    @Override // defpackage.rb1
    public boolean a(Object obj) {
        return true;
    }

    @Override // defpackage.rb1
    public rb1.a b(Object obj, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(obj), new b(obj));
    }
}
