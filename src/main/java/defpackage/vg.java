package defpackage;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class vg implements y80 {
    @Override // defpackage.y80
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, File file, ji1 ji1Var) throws Throwable {
        try {
            ah.f(byteBuffer, file);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
