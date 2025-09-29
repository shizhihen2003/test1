package defpackage;

import defpackage.jz;
import defpackage.rb1;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class wg implements rb1 {

    public static final class a implements jz {
        public final File a;

        public a(File file) {
            this.a = file;
        }

        @Override // defpackage.jz
        public Class a() {
            return ByteBuffer.class;
        }

        @Override // defpackage.jz
        public void b() {
        }

        @Override // defpackage.jz
        public void c(po1 po1Var, jz.a aVar) {
            try {
                aVar.f(ah.a(this.a));
            } catch (IOException e) {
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

    public static class b implements sb1 {
        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new wg();
        }
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(File file, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(file), new a(file));
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(File file) {
        return true;
    }
}
