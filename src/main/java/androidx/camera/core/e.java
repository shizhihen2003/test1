package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.j;
import defpackage.bq0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class e implements j {
    public final j b;
    public final Object a = new Object();
    public final Set c = new HashSet();

    public interface a {
        void b(j jVar);
    }

    public e(j jVar) {
        this.b = jVar;
    }

    @Override // androidx.camera.core.j
    public Image H() {
        return this.b.H();
    }

    @Override // androidx.camera.core.j
    public int S() {
        return this.b.S();
    }

    public void a() {
        HashSet hashSet;
        synchronized (this.a) {
            hashSet = new HashSet(this.c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b(this);
        }
    }

    public void addOnImageCloseListener(a aVar) {
        synchronized (this.a) {
            this.c.add(aVar);
        }
    }

    @Override // androidx.camera.core.j
    public j.a[] c() {
        return this.b.c();
    }

    @Override // androidx.camera.core.j, java.lang.AutoCloseable
    public void close() {
        this.b.close();
        a();
    }

    @Override // androidx.camera.core.j
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // androidx.camera.core.j
    public bq0 getImageInfo() {
        return this.b.getImageInfo();
    }

    @Override // androidx.camera.core.j
    public int getWidth() {
        return this.b.getWidth();
    }

    @Override // androidx.camera.core.j
    public Rect j() {
        return this.b.j();
    }

    @Override // androidx.camera.core.j
    public void x(Rect rect) {
        this.b.x(rect);
    }
}
