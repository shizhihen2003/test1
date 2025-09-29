package defpackage;

import android.content.Context;
import android.util.Log;
import com.alibaba.idst.nui.FileUtil;
import defpackage.yr1;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes2.dex */
public class zr1 {
    public final Set a;
    public final yr1.b b;
    public final yr1.a c;
    public boolean d;
    public boolean e;

    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(Context context, String str, String str2, yr1.c cVar) {
            this.a = context;
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                r5 = this;
                r0 = 0
                zr1 r1 = defpackage.zr1.this     // Catch: defpackage.ob1 -> Ld java.lang.UnsatisfiedLinkError -> Le
                android.content.Context r2 = r5.a     // Catch: defpackage.ob1 -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r3 = r5.b     // Catch: defpackage.ob1 -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r4 = r5.c     // Catch: defpackage.ob1 -> Ld java.lang.UnsatisfiedLinkError -> Le
                defpackage.zr1.a(r1, r2, r3, r4)     // Catch: defpackage.ob1 -> Ld java.lang.UnsatisfiedLinkError -> Le
                throw r0
            Ld:
                throw r0
            Le:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: zr1.a.run():void");
        }
    }

    public class b implements FilenameFilter {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.a);
        }
    }

    public zr1() {
        this(new ab2(), new k6());
    }

    public void b(Context context, String str, String str2) {
        File fileC = c(context);
        File fileD = d(context, str, str2);
        File[] fileArrListFiles = fileC.listFiles(new b(this.b.a(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.d || !file.getAbsolutePath().equals(fileD.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public File c(Context context) {
        return context.getDir("lib", 0);
    }

    public File d(Context context, String str, String str2) {
        String strA = this.b.a(str);
        if (cd2.a(str2)) {
            return new File(c(context), strA);
        }
        return new File(c(context), strA + FileUtil.FILE_EXTENSION_SEPARATOR + str2);
    }

    public void e(Context context, String str) {
        f(context, str, null, null);
    }

    public void f(Context context, String str, String str2, yr1.c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (cd2.a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        i("Beginning load of %s...", str);
        if (cVar == null) {
            g(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, cVar)).start();
        }
    }

    public final void g(Context context, String str, String str2) throws Throwable {
        if (this.a.contains(str) && !this.d) {
            i("%s already loaded previously!", str);
            return;
        }
        try {
            this.b.loadLibrary(str);
            this.a.add(str);
            i("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            i("Loading the library normally failed: %s", Log.getStackTraceString(e));
            i("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileD = d(context, str, str2);
            if (!fileD.exists() || this.d) {
                if (this.d) {
                    i("Forcing a re-link of %s (%s)...", str, str2);
                }
                b(context, str, str2);
                this.c.a(context, this.b.c(), this.b.a(str), fileD, this);
            }
            try {
                if (this.e) {
                    w70 w70Var = null;
                    try {
                        w70 w70Var2 = new w70(fileD);
                        try {
                            List listD = w70Var2.d();
                            w70Var2.close();
                            Iterator it = listD.iterator();
                            while (it.hasNext()) {
                                e(context, this.b.b((String) it.next()));
                            }
                        } catch (Throwable th) {
                            th = th;
                            w70Var = w70Var2;
                            w70Var.close();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (IOException unused) {
            }
            this.b.d(fileD.getAbsolutePath());
            this.a.add(str);
            i("%s (%s) was re-linked!", str, str2);
        }
    }

    public void h(String str) {
    }

    public void i(String str, Object... objArr) {
        h(String.format(Locale.US, str, objArr));
    }

    public zr1(yr1.b bVar, yr1.a aVar) {
        this.a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.b = bVar;
        this.c = aVar;
    }
}
