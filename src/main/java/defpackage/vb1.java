package defpackage;

import android.graphics.Matrix;
import android.media.ImageReader;
import androidx.camera.core.j;

/* loaded from: classes.dex */
public class vb1 extends j4 {
    public volatile hb2 d;
    public volatile Long e;
    public volatile Integer f;
    public volatile Matrix g;

    public vb1(ImageReader imageReader) {
        super(imageReader);
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }

    @Override // defpackage.j4, defpackage.rq0
    public j c() {
        return l(super.h());
    }

    @Override // defpackage.j4, defpackage.rq0
    public j h() {
        return l(super.h());
    }

    public final j l(j jVar) {
        bq0 imageInfo = jVar.getImageInfo();
        return new s22(jVar, or0.e(this.d != null ? this.d : imageInfo.b(), this.e != null ? this.e.longValue() : imageInfo.getTimestamp(), this.f != null ? this.f.intValue() : imageInfo.c(), this.g != null ? this.g : imageInfo.d()));
    }

    public void m(hb2 hb2Var) {
        this.d = hb2Var;
    }
}
