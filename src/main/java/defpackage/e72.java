package defpackage;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class e72 extends p9 {
    public e72(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // defpackage.jz
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.p9
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // defpackage.p9
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public InputStream f(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
