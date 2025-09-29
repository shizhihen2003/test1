package defpackage;

import android.graphics.Matrix;
import defpackage.na0;

/* loaded from: classes.dex */
public final class wk implements bq0 {
    public final vk a;

    public wk(vk vkVar) {
        this.a = vkVar;
    }

    @Override // defpackage.bq0
    public void a(na0.b bVar) {
        this.a.a(bVar);
    }

    @Override // defpackage.bq0
    public hb2 b() {
        return this.a.b();
    }

    @Override // defpackage.bq0
    public int c() {
        return 0;
    }

    @Override // defpackage.bq0
    public Matrix d() {
        return new Matrix();
    }

    public vk e() {
        return this.a;
    }

    @Override // defpackage.bq0
    public long getTimestamp() {
        return this.a.getTimestamp();
    }
}
