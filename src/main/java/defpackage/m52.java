package defpackage;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class m52 implements Comparable {
    public static int v = 1;
    public boolean a;
    public String b;
    public float f;
    public a m;
    public int c = -1;
    public int d = -1;
    public int e = 0;
    public boolean g = false;
    public float[] i = new float[9];
    public float[] j = new float[9];
    public v8[] n = new v8[16];
    public int p = 0;
    public int q = 0;
    public boolean r = false;
    public int s = -1;
    public float t = 0.0f;
    public HashSet u = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public m52(a aVar, String str) {
        this.m = aVar;
    }

    public static void c() {
        v++;
    }

    public final void a(v8 v8Var) {
        int i = 0;
        while (true) {
            int i2 = this.p;
            if (i >= i2) {
                v8[] v8VarArr = this.n;
                if (i2 >= v8VarArr.length) {
                    this.n = (v8[]) Arrays.copyOf(v8VarArr, v8VarArr.length * 2);
                }
                v8[] v8VarArr2 = this.n;
                int i3 = this.p;
                v8VarArr2[i3] = v8Var;
                this.p = i3 + 1;
                return;
            }
            if (this.n[i] == v8Var) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(m52 m52Var) {
        return this.c - m52Var.c;
    }

    public final void d(v8 v8Var) {
        int i = this.p;
        int i2 = 0;
        while (i2 < i) {
            if (this.n[i2] == v8Var) {
                while (i2 < i - 1) {
                    v8[] v8VarArr = this.n;
                    int i3 = i2 + 1;
                    v8VarArr[i2] = v8VarArr[i3];
                    i2 = i3;
                }
                this.p--;
                return;
            }
            i2++;
        }
    }

    public void e() {
        this.b = null;
        this.m = a.UNKNOWN;
        this.e = 0;
        this.c = -1;
        this.d = -1;
        this.f = 0.0f;
        this.g = false;
        this.r = false;
        this.s = -1;
        this.t = 0.0f;
        int i = this.p;
        for (int i2 = 0; i2 < i; i2++) {
            this.n[i2] = null;
        }
        this.p = 0;
        this.q = 0;
        this.a = false;
        Arrays.fill(this.j, 0.0f);
    }

    public void f(z11 z11Var, float f) {
        this.f = f;
        this.g = true;
        this.r = false;
        this.s = -1;
        this.t = 0.0f;
        int i = this.p;
        this.d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.n[i2].A(z11Var, this, false);
        }
        this.p = 0;
    }

    public void g(a aVar, String str) {
        this.m = aVar;
    }

    public final void h(z11 z11Var, v8 v8Var) {
        int i = this.p;
        for (int i2 = 0; i2 < i; i2++) {
            this.n[i2].B(z11Var, v8Var, false);
        }
        this.p = 0;
    }

    public String toString() {
        if (this.b != null) {
            return "" + this.b;
        }
        return "" + this.c;
    }
}
