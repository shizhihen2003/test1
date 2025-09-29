package defpackage;

import defpackage.jz;
import defpackage.rb1;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class qg implements rb1 {
    public final b a;

    public static class a implements sb1 {

        /* renamed from: qg$a$a, reason: collision with other inner class name */
        public class C0106a implements b {
            public C0106a() {
            }

            @Override // qg.b
            public Class a() {
                return ByteBuffer.class;
            }

            @Override // qg.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new qg(new C0106a());
        }
    }

    public interface b {
        Class a();

        Object b(byte[] bArr);
    }

    public static class c implements jz {
        public final byte[] a;
        public final b b;

        public c(byte[] bArr, b bVar) {
            this.a = bArr;
            this.b = bVar;
        }

        @Override // defpackage.jz
        public Class a() {
            return this.b.a();
        }

        @Override // defpackage.jz
        public void b() {
        }

        @Override // defpackage.jz
        public void c(po1 po1Var, jz.a aVar) {
            aVar.f(this.b.b(this.a));
        }

        @Override // defpackage.jz
        public void cancel() {
        }

        @Override // defpackage.jz
        public mz e() {
            return mz.LOCAL;
        }
    }

    public static class d implements sb1 {

        public class a implements b {
            public a() {
            }

            @Override // qg.b
            public Class a() {
                return InputStream.class;
            }

            @Override // qg.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new qg(new a());
        }
    }

    public qg(b bVar) {
        this.a = bVar;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(byte[] bArr, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(bArr), new c(bArr, this.a));
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(byte[] bArr) {
        return true;
    }
}
