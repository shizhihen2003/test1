package defpackage;

import android.net.Uri;
import com.facebook.common.util.UriUtil;
import defpackage.rb1;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class ij2 implements rb1 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList(UriUtil.HTTP_SCHEME, UriUtil.HTTPS_SCHEME)));
    public final rb1 a;

    public static class a implements sb1 {
        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new ij2(hc1Var.d(wj0.class, InputStream.class));
        }
    }

    public ij2(rb1 rb1Var) {
        this.a = rb1Var;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(Uri uri, int i, int i2, ji1 ji1Var) {
        return this.a.b(new wj0(uri.toString()), i, i2, ji1Var);
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return b.contains(uri.getScheme());
    }
}
