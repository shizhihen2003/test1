package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.camera.core.i;
import com.facebook.cache.disk.DefaultDiskStorage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes.dex */
public class ty0 implements ei1 {

    public static abstract class a {
        public static a c(ij1 ij1Var, i.n nVar) {
            return new eb(ij1Var, nVar);
        }

        public abstract i.n a();

        public abstract ij1 b();
    }

    public static Uri b(File file, File file2) throws mp0 {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new mp0(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    public static Uri c(File file, i.n nVar) throws mp0 {
        ContentResolver contentResolverA = nVar.a();
        Objects.requireNonNull(contentResolverA);
        ContentValues contentValues = nVar.b() != null ? new ContentValues(nVar.b()) : new ContentValues();
        k(contentValues, 1);
        Uri uriInsert = contentResolverA.insert(nVar.f(), contentValues);
        if (uriInsert == null) {
            throw new mp0(1, "Failed to insert a MediaStore URI.", null);
        }
        try {
            try {
                f(file, uriInsert, contentResolverA);
                return uriInsert;
            } catch (IOException e) {
                throw new mp0(1, "Failed to write to MediaStore URI: " + uriInsert, e);
            }
        } finally {
            m(uriInsert, contentResolverA, 0);
        }
    }

    public static void d(File file, OutputStream outputStream) throws IOException {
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

    public static Uri e(File file, i.n nVar) throws mp0 {
        if (i(nVar)) {
            return c(file, nVar);
        }
        if (j(nVar)) {
            try {
                OutputStream outputStreamE = nVar.e();
                Objects.requireNonNull(outputStreamE);
                d(file, outputStreamE);
                return null;
            } catch (IOException unused) {
                throw new mp0(1, "Failed to write to OutputStream.", null);
            }
        }
        if (!h(nVar)) {
            throw new mp0(0, "Invalid OutputFileOptions", null);
        }
        File fileC = nVar.c();
        Objects.requireNonNull(fileC);
        return b(file, fileC);
    }

    public static void f(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                d(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static File g(i.n nVar) throws mp0 {
        try {
            File fileC = nVar.c();
            if (fileC == null) {
                return File.createTempFile("CameraX", DefaultDiskStorage.FileType.TEMP);
            }
            return new File(fileC.getParent(), "CameraX" + UUID.randomUUID().toString() + DefaultDiskStorage.FileType.TEMP);
        } catch (IOException e) {
            throw new mp0(1, "Failed to create temp file.", e);
        }
    }

    public static boolean h(i.n nVar) {
        return nVar.c() != null;
    }

    public static boolean i(i.n nVar) {
        return (nVar.f() == null || nVar.a() == null || nVar.b() == null) ? false : true;
    }

    public static boolean j(i.n nVar) {
        return nVar.e() != null;
    }

    public static void k(ContentValues contentValues, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i));
        }
    }

    public static void l(File file, la0 la0Var, i.n nVar, int i) throws Throwable {
        try {
            la0 la0VarH = la0.h(file);
            la0Var.g(la0VarH);
            if (la0VarH.s() == 0 && i != 0) {
                la0VarH.z(i);
            }
            i.k kVarD = nVar.d();
            if (kVarD.b()) {
                la0VarH.l();
            }
            if (kVarD.c()) {
                la0VarH.m();
            }
            if (kVarD.a() != null) {
                la0VarH.b(kVarD.a());
            }
            la0VarH.A();
        } catch (IOException e) {
            throw new mp0(1, "Failed to update Exif data", e);
        }
    }

    public static void m(Uri uri, ContentResolver contentResolver, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            k(contentValues, i);
            contentResolver.update(uri, contentValues, null, null);
        }
    }

    public static void n(File file, byte[] bArr) throws IOException, mp0 {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            throw new mp0(1, "Failed to write to temp file", e);
        }
    }

    @Override // defpackage.ei1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public i.o apply(a aVar) throws Throwable {
        ij1 ij1VarB = aVar.b();
        i.n nVarA = aVar.a();
        File fileG = g(nVarA);
        n(fileG, (byte[]) ij1VarB.c());
        la0 la0VarD = ij1VarB.d();
        Objects.requireNonNull(la0VarD);
        l(fileG, la0VarD, nVarA, ij1VarB.f());
        return new i.o(e(fileG, nVarA));
    }
}
