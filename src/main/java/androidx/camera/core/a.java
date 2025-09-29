package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.j;
import defpackage.bq0;
import defpackage.hb2;
import defpackage.or0;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class a implements j {
    public final Image a;
    public final C0010a[] b;
    public final bq0 c;

    /* renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    public static final class C0010a implements j.a {
        public final Image.Plane a;

        public C0010a(Image.Plane plane) {
            this.a = plane;
        }

        @Override // androidx.camera.core.j.a
        public int a() {
            return this.a.getRowStride();
        }

        @Override // androidx.camera.core.j.a
        public int b() {
            return this.a.getPixelStride();
        }

        @Override // androidx.camera.core.j.a
        public ByteBuffer getBuffer() {
            return this.a.getBuffer();
        }
    }

    public a(Image image) {
        this.a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.b = new C0010a[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.b[i] = new C0010a(planes[i]);
            }
        } else {
            this.b = new C0010a[0];
        }
        this.c = or0.e(hb2.a(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.j
    public Image H() {
        return this.a;
    }

    @Override // androidx.camera.core.j
    public int S() {
        return this.a.getFormat();
    }

    @Override // androidx.camera.core.j
    public j.a[] c() {
        return this.b;
    }

    @Override // androidx.camera.core.j, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // androidx.camera.core.j
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override // androidx.camera.core.j
    public bq0 getImageInfo() {
        return this.c;
    }

    @Override // androidx.camera.core.j
    public int getWidth() {
        return this.a.getWidth();
    }

    @Override // androidx.camera.core.j
    public Rect j() {
        return this.a.getCropRect();
    }

    @Override // androidx.camera.core.j
    public void x(Rect rect) {
        this.a.setCropRect(rect);
    }
}
