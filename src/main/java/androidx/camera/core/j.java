package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import defpackage.bq0;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface j extends AutoCloseable {

    public interface a {
        int a();

        int b();

        ByteBuffer getBuffer();
    }

    Image H();

    int S();

    a[] c();

    @Override // java.lang.AutoCloseable
    void close();

    int getHeight();

    bq0 getImageInfo();

    int getWidth();

    Rect j();

    void x(Rect rect);
}
