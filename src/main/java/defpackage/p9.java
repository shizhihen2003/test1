package defpackage;

import android.content.res.AssetManager;
import defpackage.jz;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class p9 implements jz {
    public final String a;
    public final AssetManager b;
    public Object c;

    public p9(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.a = str;
    }

    @Override // defpackage.jz
    public void b() {
        Object obj = this.c;
        if (obj == null) {
            return;
        }
        try {
            d(obj);
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.jz
    public void c(po1 po1Var, jz.a aVar) {
        try {
            Object objF = f(this.b, this.a);
            this.c = objF;
            aVar.f(objF);
        } catch (IOException e) {
            aVar.d(e);
        }
    }

    @Override // defpackage.jz
    public void cancel() {
    }

    public abstract void d(Object obj);

    @Override // defpackage.jz
    public mz e() {
        return mz.LOCAL;
    }

    public abstract Object f(AssetManager assetManager, String str);
}
