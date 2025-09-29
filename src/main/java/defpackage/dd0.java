package defpackage;

import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;

/* loaded from: classes2.dex */
public abstract class dd0 {
    public static Context a;

    public interface a {
        int a(int i, String str, String str2, long j);
    }

    public interface b {
        yc0 a(String str);
    }

    public interface c {
        int a(String str, String str2, boolean z);

        int b(int i, String str, String str2, boolean z);
    }

    public interface d {
        jd0 a(File file);

        boolean b();
    }

    public static Context a() {
        return a;
    }

    public static void b(Context context) {
        a = context;
    }

    public static boolean c(int i, long j, String str, String str2, vn0 vn0Var) {
        int iB;
        if (str2 == null || str == null || (iB = vn0Var.b(str, i)) == 0) {
            return false;
        }
        ua1.a().b(com.liulishuo.filedownloader.message.a.b(i, j, new ak1(iB, str, str2)));
        return true;
    }

    public static boolean d(int i, String str, boolean z, boolean z2) {
        if (!z && str != null) {
            File file = new File(str);
            if (file.exists()) {
                ua1.a().b(com.liulishuo.filedownloader.message.a.a(i, file, z2));
                return true;
            }
        }
        return false;
    }

    public static boolean e(int i, FileDownloadModel fileDownloadModel, vn0 vn0Var, boolean z) {
        if (!vn0Var.a(fileDownloadModel)) {
            return false;
        }
        ua1.a().b(com.liulishuo.filedownloader.message.a.c(i, fileDownloadModel.h(), fileDownloadModel.l(), z));
        return true;
    }
}
