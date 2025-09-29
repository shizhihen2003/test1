package defpackage;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import defpackage.rb1;
import java.io.File;
import java.io.InputStream;

/* loaded from: classes.dex */
public class p72 implements rb1 {
    public final rb1 a;

    public static final class a implements sb1 {
        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new p72(hc1Var.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements sb1 {
        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new p72(hc1Var.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements sb1 {
        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new p72(hc1Var.d(Uri.class, InputStream.class));
        }
    }

    public p72(rb1 rb1Var) {
        this.a = rb1Var;
    }

    public static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    public static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(String str, int i, int i2, ji1 ji1Var) {
        Uri uriE = e(str);
        if (uriE == null || !this.a.a(uriE)) {
            return null;
        }
        return this.a.b(uriE, i, i2, ji1Var);
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(String str) {
        return true;
    }
}
