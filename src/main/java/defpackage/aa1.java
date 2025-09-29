package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import defpackage.zl1;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;

/* loaded from: classes2.dex */
public abstract class aa1 {

    public class a extends zl1.e {
        public final /* synthetic */ Context f;
        public final /* synthetic */ String g;
        public final /* synthetic */ pg1 i;

        public a(Context context, String str, pg1 pg1Var) {
            this.f = context;
            this.g = str;
            this.i = pg1Var;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public t91 d() {
            return aa1.f(this.f, this.g);
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(t91 t91Var) {
            zl1.d(this);
            pg1 pg1Var = this.i;
            if (pg1Var != null) {
                pg1Var.a(t91Var);
            }
        }
    }

    public class b extends zl1.e {
        public final /* synthetic */ Context f;
        public final /* synthetic */ String g;
        public final /* synthetic */ pg1 i;

        public b(Context context, String str, pg1 pg1Var) {
            this.f = context;
            this.g = str;
            this.i = pg1Var;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public t91 d() {
            return aa1.l(this.f, this.g);
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(t91 t91Var) {
            zl1.d(this);
            pg1 pg1Var = this.i;
            if (pg1Var != null) {
                pg1Var.a(t91Var);
            }
        }
    }

    public static Bundle a(String str, String[] strArr, int i, int i2, String str2) {
        Bundle bundle = new Bundle();
        if (Build.VERSION.SDK_INT >= 26) {
            bundle.putString("android:query-arg-sql-selection", str);
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
            bundle.putString("android:query-arg-sql-sort-order", str2);
            if (k02.g()) {
                bundle.putString("android:query-arg-sql-limit", i + " offset " + i2);
            }
        }
        return bundle;
    }

    public static void b(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str) || !ol1.d(str)) {
                return;
            }
            context.getContentResolver().delete(Uri.parse(str), null, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String c(String str) {
        File file = new File(str);
        return file.getParentFile() != null ? file.getParentFile().getName() : "Camera";
    }

    public static t91 d(Context context, String str) throws IOException {
        t91 t91Var = new t91();
        if (ol1.h(str)) {
            return t91Var;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                try {
                    if (ol1.d(str)) {
                        mediaMetadataRetriever.setDataSource(context, Uri.parse(str));
                    } else {
                        mediaMetadataRetriever.setDataSource(str);
                    }
                    t91Var.d(lk2.e(mediaMetadataRetriever.extractMetadata(9)));
                    mediaMetadataRetriever.release();
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                mediaMetadataRetriever.release();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return t91Var;
    }

    public static int e(Context context, String str) {
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {"%" + str + "%"};
                cursorQuery = k02.g() ? context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, a("_data like ?", strArr, 1, 0, "_id DESC"), null) : context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
                if (cursorQuery == null || cursorQuery.getCount() <= 0 || !cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return -1;
                }
                int i = qz.a(cursorQuery.getLong(cursorQuery.getColumnIndex("date_added"))) <= 1 ? cursorQuery.getInt(cursorQuery.getColumnIndex("_id")) : -1;
                cursorQuery.close();
                return i;
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return -1;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public static t91 f(Context context, String str) {
        t91 t91Var = new t91();
        if (ol1.h(str)) {
            return t91Var;
        }
        InputStream inputStream = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream inputStreamA = ol1.d(str) ? gl1.a(context, Uri.parse(str)) : new FileInputStream(str);
                try {
                    BitmapFactory.decodeStream(inputStreamA, null, options);
                    t91Var.g(options.outWidth);
                    t91Var.e(options.outHeight);
                    il1.a(inputStreamA);
                } catch (Exception e) {
                    inputStream = inputStreamA;
                    e = e;
                    e.printStackTrace();
                    il1.a(inputStream);
                    return t91Var;
                } catch (Throwable th) {
                    inputStream = inputStreamA;
                    th = th;
                    il1.a(inputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            return t91Var;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void g(Context context, String str, pg1 pg1Var) {
        zl1.h(new a(context, str, pg1Var));
    }

    public static String h(File file) {
        return URLConnection.getFileNameMap().getContentTypeFor(file.getName());
    }

    public static String i(String str) {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str).toLowerCase());
        if (TextUtils.isEmpty(mimeTypeFromExtension)) {
            mimeTypeFromExtension = h(new File(str));
        }
        return TextUtils.isEmpty(mimeTypeFromExtension) ? "image/jpeg" : mimeTypeFromExtension;
    }

    public static Long[] j(Context context, String str) {
        Long[] lArr = {0L, 0L};
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {"%" + str + "%"};
                cursorQuery = k02.g() ? context.getContentResolver().query(MediaStore.Files.getContentUri("external"), null, a("_data like ?", strArr, 1, 0, "_id DESC"), null) : context.getContentResolver().query(MediaStore.Files.getContentUri("external"), null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
                if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    lArr[0] = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
                    lArr[1] = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id")));
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return lArr;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public static String k(long j, String str) {
        return ContentUris.withAppendedId(ol1.i(str) ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI : ol1.j(str) ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : ol1.e(str) ? MediaStore.Audio.Media.EXTERNAL_CONTENT_URI : MediaStore.Files.getContentUri("external"), j).toString();
    }

    public static t91 l(Context context, String str) {
        int iC;
        int iC2;
        t91 t91Var = new t91();
        if (ol1.h(str)) {
            return t91Var;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                try {
                    if (ol1.d(str)) {
                        mediaMetadataRetriever.setDataSource(context, Uri.parse(str));
                    } else {
                        mediaMetadataRetriever.setDataSource(str);
                    }
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
                    if (TextUtils.equals("90", strExtractMetadata) || TextUtils.equals("270", strExtractMetadata)) {
                        int iC3 = lk2.c(mediaMetadataRetriever.extractMetadata(18));
                        iC = iC3;
                        iC2 = lk2.c(mediaMetadataRetriever.extractMetadata(19));
                    } else {
                        iC2 = lk2.c(mediaMetadataRetriever.extractMetadata(18));
                        iC = lk2.c(mediaMetadataRetriever.extractMetadata(19));
                    }
                    t91Var.g(iC2);
                    t91Var.e(iC);
                    t91Var.f(strExtractMetadata);
                    t91Var.d(lk2.e(mediaMetadataRetriever.extractMetadata(9)));
                    mediaMetadataRetriever.release();
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                mediaMetadataRetriever.release();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return t91Var;
    }

    public static void m(Context context, String str, pg1 pg1Var) {
        zl1.h(new b(context, str, pg1Var));
    }

    public static boolean n(int i, int i2) {
        return i > 0 && i2 > 0 && i2 > i * 3;
    }

    public static void o(Context context, int i) {
        try {
            context.getApplicationContext().getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{Long.toString(i)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
