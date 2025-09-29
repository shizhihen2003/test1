package defpackage;

import cn.leancloud.websocket.OKWebSocketClient;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.FileUtil;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.hyphenate.util.HanziToPinyin;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.apache.commons.codec.CharEncoding;

/* loaded from: classes.dex */
public final class bx2 implements Closeable {
    public static final Pattern s = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final Charset t = Charset.forName(CharEncoding.US_ASCII);
    public static final Charset u = Charset.forName("UTF-8");
    public static final ThreadFactory v;
    public static ThreadPoolExecutor w;
    public static final OutputStream x;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public long f;
    public Writer j;
    public int p;
    public long i = 0;
    public int m = OKWebSocketClient.CODE.NORMAL_CLOSE;
    public final LinkedHashMap n = new LinkedHashMap(0, 0.75f, true);
    public long q = 0;
    public final Callable r = new b();
    public final int e = 1;
    public final int g = 1;

    public class a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "disklrucache#" + this.a.getAndIncrement());
        }
    }

    public class b implements Callable {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void call() {
            synchronized (bx2.this) {
                try {
                    if (bx2.this.j == null) {
                        return null;
                    }
                    bx2.this.K();
                    if (bx2.this.I()) {
                        bx2.this.G();
                        bx2.y(bx2.this);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class c extends OutputStream {
        @Override // java.io.OutputStream
        public final void write(int i) {
        }
    }

    public final class d {
        public final f a;
        public final boolean[] b;
        public boolean c;
        public boolean d;

        public class a extends FilterOutputStream {
            public /* synthetic */ a(d dVar, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    d.f(d.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    d.f(d.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    d.f(d.this);
                }
            }

            public a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    d.f(d.this);
                }
            }
        }

        public /* synthetic */ d(bx2 bx2Var, f fVar, byte b) {
            this(fVar);
        }

        public static /* synthetic */ boolean f(d dVar) {
            dVar.c = true;
            return true;
        }

        public final OutputStream b() {
            FileOutputStream fileOutputStream;
            a aVar;
            if (bx2.this.g <= 0) {
                throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + bx2.this.g);
            }
            synchronized (bx2.this) {
                try {
                    if (this.a.d != this) {
                        throw new IllegalStateException();
                    }
                    byte b = 0;
                    if (!this.a.c) {
                        this.b[0] = true;
                    }
                    File fileI = this.a.i(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileI);
                    } catch (FileNotFoundException unused) {
                        bx2.this.a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileI);
                        } catch (FileNotFoundException unused2) {
                            return bx2.x;
                        }
                    }
                    aVar = new a(this, fileOutputStream, b);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        public final void c() {
            if (this.c) {
                bx2.this.g(this, false);
                bx2.this.s(this.a.a);
            } else {
                bx2.this.g(this, true);
            }
            this.d = true;
        }

        public final void e() {
            bx2.this.g(this, false);
        }

        public d(f fVar) {
            this.a = fVar;
            this.b = fVar.c ? null : new boolean[bx2.this.g];
        }
    }

    public final class e implements Closeable {
        public final String a;
        public final long b;
        public final InputStream[] c;
        public final long[] d;

        public /* synthetic */ e(bx2 bx2Var, String str, long j, InputStream[] inputStreamArr, long[] jArr, byte b) {
            this(str, j, inputStreamArr, jArr);
        }

        public final InputStream a() {
            return this.c[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            for (InputStream inputStream : this.c) {
                bx2.i(inputStream);
            }
        }

        public e(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.a = str;
            this.b = j;
            this.c = inputStreamArr;
            this.d = jArr;
        }
    }

    public final class f {
        public final String a;
        public final long[] b;
        public boolean c;
        public d d;
        public long e;

        public /* synthetic */ f(bx2 bx2Var, String str, byte b) {
            this(str);
        }

        public static IOException d(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public static /* synthetic */ void f(f fVar, String[] strArr) throws IOException {
            if (strArr.length != bx2.this.g) {
                throw d(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    fVar.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw d(strArr);
                }
            }
        }

        public static /* synthetic */ boolean g(f fVar) {
            fVar.c = true;
            return true;
        }

        public final File c(int i) {
            return new File(bx2.this.a, this.a + FileUtil.FILE_EXTENSION_SEPARATOR + i);
        }

        public final String e() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final File i(int i) {
            return new File(bx2.this.a, this.a + FileUtil.FILE_EXTENSION_SEPARATOR + i + DefaultDiskStorage.FileType.TEMP);
        }

        public f(String str) {
            this.a = str;
            this.b = new long[bx2.this.g];
        }
    }

    static {
        a aVar = new a();
        v = aVar;
        w = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), aVar);
        x = new c();
    }

    public bx2(File file, long j) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f = j;
    }

    public static void A(String str) {
        if (s.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public static ThreadPoolExecutor C() {
        try {
            ThreadPoolExecutor threadPoolExecutor = w;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                w = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), v);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return w;
    }

    public static bx2 b(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                l(file2, file3, false);
            }
        }
        bx2 bx2Var = new bx2(file, j);
        if (bx2Var.b.exists()) {
            try {
                bx2Var.E();
                bx2Var.F();
                bx2Var.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(bx2Var.b, true), t));
                return bx2Var;
            } catch (Throwable unused) {
                bx2Var.u();
            }
        }
        file.mkdirs();
        bx2 bx2Var2 = new bx2(file, j);
        bx2Var2.G();
        return bx2Var2;
    }

    public static void e() {
        ThreadPoolExecutor threadPoolExecutor = w;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        w.shutdown();
    }

    public static void i(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static void k(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void l(File file, File file2, boolean z) throws IOException {
        if (z) {
            k(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void p(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                p(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }

    public static /* synthetic */ int y(bx2 bx2Var) {
        bx2Var.p = 0;
        return 0;
    }

    public final void E() throws IOException {
        String strA;
        String strSubstring;
        cx2 cx2Var = new cx2(new FileInputStream(this.b), t);
        try {
            String strA2 = cx2Var.a();
            String strA3 = cx2Var.a();
            String strA4 = cx2Var.a();
            String strA5 = cx2Var.a();
            String strA6 = cx2Var.a();
            if (!"libcore.io.DiskLruCache".equals(strA2) || !Constants.ModeFullCloud.equals(strA3) || !Integer.toString(this.e).equals(strA4) || !Integer.toString(this.g).equals(strA5) || !"".equals(strA6)) {
                throw new IOException("unexpected journal header: [" + strA2 + ", " + strA3 + ", " + strA5 + ", " + strA6 + "]");
            }
            byte b2 = 0;
            int i = 0;
            while (true) {
                try {
                    strA = cx2Var.a();
                    int iIndexOf = strA.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(strA));
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strA.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        strSubstring = strA.substring(i2);
                        if (iIndexOf == 6 && strA.startsWith("REMOVE")) {
                            this.n.remove(strSubstring);
                        }
                        i++;
                    } else {
                        strSubstring = strA.substring(i2, iIndexOf2);
                    }
                    f fVar = (f) this.n.get(strSubstring);
                    if (fVar == null) {
                        fVar = new f(this, strSubstring, b2);
                        this.n.put(strSubstring, fVar);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strA.startsWith("CLEAN")) {
                        String[] strArrSplit = strA.substring(iIndexOf2 + 1).split(HanziToPinyin.Token.SEPARATOR);
                        f.g(fVar);
                        fVar.d = null;
                        f.f(fVar, strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strA.startsWith("DIRTY")) {
                        fVar.d = new d(this, fVar, b2);
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strA.startsWith("READ")) {
                        break;
                    }
                    i++;
                } catch (EOFException unused) {
                    this.p = i - this.n.size();
                    i(cx2Var);
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(strA));
        } catch (Throwable th) {
            i(cx2Var);
            throw th;
        }
    }

    public final void F() throws IOException {
        k(this.c);
        Iterator it = this.n.values().iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            int i = 0;
            if (fVar.d == null) {
                while (i < this.g) {
                    this.i += fVar.b[i];
                    i++;
                }
            } else {
                fVar.d = null;
                while (i < this.g) {
                    k(fVar.c(i));
                    k(fVar.i(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final synchronized void G() {
        try {
            Writer writer = this.j;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), t));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter.write(Constants.ModeFullCloud);
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter.write(Integer.toString(this.e));
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter.write(Integer.toString(this.g));
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                for (f fVar : this.n.values()) {
                    if (fVar.d != null) {
                        bufferedWriter.write("DIRTY " + fVar.a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + fVar.a + fVar.e() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.b.exists()) {
                    l(this.b, this.d, true);
                }
                l(this.c, this.b, false);
                this.d.delete();
                this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), t));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean I() {
        int i = this.p;
        return i >= 2000 && i >= this.n.size();
    }

    public final void J() {
        if (this.j == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final void K() {
        while (true) {
            if (this.i <= this.f && this.n.size() <= this.m) {
                return;
            } else {
                s((String) ((Map.Entry) this.n.entrySet().iterator().next()).getKey());
            }
        }
    }

    public final synchronized e a(String str) {
        InputStream inputStream;
        J();
        A(str);
        f fVar = (f) this.n.get(str);
        if (fVar == null) {
            return null;
        }
        if (!fVar.c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.g];
        for (int i = 0; i < this.g; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(fVar.c(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.g && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    i(inputStream);
                }
                return null;
            }
        }
        this.p++;
        this.j.append((CharSequence) ("READ " + str + '\n'));
        if (I()) {
            C().submit(this.r);
        }
        return new e(this, str, fVar.e, inputStreamArr, fVar.b, (byte) 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.j == null) {
                return;
            }
            Iterator it = new ArrayList(this.n.values()).iterator();
            while (it.hasNext()) {
                f fVar = (f) it.next();
                if (fVar.d != null) {
                    fVar.d.e();
                }
            }
            K();
            this.j.close();
            this.j = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0004 A[PHI: r0
      0x0004: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0002, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(int r2) {
        /*
            r1 = this;
            r0 = 10
            if (r2 >= r0) goto L6
        L4:
            r2 = r0
            goto Lb
        L6:
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r2 <= r0) goto Lb
            goto L4
        Lb:
            r1.m = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx2.f(int):void");
    }

    public final synchronized void g(d dVar, boolean z) {
        f fVar = dVar.a;
        if (fVar.d != dVar) {
            throw new IllegalStateException();
        }
        if (z && !fVar.c) {
            for (int i = 0; i < this.g; i++) {
                if (!dVar.b[i]) {
                    dVar.e();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!fVar.i(i).exists()) {
                    dVar.e();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.g; i2++) {
            File fileI = fVar.i(i2);
            if (!z) {
                k(fileI);
            } else if (fileI.exists()) {
                File fileC = fVar.c(i2);
                fileI.renameTo(fileC);
                long j = fVar.b[i2];
                long length = fileC.length();
                fVar.b[i2] = length;
                this.i = (this.i - j) + length;
            }
        }
        this.p++;
        fVar.d = null;
        if (fVar.c || z) {
            f.g(fVar);
            this.j.write("CLEAN " + fVar.a + fVar.e() + '\n');
            if (z) {
                long j2 = this.q;
                this.q = 1 + j2;
                fVar.e = j2;
            }
        } else {
            this.n.remove(fVar.a);
            this.j.write("REMOVE " + fVar.a + '\n');
        }
        this.j.flush();
        if (this.i > this.f || I()) {
            C().submit(this.r);
        }
    }

    public final d m(String str) {
        return t(str);
    }

    public final File n() {
        return this.a;
    }

    public final synchronized void q() {
        J();
        K();
        this.j.flush();
    }

    public final synchronized boolean s(String str) {
        try {
            J();
            A(str);
            f fVar = (f) this.n.get(str);
            if (fVar != null && fVar.d == null) {
                for (int i = 0; i < this.g; i++) {
                    File fileC = fVar.c(i);
                    if (fileC.exists() && !fileC.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileC)));
                    }
                    this.i -= fVar.b[i];
                    fVar.b[i] = 0;
                }
                this.p++;
                this.j.append((CharSequence) ("REMOVE " + str + '\n'));
                this.n.remove(str);
                if (I()) {
                    C().submit(this.r);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized d t(String str) {
        try {
            J();
            A(str);
            f fVar = (f) this.n.get(str);
            byte b2 = 0;
            if (fVar == null) {
                fVar = new f(this, str, b2);
                this.n.put(str, fVar);
            } else if (fVar.d != null) {
                return null;
            }
            d dVar = new d(this, fVar, b2);
            fVar.d = dVar;
            this.j.write("DIRTY " + str + '\n');
            this.j.flush();
            return dVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void u() throws IOException {
        close();
        p(this.a);
    }
}
