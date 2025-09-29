package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import defpackage.jz;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class ce2 implements jz {
    public final Uri a;
    public final fe2 b;
    public InputStream c;

    public static class a implements de2 {
        public static final String[] b = {"_data"};
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // defpackage.de2
        public Cursor a(Uri uri) {
            return this.a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public static class b implements de2 {
        public static final String[] b = {"_data"};
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // defpackage.de2
        public Cursor a(Uri uri) {
            return this.a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public ce2(Uri uri, fe2 fe2Var) {
        this.a = uri;
        this.b = fe2Var;
    }

    public static ce2 d(Context context, Uri uri, de2 de2Var) {
        return new ce2(uri, new fe2(com.bumptech.glide.a.c(context).j().g(), de2Var, com.bumptech.glide.a.c(context).e(), context.getContentResolver()));
    }

    public static ce2 f(Context context, Uri uri) {
        return d(context, uri, new a(context.getContentResolver()));
    }

    public static ce2 g(Context context, Uri uri) {
        return d(context, uri, new b(context.getContentResolver()));
    }

    @Override // defpackage.jz
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.jz
    public void b() throws IOException {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.jz
    public void c(po1 po1Var, jz.a aVar) throws Throwable {
        try {
            InputStream inputStreamH = h();
            this.c = inputStreamH;
            aVar.f(inputStreamH);
        } catch (FileNotFoundException e) {
            aVar.d(e);
        }
    }

    @Override // defpackage.jz
    public void cancel() {
    }

    @Override // defpackage.jz
    public mz e() {
        return mz.LOCAL;
    }

    public final InputStream h() throws Throwable {
        InputStream inputStreamD = this.b.d(this.a);
        int iA = inputStreamD != null ? this.b.a(this.a) : -1;
        return iA != -1 ? new sa0(inputStreamD, iA) : inputStreamD;
    }
}
