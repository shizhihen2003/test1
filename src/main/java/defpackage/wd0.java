package defpackage;

import android.os.ParcelFileDescriptor;
import defpackage.jz;
import defpackage.rb1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class wd0 implements rb1 {
    public final d a;

    public static class a implements sb1 {
        public final d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // defpackage.sb1
        public final rb1 b(hc1 hc1Var) {
            return new wd0(this.a);
        }
    }

    public static class b extends a {

        public class a implements d {
            @Override // wd0.d
            public Class a() {
                return ParcelFileDescriptor.class;
            }

            @Override // wd0.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // wd0.d
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c implements jz {
        public final File a;
        public final d b;
        public Object c;

        public c(File file, d dVar) {
            this.a = file;
            this.b = dVar;
        }

        @Override // defpackage.jz
        public Class a() {
            return this.b.a();
        }

        @Override // defpackage.jz
        public void b() {
            Object obj = this.c;
            if (obj != null) {
                try {
                    this.b.b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // defpackage.jz
        public void c(po1 po1Var, jz.a aVar) {
            try {
                Object objC = this.b.c(this.a);
                this.c = objC;
                aVar.f(objC);
            } catch (FileNotFoundException e) {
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

    public interface d {
        Class a();

        void b(Object obj);

        Object c(File file);
    }

    public static class e extends a {

        public class a implements d {
            @Override // wd0.d
            public Class a() {
                return InputStream.class;
            }

            @Override // wd0.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // wd0.d
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(File file) {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public wd0(d dVar) {
        this.a = dVar;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(File file, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(file), new c(file, this.a));
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(File file) {
        return true;
    }
}
