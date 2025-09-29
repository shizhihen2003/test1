package defpackage;

import android.content.Context;
import android.net.Uri;
import defpackage.rb1;

/* loaded from: classes.dex */
public class w91 implements rb1 {
    public final Context a;

    public static class a implements sb1 {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new w91(this.a);
        }
    }

    public w91(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(Uri uri, int i, int i2, ji1 ji1Var) {
        if (x91.d(i, i2)) {
            return new rb1.a(new wf1(uri), ce2.f(this.a, uri));
        }
        return null;
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return x91.a(uri);
    }
}
