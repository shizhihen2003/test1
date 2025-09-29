package defpackage;

import android.util.Base64;
import defpackage.jz;
import defpackage.rb1;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class nz implements rb1 {
    public final a a;

    public interface a {
        Class a();

        void b(Object obj);

        Object decode(String str);
    }

    public static final class b implements jz {
        public final String a;
        public final a b;
        public Object c;

        public b(String str, a aVar) {
            this.a = str;
            this.b = aVar;
        }

        @Override // defpackage.jz
        public Class a() {
            return this.b.a();
        }

        @Override // defpackage.jz
        public void b() {
            try {
                this.b.b(this.c);
            } catch (IOException unused) {
            }
        }

        @Override // defpackage.jz
        public void c(po1 po1Var, jz.a aVar) {
            try {
                Object objDecode = this.b.decode(this.a);
                this.c = objDecode;
                aVar.f(objDecode);
            } catch (IllegalArgumentException e) {
                aVar.d(e);
            }
        }

        @Override // defpackage.jz
        public void cancel() {
        }

        @Override // defpackage.jz
        public mz e() {
            return mz.LOCAL;
        }
    }

    public static final class c implements sb1 {
        public final a a = new a();

        public class a implements a {
            public a() {
            }

            @Override // nz.a
            public Class a() {
                return InputStream.class;
            }

            @Override // nz.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // nz.a
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public InputStream decode(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new nz(this.a);
        }
    }

    public nz(a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.rb1
    public boolean a(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    @Override // defpackage.rb1
    public rb1.a b(Object obj, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(obj), new b(obj.toString(), this.a));
    }
}
