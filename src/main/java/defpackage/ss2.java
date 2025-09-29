package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.List;

/* loaded from: classes.dex */
public final class ss2 {
    public final a[] a;
    public final int b;
    public final int c;
    public final a[] d;
    public boolean e;
    public long f;
    public es2 g;
    public Paint h = null;
    public Path i = null;

    public class a {
        public Bitmap a = null;
        public String b = "";
        public boolean c = false;
        public long d = 0;
        public int e = -1;
        public long f = 0;
        public List g = null;

        public a() {
        }
    }

    public ss2(int i, int i2, boolean z, long j, es2 es2Var) {
        this.b = i;
        this.c = i2;
        this.g = es2Var;
        this.e = z;
        this.f = j * 1000000;
        if (i > 0) {
            this.a = new a[i];
            this.d = new a[i2];
        } else {
            this.a = null;
            this.d = null;
        }
    }

    public static long e() {
        return System.nanoTime();
    }

    public final int a(String str) {
        String str2;
        if (str != null && !str.equals("")) {
            for (int i = 0; i < this.b; i++) {
                a aVar = this.a[i];
                if (aVar != null && (str2 = aVar.b) != null && str2.equals(str)) {
                    if (!this.a[i].c) {
                        return -1;
                    }
                    if (this.e) {
                        long jE = e();
                        a aVar2 = this.a[i];
                        if (jE - aVar2.f > this.f) {
                            aVar2.c = false;
                            return -1;
                        }
                    }
                    a aVar3 = this.a[i];
                    if (aVar3.a == null) {
                        return -1;
                    }
                    aVar3.d = e();
                    return i;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0091 A[Catch: all -> 0x0013, TRY_ENTER, TryCatch #1 {all -> 0x0013, blocks: (B:10:0x000e, B:17:0x001b, B:21:0x0021, B:23:0x0026, B:25:0x002a, B:27:0x0030, B:28:0x003f, B:30:0x0047, B:37:0x0063, B:44:0x0081, B:46:0x0089, B:51:0x0091, B:53:0x009f, B:43:0x007a, B:34:0x0056, B:40:0x006d), top: B:66:0x000e, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized int b(byte[] r5, byte[] r6, boolean r7, java.lang.String r8) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = -1
            if (r5 != 0) goto L8
            if (r6 != 0) goto L8
            monitor-exit(r4)
            return r0
        L8:
            int r1 = r4.g()     // Catch: java.lang.Throwable -> Laa
            if (r1 >= 0) goto L17
            int r1 = r4.f()     // Catch: java.lang.Throwable -> L13
            goto L17
        L13:
            r5 = move-exception
            r0 = r1
            goto Lab
        L17:
            if (r1 >= 0) goto L1b
            monitor-exit(r4)
            return r0
        L1b:
            ss2$a[] r2 = r4.a     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L21
            monitor-exit(r4)
            return r0
        L21:
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L13
            r3 = 0
            if (r2 == 0) goto L3f
            android.graphics.Bitmap r2 = r2.a     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L3f
            boolean r2 = r2.isRecycled()     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L3f
            ss2$a[] r2 = r4.a     // Catch: java.lang.Throwable -> L13
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L13
            android.graphics.Bitmap r2 = r2.a     // Catch: java.lang.Throwable -> L13
            r2.recycle()     // Catch: java.lang.Throwable -> L13
            ss2$a[] r2 = r4.a     // Catch: java.lang.Throwable -> L13
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L13
            r2.a = r3     // Catch: java.lang.Throwable -> L13
        L3f:
            ss2$a[] r2 = r4.a     // Catch: java.lang.Throwable -> L13
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L13
            java.util.List r2 = r2.g     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L50
            r2.clear()     // Catch: java.lang.Throwable -> L13
            ss2$a[] r2 = r4.a     // Catch: java.lang.Throwable -> L13
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L13
            r2.g = r3     // Catch: java.lang.Throwable -> L13
        L50:
            r2 = 0
            r3 = 1
            if (r7 != r3) goto L6b
            if (r5 == 0) goto L6b
            ss2$a[] r6 = r4.a     // Catch: java.lang.Throwable -> L62 java.lang.OutOfMemoryError -> L81
            r6 = r6[r1]     // Catch: java.lang.Throwable -> L62 java.lang.OutOfMemoryError -> L81
            int r7 = r5.length     // Catch: java.lang.Throwable -> L62 java.lang.OutOfMemoryError -> L81
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeByteArray(r5, r2, r7)     // Catch: java.lang.Throwable -> L62 java.lang.OutOfMemoryError -> L81
            r6.a = r5     // Catch: java.lang.Throwable -> L62 java.lang.OutOfMemoryError -> L81
            goto L81
        L62:
            r5 = move-exception
            java.lang.String r6 = "BitmapManager"
            java.lang.String r7 = "setBitmapData"
            defpackage.ut2.j(r5, r6, r7)     // Catch: java.lang.Throwable -> L13
            goto L81
        L6b:
            if (r6 == 0) goto L81
            ss2$a[] r5 = r4.a     // Catch: java.lang.Throwable -> L79 java.lang.OutOfMemoryError -> L81
            r5 = r5[r1]     // Catch: java.lang.Throwable -> L79 java.lang.OutOfMemoryError -> L81
            int r7 = r6.length     // Catch: java.lang.Throwable -> L79 java.lang.OutOfMemoryError -> L81
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeByteArray(r6, r2, r7)     // Catch: java.lang.Throwable -> L79 java.lang.OutOfMemoryError -> L81
            r5.a = r6     // Catch: java.lang.Throwable -> L79 java.lang.OutOfMemoryError -> L81
            goto L81
        L79:
            r5 = move-exception
            java.lang.String r6 = "BitmapManager"
            java.lang.String r7 = "setBitmapData"
            defpackage.ut2.j(r5, r6, r7)     // Catch: java.lang.Throwable -> L13
        L81:
            ss2$a[] r5 = r4.a     // Catch: java.lang.Throwable -> L13
            r5 = r5[r1]     // Catch: java.lang.Throwable -> L13
            android.graphics.Bitmap r6 = r5.a     // Catch: java.lang.Throwable -> L13
            if (r6 != 0) goto L8f
            java.util.List r6 = r5.g     // Catch: java.lang.Throwable -> L13
            if (r6 != 0) goto L8f
            monitor-exit(r4)
            return r0
        L8f:
            if (r5 == 0) goto Lb3
            r5.c = r3     // Catch: java.lang.Throwable -> L13
            r5.b = r8     // Catch: java.lang.Throwable -> L13
            long r6 = e()     // Catch: java.lang.Throwable -> L13
            r5.d = r6     // Catch: java.lang.Throwable -> L13
            boolean r5 = r4.e     // Catch: java.lang.Throwable -> L13
            if (r5 != r3) goto Lb3
            ss2$a[] r5 = r4.a     // Catch: java.lang.Throwable -> L13
            r5 = r5[r1]     // Catch: java.lang.Throwable -> L13
            long r6 = e()     // Catch: java.lang.Throwable -> L13
            r5.f = r6     // Catch: java.lang.Throwable -> L13
            goto Lb3
        Laa:
            r5 = move-exception
        Lab:
            java.lang.String r6 = "BitmapManager"
            java.lang.String r7 = "setBitmapData"
            defpackage.ut2.j(r5, r6, r7)     // Catch: java.lang.Throwable -> Lb5
            r1 = r0
        Lb3:
            monitor-exit(r4)
            return r1
        Lb5:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ss2.b(byte[], byte[], boolean, java.lang.String):int");
    }

    public final Bitmap c(int i) {
        a aVar;
        if (i < 0 || i >= this.b || (aVar = this.a[i]) == null) {
            return null;
        }
        return aVar.a;
    }

    public final void d() {
        for (int i = 0; i < this.b; i++) {
            a aVar = this.a[i];
            if (aVar != null) {
                Bitmap bitmap = aVar.a;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.a[i].a.recycle();
                }
                this.a[i].a = null;
            }
        }
    }

    public final int f() {
        for (int i = 0; i < this.c; i++) {
            this.d[i] = null;
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            a aVar = this.a[i2];
            int i3 = 0;
            while (true) {
                if (i3 >= this.c) {
                    break;
                }
                a[] aVarArr = this.d;
                a aVar2 = aVarArr[i3];
                if (aVar2 == null) {
                    aVarArr[i3] = aVar;
                    break;
                }
                if (aVar2.d > aVar.d) {
                    aVarArr[i3] = aVar;
                    aVar = aVar2;
                }
                i3++;
            }
        }
        int i4 = -1;
        for (int i5 = 0; i5 < this.c; i5++) {
            a aVar3 = this.d[i5];
            if (aVar3 != null) {
                aVar3.c = false;
                if (i4 < 0) {
                    i4 = aVar3.e;
                }
            }
        }
        return i4;
    }

    public final int g() {
        int i = -1;
        for (int i2 = 0; i2 < this.b; i2++) {
            a[] aVarArr = this.a;
            a aVar = aVarArr[i2];
            if (aVar == null) {
                aVarArr[i2] = new a();
                this.a[i2].e = i2;
                return i2;
            }
            if (!aVar.c && i < 0) {
                i = i2;
            }
        }
        return i;
    }
}
