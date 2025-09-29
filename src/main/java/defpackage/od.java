package defpackage;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public class od implements ei1 {

    public static abstract class a {
        public static a c(ij1 ij1Var, int i) {
            return new sa(ij1Var, i);
        }

        public abstract int a();

        public abstract ij1 b();
    }

    @Override // defpackage.ei1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ij1 apply(a aVar) {
        ij1 ij1VarB = aVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) ij1VarB.c()).compress(Bitmap.CompressFormat.JPEG, aVar.a(), byteArrayOutputStream);
        ((Bitmap) ij1VarB.c()).recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        la0 la0VarD = ij1VarB.d();
        Objects.requireNonNull(la0VarD);
        return ij1.l(byteArray, la0VarD, 256, ij1VarB.h(), ij1VarB.b(), ij1VarB.f(), ij1VarB.g(), ij1VarB.a());
    }
}
