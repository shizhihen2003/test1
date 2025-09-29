package defpackage;

import android.graphics.Bitmap;
import defpackage.d60;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class f72 implements vx1 {
    public final d60 a;
    public final r8 b;

    public static class a implements d60.b {
        public final mv1 a;
        public final aa0 b;

        public a(mv1 mv1Var, aa0 aa0Var) {
            this.a = mv1Var;
            this.b = aa0Var;
        }

        @Override // d60.b
        public void a() {
            this.a.b();
        }

        @Override // d60.b
        public void b(ee eeVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                eeVar.c(bitmap);
                throw iOExceptionA;
            }
        }
    }

    public f72(d60 d60Var, r8 r8Var) {
        this.a = d60Var;
        this.b = r8Var;
    }

    @Override // defpackage.vx1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public px1 b(InputStream inputStream, int i, int i2, ji1 ji1Var) {
        boolean z;
        mv1 mv1Var;
        if (inputStream instanceof mv1) {
            mv1Var = (mv1) inputStream;
            z = false;
        } else {
            z = true;
            mv1Var = new mv1(inputStream, this.b);
        }
        aa0 aa0VarB = aa0.b(mv1Var);
        try {
            return this.a.f(new p81(aa0VarB), i, i2, ji1Var, new a(mv1Var, aa0VarB));
        } finally {
            aa0VarB.d();
            if (z) {
                mv1Var.d();
            }
        }
    }

    @Override // defpackage.vx1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, ji1 ji1Var) {
        return this.a.p(inputStream);
    }
}
