package defpackage;

import android.content.Context;
import android.util.Pair;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipInputStream;

/* loaded from: classes.dex */
public class od1 {
    public final nd1 a;
    public final e61 b;

    public od1(nd1 nd1Var, e61 e61Var) {
        this.a = nd1Var;
        this.b = e61Var;
    }

    public final w41 a(Context context, String str, String str2) {
        nd1 nd1Var;
        Pair pairA;
        if (str2 == null || (nd1Var = this.a) == null || (pairA = nd1Var.a(str)) == null) {
            return null;
        }
        vd0 vd0Var = (vd0) pairA.first;
        InputStream inputStream = (InputStream) pairA.second;
        g61 g61VarZ = vd0Var == vd0.ZIP ? g51.z(context, new ZipInputStream(inputStream), str2) : g51.p(inputStream, str2);
        if (g61VarZ.b() != null) {
            return (w41) g61VarZ.b();
        }
        return null;
    }

    public final g61 b(Context context, String str, String str2) throws IOException {
        z31.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                y51 y51VarA = this.b.a(str);
                if (!y51VarA.isSuccessful()) {
                    g61 g61Var = new g61((Throwable) new IllegalArgumentException(y51VarA.error()));
                    try {
                        y51VarA.close();
                    } catch (IOException e) {
                        z31.d("LottieFetchResult close failed ", e);
                    }
                    return g61Var;
                }
                g61 g61VarD = d(context, str, y51VarA.w(), y51VarA.contentType(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(g61VarD.b() != null);
                z31.a(sb.toString());
                try {
                    y51VarA.close();
                } catch (IOException e2) {
                    z31.d("LottieFetchResult close failed ", e2);
                }
                return g61VarD;
            } catch (Exception e3) {
                g61 g61Var2 = new g61((Throwable) e3);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        z31.d("LottieFetchResult close failed ", e4);
                    }
                }
                return g61Var2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    z31.d("LottieFetchResult close failed ", e5);
                }
            }
            throw th;
        }
    }

    public g61 c(Context context, String str, String str2) {
        w41 w41VarA = a(context, str, str2);
        if (w41VarA != null) {
            return new g61(w41VarA);
        }
        z31.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }

    public final g61 d(Context context, String str, InputStream inputStream, String str2, String str3) throws NoSuchAlgorithmException {
        g61 g61VarF;
        vd0 vd0Var;
        nd1 nd1Var;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            z31.a("Handling zip response.");
            vd0 vd0Var2 = vd0.ZIP;
            g61VarF = f(context, str, inputStream, str3);
            vd0Var = vd0Var2;
        } else {
            z31.a("Received json response.");
            vd0Var = vd0.JSON;
            g61VarF = e(str, inputStream, str3);
        }
        if (str3 != null && g61VarF.b() != null && (nd1Var = this.a) != null) {
            nd1Var.f(str, vd0Var);
        }
        return g61VarF;
    }

    public final g61 e(String str, InputStream inputStream, String str2) {
        nd1 nd1Var;
        return (str2 == null || (nd1Var = this.a) == null) ? g51.p(inputStream, null) : g51.p(new FileInputStream(nd1Var.g(str, inputStream, vd0.JSON).getAbsolutePath()), str);
    }

    public final g61 f(Context context, String str, InputStream inputStream, String str2) {
        nd1 nd1Var;
        return (str2 == null || (nd1Var = this.a) == null) ? g51.z(context, new ZipInputStream(inputStream), null) : g51.z(context, new ZipInputStream(new FileInputStream(nd1Var.g(str, inputStream, vd0.ZIP))), str);
    }
}
