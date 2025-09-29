package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import defpackage.jz;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class h31 implements jz {
    public final Uri a;
    public final ContentResolver b;
    public Object c;

    public h31(ContentResolver contentResolver, Uri uri) {
        this.b = contentResolver;
        this.a = uri;
    }

    @Override // defpackage.jz
    public void b() {
        Object obj = this.c;
        if (obj != null) {
            try {
                d(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.jz
    public final void c(po1 po1Var, jz.a aVar) {
        try {
            Object objF = f(this.a, this.b);
            this.c = objF;
            aVar.f(objF);
        } catch (FileNotFoundException e) {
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

    public abstract Object f(Uri uri, ContentResolver contentResolver);
}
