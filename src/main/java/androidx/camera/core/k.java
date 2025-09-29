package androidx.camera.core;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.camera.core.i;
import com.facebook.cache.disk.DefaultDiskStorage;
import defpackage.b41;
import defpackage.br0;
import defpackage.la0;
import defpackage.ua0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class k implements Runnable {
    public final j a;
    public final int b;
    public final int c;
    public final i.n d;
    public final Executor e;
    public final b f;
    public final Executor g;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[br0.a.EnumC0039a.values().length];
            a = iArr;
            try {
                iArr[br0.a.EnumC0039a.ENCODE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[br0.a.EnumC0039a.DECODE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[br0.a.EnumC0039a.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface b {
        void a(i.o oVar);

        void b(c cVar, String str, Throwable th);
    }

    public enum c {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    public k(j jVar, i.n nVar, int i, int i2, Executor executor, Executor executor2, b bVar) {
        this.a = jVar;
        this.d = nVar;
        this.b = i;
        this.c = i2;
        this.f = bVar;
        this.e = executor;
        this.g = executor2;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a7  */
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(java.io.File r6) {
        /*
            r5 = this;
            defpackage.rn1.g(r6)
            r0 = 0
            boolean r1 = r5.i()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            if (r1 == 0) goto L5e
            androidx.camera.core.i$n r1 = r5.d     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            android.content.ContentValues r1 = r1.b()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            if (r1 == 0) goto L29
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            androidx.camera.core.i$n r2 = r5.d     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            android.content.ContentValues r2 = r2.b()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            goto L2e
        L1e:
            r0 = move-exception
            goto Lab
        L21:
            r1 = move-exception
        L22:
            r4 = r1
            r1 = r0
            r0 = r4
            goto L9c
        L27:
            r1 = move-exception
            goto L22
        L29:
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            r1.<init>()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
        L2e:
            r2 = 1
            r5.q(r1, r2)     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            androidx.camera.core.i$n r2 = r5.d     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            android.content.ContentResolver r2 = r2.a()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            androidx.camera.core.i$n r3 = r5.d     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            android.net.Uri r3 = r3.f()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            android.net.Uri r1 = r2.insert(r3, r1)     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            if (r1 != 0) goto L4d
            androidx.camera.core.k$c r2 = androidx.camera.core.k.c.FILE_IO_FAILED     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L49 java.io.IOException -> L4b
            java.lang.String r3 = "Failed to insert URI."
            goto L98
        L49:
            r0 = move-exception
            goto L9c
        L4b:
            r0 = move-exception
            goto L9c
        L4d:
            boolean r2 = r5.f(r6, r1)     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L49 java.io.IOException -> L4b
            if (r2 != 0) goto L58
            androidx.camera.core.k$c r2 = androidx.camera.core.k.c.FILE_IO_FAILED     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L49 java.io.IOException -> L4b
            java.lang.String r3 = "Failed to save to URI."
            goto L5a
        L58:
            r2 = r0
            r3 = r2
        L5a:
            r5.r(r1)     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L49 java.io.IOException -> L4b
            goto L98
        L5e:
            boolean r1 = r5.j()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            if (r1 == 0) goto L6e
            androidx.camera.core.i$n r1 = r5.d     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            java.io.OutputStream r1 = r1.e()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            r5.e(r6, r1)     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            goto L95
        L6e:
            boolean r1 = r5.h()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            if (r1 == 0) goto L95
            androidx.camera.core.i$n r1 = r5.d     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            java.io.File r1 = r1.c()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            if (r2 == 0) goto L83
            r1.delete()     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
        L83:
            boolean r2 = r6.renameTo(r1)     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            if (r2 != 0) goto L8e
            androidx.camera.core.k$c r2 = androidx.camera.core.k.c.FILE_IO_FAILED     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            java.lang.String r3 = "Failed to rename file."
            goto L90
        L8e:
            r2 = r0
            r3 = r2
        L90:
            android.net.Uri r1 = android.net.Uri.fromFile(r1)     // Catch: java.lang.Throwable -> L1e java.lang.IllegalArgumentException -> L21 java.io.IOException -> L27
            goto L98
        L95:
            r1 = r0
            r2 = r1
            r3 = r2
        L98:
            r6.delete()
            goto La1
        L9c:
            androidx.camera.core.k$c r2 = androidx.camera.core.k.c.FILE_IO_FAILED     // Catch: java.lang.Throwable -> L1e
            java.lang.String r3 = "Failed to write destination file."
            goto L98
        La1:
            if (r2 == 0) goto La7
            r5.n(r2, r3, r0)
            goto Laa
        La7:
            r5.o(r1)
        Laa:
            return
        Lab:
            r6.delete()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.k.m(java.io.File):void");
    }

    public final void e(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean f(File file, Uri uri) throws IOException {
        OutputStream outputStreamOpenOutputStream = this.d.a().openOutputStream(uri);
        if (outputStreamOpenOutputStream == null) {
            if (outputStreamOpenOutputStream == null) {
                return false;
            }
            outputStreamOpenOutputStream.close();
            return false;
        }
        try {
            e(file, outputStreamOpenOutputStream);
            outputStreamOpenOutputStream.close();
            return true;
        } catch (Throwable th) {
            try {
                outputStreamOpenOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final byte[] g(j jVar, int i) {
        boolean zN = br0.n(jVar);
        int iS = jVar.S();
        if (iS == 256) {
            return !zN ? br0.i(jVar) : br0.j(jVar, jVar.j(), i);
        }
        if (iS == 35) {
            return br0.p(jVar, zN ? jVar.j() : null, i);
        }
        b41.k("ImageSaver", "Unrecognized image format: " + iS);
        return null;
    }

    public final boolean h() {
        return this.d.c() != null;
    }

    public final boolean i() {
        return (this.d.f() == null || this.d.a() == null || this.d.b() == null) ? false : true;
    }

    public final boolean j() {
        return this.d.e() != null;
    }

    public final /* synthetic */ void k(c cVar, String str, Throwable th) {
        this.f.b(cVar, str, th);
    }

    public final /* synthetic */ void l(Uri uri) {
        this.f.a(new i.o(uri));
    }

    public final void n(final c cVar, final String str, final Throwable th) {
        try {
            this.e.execute(new Runnable() { // from class: wq0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.k(cVar, str, th);
                }
            });
        } catch (RejectedExecutionException unused) {
            b41.c("ImageSaver", "Application executor rejected executing OnImageSavedCallback.onError callback. Skipping.");
        }
    }

    public final void o(final Uri uri) {
        try {
            this.e.execute(new Runnable() { // from class: vq0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.l(uri);
                }
            });
        } catch (RejectedExecutionException unused) {
            b41.c("ImageSaver", "Application executor rejected executing OnImageSavedCallback.onImageSaved callback. Skipping.");
        }
    }

    public final File p() throws IOException {
        File fileCreateTempFile;
        c cVar;
        String str;
        Throwable th;
        j jVar;
        try {
            if (h()) {
                fileCreateTempFile = new File(this.d.c().getParent(), "CameraX" + UUID.randomUUID().toString() + DefaultDiskStorage.FileType.TEMP);
            } else {
                fileCreateTempFile = File.createTempFile("CameraX", DefaultDiskStorage.FileType.TEMP);
            }
            try {
                jVar = this.a;
            } catch (br0.a e) {
                int i = a.a[e.a().ordinal()];
                if (i == 1) {
                    cVar = c.ENCODE_FAILED;
                    str = "Failed to encode mImage";
                    th = e;
                } else if (i != 2) {
                    cVar = c.UNKNOWN;
                    str = "Failed to transcode mImage";
                    th = e;
                } else {
                    cVar = c.CROP_FAILED;
                    str = "Failed to crop mImage";
                    th = e;
                }
            } catch (IOException e2) {
                e = e2;
                cVar = c.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e;
            } catch (IllegalArgumentException e3) {
                e = e3;
                cVar = c.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream.write(g(this.a, this.c));
                    la0 la0VarH = la0.h(fileCreateTempFile);
                    la0.j(this.a).g(la0VarH);
                    if (!new ua0().b(this.a)) {
                        la0VarH.z(this.b);
                    }
                    i.k kVarD = this.d.d();
                    if (kVarD.b()) {
                        la0VarH.l();
                    }
                    if (kVarD.c()) {
                        la0VarH.m();
                    }
                    if (kVarD.a() != null) {
                        la0VarH.b(this.d.d().a());
                    }
                    la0VarH.A();
                    fileOutputStream.close();
                    if (jVar != null) {
                        jVar.close();
                    }
                    th = null;
                    cVar = null;
                    str = null;
                    if (cVar == null) {
                        return fileCreateTempFile;
                    }
                    n(cVar, str, th);
                    fileCreateTempFile.delete();
                    return null;
                } finally {
                }
            } catch (Throwable th2) {
                if (jVar != null) {
                    try {
                        jVar.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException e4) {
            n(c.FILE_IO_FAILED, "Failed to create temp file", e4);
            return null;
        }
    }

    public final void q(ContentValues contentValues, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i));
        }
    }

    public final void r(Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            q(contentValues, 0);
            this.d.a().update(uri, contentValues, null, null);
        }
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        final File fileP = p();
        if (fileP != null) {
            this.g.execute(new Runnable() { // from class: uq0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.m(fileP);
                }
            });
        }
    }
}
