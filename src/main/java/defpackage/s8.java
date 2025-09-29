package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class s8 {
    public static s8 d;
    public final HashSet a = new HashSet();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final o61 c = new o61(4194304);

    public static void b(Closeable closeable) throws IOException {
        if (closeable instanceof Closeable) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static s8 d() {
        if (d == null) {
            synchronized (s8.class) {
                try {
                    if (d == null) {
                        d = new s8();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public void a() throws IOException {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            b((yf) this.b.get(str));
            this.b.remove(str);
        }
        this.a.clear();
        this.c.a();
    }

    public byte[] c(int i) {
        return (byte[]) this.c.e(i, byte[].class);
    }

    public InputStream e(ContentResolver contentResolver, Uri uri) {
        try {
            try {
                yf yfVarH = (yf) this.b.get(uri.toString());
                if (yfVarH != null) {
                    yfVarH.reset();
                } else {
                    yfVarH = h(contentResolver, uri);
                }
                return yfVarH;
            } catch (Exception unused) {
                return contentResolver.openInputStream(uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return h(contentResolver, uri);
        }
    }

    public InputStream f(String str) {
        try {
            yf yfVarI = (yf) this.b.get(str);
            if (yfVarI != null) {
                yfVarI.reset();
            } else {
                yfVarI = i(str);
            }
            return yfVarI;
        } catch (Exception unused) {
            return i(str);
        }
    }

    public void g(byte[] bArr) {
        this.c.n(bArr);
    }

    public final yf h(ContentResolver contentResolver, Uri uri) {
        yf yfVar = null;
        try {
            yf yfVar2 = new yf(contentResolver.openInputStream(uri));
            try {
                int iAvailable = yfVar2.available();
                if (iAvailable <= 0) {
                    iAvailable = 8388608;
                }
                yfVar2.mark(iAvailable);
                this.b.put(uri.toString(), yfVar2);
                this.a.add(uri.toString());
                return yfVar2;
            } catch (Exception e) {
                e = e;
                yfVar = yfVar2;
                e.printStackTrace();
                return yfVar;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final yf i(String str) {
        yf yfVar = null;
        try {
            yf yfVar2 = new yf(new FileInputStream(str));
            try {
                int iAvailable = yfVar2.available();
                if (iAvailable <= 0) {
                    iAvailable = 8388608;
                }
                yfVar2.mark(iAvailable);
                this.b.put(str, yfVar2);
                this.a.add(str);
                return yfVar2;
            } catch (Exception e) {
                e = e;
                yfVar = yfVar2;
                e.printStackTrace();
                return yfVar;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
