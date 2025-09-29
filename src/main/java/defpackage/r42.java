package defpackage;

import androidx.camera.core.j;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class r42 implements pq0 {
    public final int a;
    public final j b;

    public r42(j jVar, String str) {
        bq0 imageInfo = jVar.getImageInfo();
        if (imageInfo == null) {
            throw new IllegalArgumentException("ImageProxy has no associated ImageInfo");
        }
        Integer num = (Integer) imageInfo.b().c(str);
        if (num == null) {
            throw new IllegalArgumentException("ImageProxy has no associated tag");
        }
        this.a = num.intValue();
        this.b = jVar;
    }

    @Override // defpackage.pq0
    public ListenableFuture a(int i) {
        return i != this.a ? ri0.f(new IllegalArgumentException("Capture id does not exist in the bundle")) : ri0.h(this.b);
    }

    @Override // defpackage.pq0
    public List b() {
        return Collections.singletonList(Integer.valueOf(this.a));
    }

    public void c() {
        this.b.close();
    }
}
