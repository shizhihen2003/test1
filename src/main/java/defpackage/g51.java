package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.alibaba.idst.nui.FileUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* loaded from: classes.dex */
public abstract class g51 {
    public static final Map a = new HashMap();
    public static final Set b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};

    public static g61 A(Context context, ZipInputStream zipInputStream, String str, boolean z) throws IOException {
        try {
            return B(context, zipInputStream, str);
        } finally {
            if (z) {
                gk2.c(zipInputStream);
            }
        }
    }

    public static g61 B(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            w41 w41Var = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    w41Var = (w41) s(zy0.o(Okio.buffer(Okio.source(zipInputStream))), null, false).b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else if (name.contains(".ttf") || name.contains(".otf")) {
                    String[] strArrSplit2 = name.split("/");
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    File file = new File(context.getCacheDir(), str2);
                    new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        z31.d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                    }
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        z31.c("Failed to delete temp font file " + file.getAbsolutePath() + FileUtil.FILE_EXTENSION_SEPARATOR);
                    }
                    map2.put(str3, typefaceCreateFromFile);
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (w41Var == null) {
                return new g61((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                a61 a61VarJ = j(w41Var, (String) entry.getKey());
                if (a61VarJ != null) {
                    a61VarJ.f(gk2.l((Bitmap) entry.getValue(), a61VarJ.e(), a61VarJ.c()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z = false;
                for (uf0 uf0Var : w41Var.g().values()) {
                    if (uf0Var.a().equals(entry2.getKey())) {
                        uf0Var.e((Typeface) entry2.getValue());
                        z = true;
                    }
                }
                if (!z) {
                    z31.c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator it = w41Var.j().entrySet().iterator();
                while (it.hasNext()) {
                    a61 a61Var = (a61) ((Map.Entry) it.next()).getValue();
                    if (a61Var == null) {
                        return null;
                    }
                    String strB = a61Var.b();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strB.startsWith("data:") && strB.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strB.substring(strB.indexOf(44) + 1), 0);
                            a61Var.f(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException e) {
                            z31.d("data URL did not have correct base64 format.", e);
                            return null;
                        }
                    }
                }
            }
            if (str != null) {
                x41.b().c(str, w41Var);
            }
            return new g61(w41Var);
        } catch (IOException e2) {
            return new g61((Throwable) e2);
        }
    }

    public static boolean C(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static Boolean D(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b2 : c) {
                if (bufferedSourcePeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            z31.b("Failed to check zip file header", e);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    public static /* synthetic */ g61 E(w41 w41Var) {
        return new g61(w41Var);
    }

    public static /* synthetic */ void F(String str, AtomicBoolean atomicBoolean, w41 w41Var) {
        Map map = a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            M(true);
        }
    }

    public static /* synthetic */ void G(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map map = a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            M(true);
        }
    }

    public static /* synthetic */ g61 K(WeakReference weakReference, Context context, int i, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return w(context, i, str);
    }

    public static /* synthetic */ g61 L(Context context, String str, String str2) {
        g61 g61VarC = p01.h(context).c(context, str, str2);
        if (str2 != null && g61VarC.b() != null) {
            x41.b().c(str2, (w41) g61VarC.b());
        }
        return g61VarC;
    }

    public static void M(boolean z) {
        ArrayList arrayList = new ArrayList(b);
        if (arrayList.size() <= 0) {
            return;
        }
        df2.a(arrayList.get(0));
        throw null;
    }

    public static String N(Context context, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(C(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static i61 i(final String str, Callable callable, Runnable runnable) {
        final w41 w41VarA = str == null ? null : x41.b().a(str);
        i61 i61Var = w41VarA != null ? new i61(new Callable() { // from class: b51
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g51.E(w41VarA);
            }
        }) : null;
        if (str != null) {
            Map map = a;
            if (map.containsKey(str)) {
                i61Var = (i61) map.get(str);
            }
        }
        if (i61Var != null) {
            if (runnable != null) {
                runnable.run();
            }
            return i61Var;
        }
        i61 i61Var2 = new i61(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            i61Var2.d(new b61() { // from class: c51
                @Override // defpackage.b61
                public final void a(Object obj) {
                    g51.F(str, atomicBoolean, (w41) obj);
                }
            });
            i61Var2.c(new b61() { // from class: d51
                @Override // defpackage.b61
                public final void a(Object obj) {
                    g51.G(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map map2 = a;
                map2.put(str, i61Var2);
                if (map2.size() == 1) {
                    M(false);
                }
            }
        }
        return i61Var2;
    }

    public static a61 j(w41 w41Var, String str) {
        for (a61 a61Var : w41Var.j().values()) {
            if (a61Var.b().equals(str)) {
                return a61Var;
            }
        }
        return null;
    }

    public static i61 k(Context context, String str) {
        return l(context, str, "asset_" + str);
    }

    public static i61 l(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return i(str2, new Callable() { // from class: e51
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g51.n(applicationContext, str, str2);
            }
        }, null);
    }

    public static g61 m(Context context, String str) {
        return n(context, str, "asset_" + str);
    }

    public static g61 n(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return p(context.getAssets().open(str), str2);
            }
            return z(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new g61((Throwable) e);
        }
    }

    public static i61 o(final InputStream inputStream, final String str) {
        return i(str, new Callable() { // from class: z41
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g51.p(inputStream, str);
            }
        }, new Runnable() { // from class: a51
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                gk2.c(inputStream);
            }
        });
    }

    public static g61 p(InputStream inputStream, String str) {
        return q(inputStream, str, true);
    }

    public static g61 q(InputStream inputStream, String str, boolean z) throws IOException {
        try {
            return r(zy0.o(Okio.buffer(Okio.source(inputStream))), str);
        } finally {
            if (z) {
                gk2.c(inputStream);
            }
        }
    }

    public static g61 r(zy0 zy0Var, String str) {
        return s(zy0Var, str, true);
    }

    public static g61 s(zy0 zy0Var, String str, boolean z) throws IOException {
        try {
            try {
                w41 w41VarA = h51.a(zy0Var);
                if (str != null) {
                    x41.b().c(str, w41VarA);
                }
                g61 g61Var = new g61(w41VarA);
                if (z) {
                    gk2.c(zy0Var);
                }
                return g61Var;
            } catch (Exception e) {
                g61 g61Var2 = new g61((Throwable) e);
                if (z) {
                    gk2.c(zy0Var);
                }
                return g61Var2;
            }
        } catch (Throwable th) {
            if (z) {
                gk2.c(zy0Var);
            }
            throw th;
        }
    }

    public static i61 t(Context context, int i) {
        return u(context, i, N(context, i));
    }

    public static i61 u(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return i(str, new Callable() { // from class: f51
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g51.K(weakReference, applicationContext, i, str);
            }
        }, null);
    }

    public static g61 v(Context context, int i) {
        return w(context, i, N(context, i));
    }

    public static g61 w(Context context, int i, String str) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            return D(bufferedSourceBuffer).booleanValue() ? z(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str) : p(bufferedSourceBuffer.inputStream(), str);
        } catch (Resources.NotFoundException e) {
            return new g61((Throwable) e);
        }
    }

    public static i61 x(Context context, String str) {
        return y(context, str, "url_" + str);
    }

    public static i61 y(final Context context, final String str, final String str2) {
        return i(str2, new Callable() { // from class: y41
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g51.L(context, str, str2);
            }
        }, null);
    }

    public static g61 z(Context context, ZipInputStream zipInputStream, String str) {
        return A(context, zipInputStream, str, true);
    }
}
