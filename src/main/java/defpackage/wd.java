package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public class wd implements yx1 {
    public static final hi1 b = hi1.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final hi1 c = hi1.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    public final r8 a;

    public wd(r8 r8Var) {
        this.a = r8Var;
    }

    @Override // defpackage.yx1
    public x80 b(ji1 ji1Var) {
        return x80.TRANSFORMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006c A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #1 {all -> 0x0052, blocks: (B:3:0x001f, B:15:0x004e, B:27:0x0063, B:29:0x006c, B:22:0x0059, B:23:0x005c, B:25:0x005f), top: B:38:0x001f }] */
    @Override // defpackage.y80
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(defpackage.px1 r7, java.io.File r8, defpackage.ji1 r9) {
        /*
            r6 = this;
            java.lang.Object r7 = r7.get()
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            android.graphics.Bitmap$CompressFormat r0 = r6.d(r7, r9)
            int r1 = r7.getWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r7.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "encode: [%dx%d] %s"
            defpackage.vj0.d(r3, r1, r2, r0)
            long r1 = defpackage.v31.b()     // Catch: java.lang.Throwable -> L52
            hi1 r3 = defpackage.wd.b     // Catch: java.lang.Throwable -> L52
            java.lang.Object r3 = r9.c(r3)     // Catch: java.lang.Throwable -> L52
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> L52
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L52
            r4 = 0
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L5d
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L5d
            r8 r8 = r6.a     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            if (r8 == 0) goto L47
            zf r8 = new zf     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            r8 r4 = r6.a     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            r8.<init>(r5, r4)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            r4 = r8
            goto L48
        L42:
            r7 = move-exception
            r4 = r5
            goto L57
        L45:
            r4 = r5
            goto L5d
        L47:
            r4 = r5
        L48:
            r7.compress(r0, r3, r4)     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L5d
            r4.close()     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L5d
            r4.close()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L54
            goto L54
        L52:
            r7 = move-exception
            goto Laf
        L54:
            r8 = 1
            goto L63
        L56:
            r7 = move-exception
        L57:
            if (r4 == 0) goto L5c
            r4.close()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L5c
        L5c:
            throw r7     // Catch: java.lang.Throwable -> L52
        L5d:
            if (r4 == 0) goto L62
            r4.close()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L62
        L62:
            r8 = 0
        L63:
            java.lang.String r3 = "BitmapEncoder"
            r4 = 2
            boolean r3 = android.util.Log.isLoggable(r3, r4)     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto Lab
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52
            r3.<init>()     // Catch: java.lang.Throwable -> L52
            java.lang.String r4 = "Compressed with type: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L52
            r3.append(r0)     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = " of size "
            r3.append(r0)     // Catch: java.lang.Throwable -> L52
            int r0 = defpackage.ck2.h(r7)     // Catch: java.lang.Throwable -> L52
            r3.append(r0)     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = " in "
            r3.append(r0)     // Catch: java.lang.Throwable -> L52
            double r0 = defpackage.v31.a(r1)     // Catch: java.lang.Throwable -> L52
            r3.append(r0)     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = ", options format: "
            r3.append(r0)     // Catch: java.lang.Throwable -> L52
            hi1 r0 = defpackage.wd.c     // Catch: java.lang.Throwable -> L52
            java.lang.Object r9 = r9.c(r0)     // Catch: java.lang.Throwable -> L52
            r3.append(r9)     // Catch: java.lang.Throwable -> L52
            java.lang.String r9 = ", hasAlpha: "
            r3.append(r9)     // Catch: java.lang.Throwable -> L52
            boolean r7 = r7.hasAlpha()     // Catch: java.lang.Throwable -> L52
            r3.append(r7)     // Catch: java.lang.Throwable -> L52
        Lab:
            defpackage.vj0.e()
            return r8
        Laf:
            defpackage.vj0.e()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd.a(px1, java.io.File, ji1):boolean");
    }

    public final Bitmap.CompressFormat d(Bitmap bitmap, ji1 ji1Var) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) ji1Var.c(c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }
}
