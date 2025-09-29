package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* loaded from: classes.dex */
public final class fb extends ij1 {
    public final Object a;
    public final la0 b;
    public final int c;
    public final Size d;
    public final Rect e;
    public final int f;
    public final Matrix g;
    public final vk h;

    public fb(Object obj, la0 la0Var, int i, Size size, Rect rect, int i2, Matrix matrix, vk vkVar) {
        if (obj == null) {
            throw new NullPointerException("Null data");
        }
        this.a = obj;
        this.b = la0Var;
        this.c = i;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.e = rect;
        this.f = i2;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.g = matrix;
        if (vkVar == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.h = vkVar;
    }

    @Override // defpackage.ij1
    public vk a() {
        return this.h;
    }

    @Override // defpackage.ij1
    public Rect b() {
        return this.e;
    }

    @Override // defpackage.ij1
    public Object c() {
        return this.a;
    }

    @Override // defpackage.ij1
    public la0 d() {
        return this.b;
    }

    @Override // defpackage.ij1
    public int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        la0 la0Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ij1)) {
            return false;
        }
        ij1 ij1Var = (ij1) obj;
        return this.a.equals(ij1Var.c()) && ((la0Var = this.b) != null ? la0Var.equals(ij1Var.d()) : ij1Var.d() == null) && this.c == ij1Var.e() && this.d.equals(ij1Var.h()) && this.e.equals(ij1Var.b()) && this.f == ij1Var.f() && this.g.equals(ij1Var.g()) && this.h.equals(ij1Var.a());
    }

    @Override // defpackage.ij1
    public int f() {
        return this.f;
    }

    @Override // defpackage.ij1
    public Matrix g() {
        return this.g;
    }

    @Override // defpackage.ij1
    public Size h() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        la0 la0Var = this.b;
        return ((((((((((((iHashCode ^ (la0Var == null ? 0 : la0Var.hashCode())) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.a + ", exif=" + this.b + ", format=" + this.c + ", size=" + this.d + ", cropRect=" + this.e + ", rotationDegrees=" + this.f + ", sensorToBufferTransform=" + this.g + ", cameraCaptureResult=" + this.h + "}";
    }
}
