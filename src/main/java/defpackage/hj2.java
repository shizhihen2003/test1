package defpackage;

import defpackage.rb1;
import java.io.InputStream;
import java.net.URL;

/* loaded from: classes.dex */
public class hj2 implements rb1 {
    public final rb1 a;

    public static class a implements sb1 {
        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new hj2(hc1Var.d(wj0.class, InputStream.class));
        }
    }

    public hj2(rb1 rb1Var) {
        this.a = rb1Var;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(URL url, int i, int i2, ji1 ji1Var) {
        return this.a.b(new wj0(url), i, i2, ji1Var);
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(URL url) {
        return true;
    }
}
