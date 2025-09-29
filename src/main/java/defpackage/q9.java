package defpackage;

import android.content.res.AssetManager;
import android.net.Uri;
import defpackage.rb1;

/* loaded from: classes.dex */
public class q9 implements rb1 {
    public static final int c = 22;
    public final AssetManager a;
    public final a b;

    public interface a {
        jz a(AssetManager assetManager, String str);
    }

    public static class b implements sb1, a {
        public final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // q9.a
        public jz a(AssetManager assetManager, String str) {
            return new uc0(assetManager, str);
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new q9(this.a, this);
        }
    }

    public static class c implements sb1, a {
        public final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // q9.a
        public jz a(AssetManager assetManager, String str) {
            return new e72(assetManager, str);
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new q9(this.a, this);
        }
    }

    public q9(AssetManager assetManager, a aVar) {
        this.a = assetManager;
        this.b = aVar;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(Uri uri, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(uri), this.b.a(this.a, uri.toString().substring(c)));
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
