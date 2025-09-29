package defpackage;

import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class tg implements vx1 {
    public final zd a = new zd();

    @Override // defpackage.vx1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public px1 b(ByteBuffer byteBuffer, int i, int i2, ji1 ji1Var) {
        return this.a.c(ImageDecoder.createSource(byteBuffer), i, i2, ji1Var);
    }

    @Override // defpackage.vx1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, ji1 ji1Var) {
        return true;
    }
}
