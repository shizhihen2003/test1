package androidx.camera.core;

import android.graphics.Rect;
import androidx.camera.core.q;

/* loaded from: classes.dex */
public final class d extends q.g {
    public final Rect a;
    public final int b;
    public final int c;

    public d(Rect rect, int i, int i2) {
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.a = rect;
        this.b = i;
        this.c = i2;
    }

    @Override // androidx.camera.core.q.g
    public Rect a() {
        return this.a;
    }

    @Override // androidx.camera.core.q.g
    public int b() {
        return this.b;
    }

    @Override // androidx.camera.core.q.g
    public int c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q.g)) {
            return false;
        }
        q.g gVar = (q.g) obj;
        return this.a.equals(gVar.a()) && this.b == gVar.b() && this.c == gVar.c();
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public String toString() {
        return "TransformationInfo{cropRect=" + this.a + ", rotationDegrees=" + this.b + ", targetRotation=" + this.c + "}";
    }
}
