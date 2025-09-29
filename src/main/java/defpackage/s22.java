package defpackage;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.e;
import androidx.camera.core.j;

/* loaded from: classes.dex */
public final class s22 extends e {
    public final Object d;
    public final bq0 e;
    public Rect f;
    public final int g;
    public final int i;

    public s22(j jVar, bq0 bq0Var) {
        this(jVar, null, bq0Var);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.j
    public int getHeight() {
        return this.i;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.j
    public bq0 getImageInfo() {
        return this.e;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.j
    public int getWidth() {
        return this.g;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.j
    public Rect j() {
        synchronized (this.d) {
            try {
                if (this.f == null) {
                    return new Rect(0, 0, getWidth(), getHeight());
                }
                return new Rect(this.f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.e, androidx.camera.core.j
    public void x(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.d) {
            this.f = rect;
        }
    }

    public s22(j jVar, Size size, bq0 bq0Var) {
        super(jVar);
        this.d = new Object();
        if (size == null) {
            this.g = super.getWidth();
            this.i = super.getHeight();
        } else {
            this.g = size.getWidth();
            this.i = size.getHeight();
        }
        this.e = bq0Var;
    }
}
