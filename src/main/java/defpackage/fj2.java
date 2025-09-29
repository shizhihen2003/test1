package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import com.facebook.common.util.UriUtil;
import defpackage.rb1;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class fj2 implements rb1 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", UriUtil.QUALIFIED_RESOURCE_SCHEME, UriUtil.LOCAL_CONTENT_SCHEME)));
    public final c a;

    public static final class a implements sb1, c {
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // fj2.c
        public jz a(Uri uri) {
            return new o9(this.a, uri);
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new fj2(this);
        }
    }

    public static class b implements sb1, c {
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // fj2.c
        public jz a(Uri uri) {
            return new vc0(this.a, uri);
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new fj2(this);
        }
    }

    public interface c {
        jz a(Uri uri);
    }

    public static class d implements sb1, c {
        public final ContentResolver a;

        public d(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // fj2.c
        public jz a(Uri uri) {
            return new i72(this.a, uri);
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new fj2(this);
        }
    }

    public fj2(c cVar) {
        this.a = cVar;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(Uri uri, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(uri), this.a.a(uri));
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return b.contains(uri.getScheme());
    }
}
