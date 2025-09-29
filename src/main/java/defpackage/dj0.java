package defpackage;

import android.graphics.Bitmap;
import defpackage.ej0;

/* loaded from: classes.dex */
public final class dj0 implements ej0.a {
    public final ee a;
    public final r8 b;

    public dj0(ee eeVar, r8 r8Var) {
        this.a = eeVar;
        this.b = r8Var;
    }

    @Override // ej0.a
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.a.e(i, i2, config);
    }

    @Override // ej0.a
    public int[] b(int i) {
        r8 r8Var = this.b;
        return r8Var == null ? new int[i] : (int[]) r8Var.d(i, int[].class);
    }

    @Override // ej0.a
    public void c(Bitmap bitmap) {
        this.a.c(bitmap);
    }

    @Override // ej0.a
    public void d(byte[] bArr) {
        r8 r8Var = this.b;
        if (r8Var == null) {
            return;
        }
        r8Var.put(bArr);
    }

    @Override // ej0.a
    public byte[] e(int i) {
        r8 r8Var = this.b;
        return r8Var == null ? new byte[i] : (byte[]) r8Var.d(i, byte[].class);
    }

    @Override // ej0.a
    public void f(int[] iArr) {
        r8 r8Var = this.b;
        if (r8Var == null) {
            return;
        }
        r8Var.put(iArr);
    }
}
