package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import com.alibaba.idst.nui.Constants;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes2.dex */
public abstract class td0 {
    public static int a = 65536;
    public static long b = 2000;
    public static Boolean c;
    public static final Pattern d = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
    public static final Pattern e = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");

    public static String A(String str) {
        return "FileDownloader-" + str;
    }

    public static boolean B(int i, yc0 yc0Var) {
        if (i == 206 || i == 1) {
            return true;
        }
        return "bytes".equals(yc0Var.f("Accept-Ranges"));
    }

    public static boolean C(int i, FileDownloadModel fileDownloadModel) {
        return D(i, fileDownloadModel, null);
    }

    public static boolean D(int i, FileDownloadModel fileDownloadModel, Boolean bool) {
        if (fileDownloadModel == null) {
            if (fd0.a) {
                fd0.a(td0.class, "can't continue %d model == null", Integer.valueOf(i));
            }
            return false;
        }
        if (fileDownloadModel.k() != null) {
            return E(i, fileDownloadModel, fileDownloadModel.k(), bool);
        }
        if (fd0.a) {
            fd0.a(td0.class, "can't continue %d temp path == null", Integer.valueOf(i));
        }
        return false;
    }

    public static boolean E(int i, FileDownloadModel fileDownloadModel, String str, Boolean bool) {
        if (str != null) {
            File file = new File(str);
            boolean zExists = file.exists();
            boolean zIsDirectory = file.isDirectory();
            if (zExists && !zIsDirectory) {
                long length = file.length();
                long jH = fileDownloadModel.h();
                if (fileDownloadModel.b() > 1 || jH != 0) {
                    long jL = fileDownloadModel.l();
                    if (length < jH || (jL != -1 && (length > jL || jH >= jL))) {
                        if (fd0.a) {
                            fd0.a(td0.class, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", Integer.valueOf(i), Long.valueOf(length), Long.valueOf(jH), Long.valueOf(jL));
                        }
                    } else {
                        if (bool == null || bool.booleanValue() || jL != length) {
                            return true;
                        }
                        if (fd0.a) {
                            fd0.a(td0.class, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", Integer.valueOf(i));
                        }
                    }
                } else if (fd0.a) {
                    fd0.a(td0.class, "can't continue %d the downloaded-record is zero.", Integer.valueOf(i));
                }
            } else if (fd0.a) {
                fd0.a(td0.class, "can't continue %d file not suit, exists[%B], directory[%B]", Integer.valueOf(i), Boolean.valueOf(zExists), Boolean.valueOf(zIsDirectory));
            }
        } else if (fd0.a) {
            fd0.a(td0.class, "can't continue %d path = null", Integer.valueOf(i));
        }
        return false;
    }

    public static boolean F(Context context) {
        boolean zEndsWith;
        Boolean bool = c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!kd0.a().d) {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zEndsWith = false;
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == iMyPid) {
                            zEndsWith = next.processName.endsWith(":filedownloader");
                            break;
                        }
                    }
                } else {
                    fd0.i(td0.class, "The running app process info list from ActivityManager is null or empty, maybe current App is not running.", new Object[0]);
                    return false;
                }
            } else {
                fd0.i(td0.class, "fail to get the activity manager!", new Object[0]);
                return false;
            }
        } else {
            zEndsWith = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zEndsWith);
        c = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean G(String str) {
        return true;
    }

    public static boolean H(long j, long j2) {
        return j > ((long) v()) && j2 > w();
    }

    public static boolean I() {
        ConnectivityManager connectivityManager = (ConnectivityManager) dd0.a().getSystemService("connectivity");
        if (connectivityManager == null) {
            fd0.i(td0.class, "failed to get connectivity manager!", new Object[0]);
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    public static void J(Context context) throws IOException {
        File fileT = t(context);
        try {
            fileT.getParentFile().mkdirs();
            fileT.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static String K(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append(Constants.ModeFullMix);
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException("Huh, MD5 should be supported?", e3);
        }
    }

    public static String L(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            matcher = d.matcher(str);
        } catch (IllegalStateException unused) {
        }
        if (matcher.find()) {
            return matcher.group(1);
        }
        Matcher matcher2 = e.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    public static long M(String str) throws NumberFormatException {
        if (str != null && str.length() != 0) {
            try {
                Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(str);
                if (matcher.find()) {
                    return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                }
            } catch (Exception e2) {
                fd0.c(td0.class, e2, "parse content length from content range error", new Object[0]);
            }
        }
        return -1L;
    }

    public static long N(String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length >= 2) {
            try {
                return Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException unused) {
                fd0.i(td0.class, "parse instance length failed with %s", str);
            }
        }
        return -1L;
    }

    public static void O(int i) throws IllegalAccessException {
        if (!F(dd0.a())) {
            throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
        }
        a = i;
    }

    public static void P(long j) throws IllegalAccessException {
        if (!F(dd0.a())) {
            throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
        }
        b = j;
    }

    public static boolean a(String str) {
        return dd0.a().checkCallingOrSelfPermission(str) == 0;
    }

    public static long b(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static jd0 c(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("found invalid internal destination path, empty");
        }
        if (!G(str)) {
            throw new RuntimeException(n("found invalid internal destination filename %s", str));
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            throw new RuntimeException(n("found invalid internal destination path[%s], & path is directory[%B]", str, Boolean.valueOf(file.isDirectory())));
        }
        if (file.exists() || file.createNewFile()) {
            return yy.i().b(file);
        }
        throw new IOException(n("create new file error  %s", file.getAbsolutePath()));
    }

    public static String d() {
        return n("FileDownloader/%s", "1.7.4");
    }

    public static void e(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void f(String str, String str2) {
        g(str2);
        e(str);
    }

    public static void g(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static long h(int i, yc0 yc0Var) {
        long jB = b(yc0Var.f("Content-Length"));
        String strF = yc0Var.f("Transfer-Encoding");
        if (jB < 0) {
            jB = -1;
            if (strF == null || !strF.equals("chunked")) {
                if (!kd0.a().c) {
                    throw new cd0("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
                }
                if (fd0.a) {
                    fd0.a(td0.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", Integer.valueOf(i));
                }
            }
        }
        return jB;
    }

    public static long i(yc0 yc0Var) throws NumberFormatException {
        long jM = M(s(yc0Var));
        if (jM < 0) {
            return -1L;
        }
        return jM;
    }

    public static String j(int i, yc0 yc0Var) {
        if (yc0Var == null) {
            throw new RuntimeException("connection is null when findEtag");
        }
        String strF = yc0Var.f("Etag");
        if (fd0.a) {
            fd0.a(td0.class, "etag find %s for task(%d)", strF, Integer.valueOf(i));
        }
        return strF;
    }

    public static String k(yc0 yc0Var, String str) throws md0 {
        String strL = L(yc0Var.f("Content-Disposition"));
        if (TextUtils.isEmpty(strL)) {
            return o(str);
        }
        if (strL.contains("../")) {
            throw new md0(n("The filename [%s] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability", strL));
        }
        return strL;
    }

    public static long l(yc0 yc0Var) {
        long jM = m(yc0Var);
        if (jM < 0) {
            fd0.i(td0.class, "don't get instance length fromContent-Range header", new Object[0]);
            jM = -1;
        }
        if (jM == 0 && kd0.a().h) {
            return -1L;
        }
        return jM;
    }

    public static long m(yc0 yc0Var) {
        return N(s(yc0Var));
    }

    public static String n(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static String o(String str) {
        return K(str);
    }

    public static String p(String str, String str2) {
        if (str2 == null) {
            throw new IllegalStateException("can't generate real path, the file name is null");
        }
        if (str != null) {
            return n("%s%s%s", str, File.separator, str2);
        }
        throw new IllegalStateException("can't generate real path, the directory is null");
    }

    public static int q(String str, String str2) {
        return yy.i().h().a(str, str2, false);
    }

    public static int r(String str, String str2, boolean z) {
        return yy.i().h().a(str, str2, z);
    }

    public static String s(yc0 yc0Var) {
        return yc0Var.f("Content-Range");
    }

    public static File t(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + File.separator + "filedownloader", ".old_file_converted");
    }

    public static long u(String str) {
        return new StatFs(str).getAvailableBytes();
    }

    public static int v() {
        return a;
    }

    public static long w() {
        return b;
    }

    public static String x(String str) {
        int length = str.length();
        char c2 = File.separatorChar;
        int i = (c2 == '\\' && length > 2 && str.charAt(1) == ':') ? 2 : 0;
        int iLastIndexOf = str.lastIndexOf(c2);
        int i2 = (iLastIndexOf != -1 || i <= 0) ? iLastIndexOf : 2;
        if (i2 == -1 || str.charAt(length - 1) == c2) {
            return null;
        }
        return (str.indexOf(c2) == i2 && str.charAt(i) == c2) ? str.substring(0, i2 + 1) : str.substring(0, i2);
    }

    public static String y(String str, boolean z, String str2) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return p(str, str2);
    }

    public static String z(String str) {
        return n("%s.temp", str);
    }
}
