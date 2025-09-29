package defpackage;

import android.graphics.ImageDecoder;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class vs0 implements vx1 {
    public final zd a = new zd();

    @Override // defpackage.vx1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public px1 b(InputStream inputStream, int i, int i2, ji1 ji1Var) {
        return this.a.c(ImageDecoder.createSource(ah.b(inputStream)), i, i2, ji1Var);
    }

    @Override // defpackage.vx1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, ji1 ji1Var) {
        return true;
    }
}
