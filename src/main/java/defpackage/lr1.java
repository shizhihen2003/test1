package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import defpackage.jz;
import defpackage.rb1;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class lr1 implements rb1 {
    public final Context a;
    public final rb1 b;
    public final rb1 c;
    public final Class d;

    public static abstract class a implements sb1 {
        public final Context a;
        public final Class b;

        public a(Context context, Class cls) {
            this.a = context;
            this.b = cls;
        }

        @Override // defpackage.sb1
        public final rb1 b(hc1 hc1Var) {
            return new lr1(this.a, hc1Var.d(File.class, this.b), hc1Var.d(Uri.class, this.b), this.b);
        }
    }

    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    public static final class d implements jz {
        public static final String[] n = {"_data"};
        public final Context a;
        public final rb1 b;
        public final rb1 c;
        public final Uri d;
        public final int e;
        public final int f;
        public final ji1 g;
        public final Class i;
        public volatile boolean j;
        public volatile jz m;

        public d(Context context, rb1 rb1Var, rb1 rb1Var2, Uri uri, int i, int i2, ji1 ji1Var, Class cls) {
            this.a = context.getApplicationContext();
            this.b = rb1Var;
            this.c = rb1Var2;
            this.d = uri;
            this.e = i;
            this.f = i2;
            this.g = ji1Var;
            this.i = cls;
        }

        @Override // defpackage.jz
        public Class a() {
            return this.i;
        }

        @Override // defpackage.jz
        public void b() {
            jz jzVar = this.m;
            if (jzVar != null) {
                jzVar.b();
            }
        }

        @Override // defpackage.jz
        public void c(po1 po1Var, jz.a aVar) {
            try {
                jz jzVarF = f();
                if (jzVarF == null) {
                    aVar.d(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                    return;
                }
                this.m = jzVarF;
                if (this.j) {
                    cancel();
                } else {
                    jzVarF.c(po1Var, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.d(e);
            }
        }

        @Override // defpackage.jz
        public void cancel() {
            this.j = true;
            jz jzVar = this.m;
            if (jzVar != null) {
                jzVar.cancel();
            }
        }

        public final rb1.a d() {
            if (Environment.isExternalStorageLegacy()) {
                return this.b.b(h(this.d), this.e, this.f, this.g);
            }
            return this.c.b(g() ? MediaStore.setRequireOriginal(this.d) : this.d, this.e, this.f, this.g);
        }

        @Override // defpackage.jz
        public mz e() {
            return mz.LOCAL;
        }

        public final jz f() {
            rb1.a aVarD = d();
            if (aVarD != null) {
                return aVarD.c;
            }
            return null;
        }

        public final boolean g() {
            return this.a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        public final File h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.a.getContentResolver().query(uri, n, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }
    }

    public lr1(Context context, rb1 rb1Var, rb1 rb1Var2, Class cls) {
        this.a = context.getApplicationContext();
        this.b = rb1Var;
        this.c = rb1Var2;
        this.d = cls;
    }

    @Override // defpackage.rb1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rb1.a b(Uri uri, int i, int i2, ji1 ji1Var) {
        return new rb1.a(new wf1(uri), new d(this.a, this.b, this.c, uri, i, i2, ji1Var, this.d));
    }

    @Override // defpackage.rb1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && x91.b(uri);
    }
}
