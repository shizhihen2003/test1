package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import defpackage.jz;
import defpackage.rb1;
import java.io.File;
import java.io.FileNotFoundException;

/* loaded from: classes.dex */
public final class v91 implements rb1 {
    public final Context a;

    public static final class a implements sb1 {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.sb1
        public rb1 b(hc1 hc1Var) {
            return new v91(this.a);
        }
    }

    public static class b implements jz {
        public static final String[] c = {"_data"};
        public final Context a;
        public final Uri b;

        public b(Context context, Uri uri) {
            this.a = context;
            this.b = uri;
        }

        @Override // defpackage.jz
        public Class a() {
            return File.class;
        }

        @Override // defpackage.jz
        public void b() {
        }

        @Override // defpackage.jz
        public void c(po1 po1Var, jz.a aVar) {
            Cursor cursorQuery = this.a.getContentResolver().query(this.b, c, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    cursorQuery.close();
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.f(new File(string));
                return;
            }
            aVar.d(new FileNotFoundException("Failed to find file path for: " + this.b));
        }

        @Override // defpackage.jz
        public void cancel() {
        }

        @Override // defpackage.jz
        public mz e() {
            return mz.LOCAL;
        }
    }

    public v91(Context context) {
        this.a = context;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(Uri uri, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(uri), new b(this.a, uri));
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return x91.b(uri);
    }
}
