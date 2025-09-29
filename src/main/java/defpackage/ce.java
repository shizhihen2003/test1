package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import com.facebook.common.util.UriUtil;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;

/* loaded from: classes2.dex */
public class ce extends AsyncTask {
    public final WeakReference a;
    public Uri b;
    public Uri c;
    public final int d;
    public final int e;
    public final be f;

    public static class a {
        public Bitmap a;
        public oa0 b;
        public Exception c;

        public a(Bitmap bitmap, oa0 oa0Var) {
            this.a = bitmap;
            this.b = oa0Var;
        }

        public a(Exception exc) {
            this.c = exc;
        }
    }

    public ce(Context context, Uri uri, Uri uri2, int i, int i2, be beVar) {
        this.a = new WeakReference(context);
        this.b = uri;
        this.c = uri2;
        this.d = i;
        this.e = i2;
        this.f = beVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a doInBackground(Void... voidArr) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        Context context = (Context) this.a.get();
        if (context == null) {
            return new a(new NullPointerException("context is null"));
        }
        if (this.b == null) {
            return new a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            d();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                BitmapFactory.decodeStream(context.getContentResolver().openInputStream(this.b), null, options);
                options.inSampleSize = de.d(options.outWidth, options.outHeight);
            } catch (Exception e) {
                e.printStackTrace();
            }
            boolean z = false;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeStream = null;
            while (!z) {
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(this.b);
                } catch (IOException e2) {
                    return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.b + "]", e2));
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize *= 2;
                }
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    if (options.outWidth == -1 || options.outHeight == -1) {
                        return new a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.b + "]"));
                    }
                    de.c(inputStreamOpenInputStream);
                    if (!de.b(bitmapDecodeStream, options)) {
                        z = true;
                    }
                } finally {
                    de.c(inputStreamOpenInputStream);
                }
            }
            if (bitmapDecodeStream == null) {
                return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.b + "]"));
            }
            int iH = de.h(context, this.b);
            int iF = de.f(iH);
            int iG = de.g(iH);
            oa0 oa0Var = new oa0(iH, iF, iG);
            Matrix matrix = new Matrix();
            if (iF != 0) {
                matrix.preRotate(iF);
            }
            if (iG != 1) {
                matrix.postScale(iG, 1.0f);
            }
            return !matrix.isIdentity() ? new a(de.k(bitmapDecodeStream, matrix), oa0Var) : new a(bitmapDecodeStream, oa0Var);
        } catch (IOException | NullPointerException e3) {
            return new a(e3);
        }
    }

    public final void b(Uri uri, Uri uri2) throws Throwable {
        Closeable closeable;
        Response response;
        if (uri2 == null) {
            throw new NullPointerException("Output Uri is null - cannot download image");
        }
        Context context = (Context) this.a.get();
        if (context == null) {
            throw new NullPointerException("Context is null");
        }
        OkHttpClient okHttpClientA = eg1.b.a();
        BufferedSource bufferedSource = null;
        try {
            Response responseExecute = okHttpClientA.newCall(new Request.Builder().url(uri.toString()).build()).execute();
            try {
                BufferedSource bufferedSourceSource = responseExecute.body().source();
                try {
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri2);
                    if (outputStreamOpenOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    Sink sink = Okio.sink(outputStreamOpenOutputStream);
                    bufferedSourceSource.readAll(sink);
                    de.c(bufferedSourceSource);
                    de.c(sink);
                    de.c(responseExecute.body());
                    okHttpClientA.dispatcher().cancelAll();
                    this.b = this.c;
                } catch (Throwable th) {
                    th = th;
                    response = responseExecute;
                    closeable = null;
                    bufferedSource = bufferedSourceSource;
                    de.c(bufferedSource);
                    de.c(closeable);
                    if (response != null) {
                        de.c(response.body());
                    }
                    okHttpClientA.dispatcher().cancelAll();
                    this.b = this.c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                response = responseExecute;
                closeable = null;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            response = null;
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(a aVar) {
        Exception exc = aVar.c;
        if (exc == null) {
            this.f.a(aVar.a, aVar.b, this.b, this.c);
        } else {
            this.f.onFailure(exc);
        }
    }

    public final void d() throws Throwable {
        String scheme = this.b.getScheme();
        StringBuilder sb = new StringBuilder();
        sb.append("Uri scheme: ");
        sb.append(scheme);
        if (UriUtil.HTTP_SCHEME.equals(scheme) || UriUtil.HTTPS_SCHEME.equals(scheme)) {
            b(this.b, this.c);
            return;
        }
        if ("file".equals(scheme) || UriUtil.LOCAL_CONTENT_SCHEME.equals(scheme)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Invalid Uri scheme ");
        sb2.append(scheme);
        throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
    }
}
