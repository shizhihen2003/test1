package defpackage;

import android.util.Log;
import defpackage.c40;
import defpackage.h40;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public class j40 implements c40 {
    public final File b;
    public final long c;
    public h40 e;
    public final f40 d = new f40();
    public final pz1 a = new pz1();

    public j40(File file, long j) {
        this.b = file;
        this.c = j;
    }

    public static c40 c(File file, long j) {
        return new j40(file, j);
    }

    @Override // defpackage.c40
    public File a(oz0 oz0Var) {
        String strB = this.a.b(oz0Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Get: Obtained: ");
            sb.append(strB);
            sb.append(" for for Key: ");
            sb.append(oz0Var);
        }
        try {
            h40.e eVarS = d().s(strB);
            if (eVarS != null) {
                return eVarS.a(0);
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // defpackage.c40
    public void b(oz0 oz0Var, c40.b bVar) {
        h40 h40VarD;
        String strB = this.a.b(oz0Var);
        this.d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Put: Obtained: ");
                sb.append(strB);
                sb.append(" for for Key: ");
                sb.append(oz0Var);
            }
            try {
                h40VarD = d();
            } catch (IOException unused) {
            }
            if (h40VarD.s(strB) != null) {
                return;
            }
            h40.c cVarP = h40VarD.p(strB);
            if (cVarP == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + strB);
            }
            try {
                if (bVar.a(cVarP.f(0))) {
                    cVarP.e();
                }
                cVarP.b();
            } catch (Throwable th) {
                cVarP.b();
                throw th;
            }
        } finally {
            this.d.b(strB);
        }
    }

    public final synchronized h40 d() {
        try {
            if (this.e == null) {
                this.e = h40.u(this.b, 1, 1, this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }
}
