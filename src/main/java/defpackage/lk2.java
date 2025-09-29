package defpackage;

import com.alibaba.idst.nui.FileUtil;

/* loaded from: classes2.dex */
public abstract class lk2 {
    public static double a(Object obj) {
        return b(obj, 0);
    }

    public static double b(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        try {
            return Double.parseDouble(obj.toString().trim());
        } catch (Exception unused) {
            return i;
        }
    }

    public static int c(Object obj) {
        return d(obj, 0);
    }

    public static int d(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        try {
            String strTrim = obj.toString().trim();
            return strTrim.contains(FileUtil.FILE_EXTENSION_SEPARATOR) ? Integer.parseInt(strTrim.substring(0, strTrim.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR))) : Integer.parseInt(strTrim);
        } catch (Exception unused) {
            return i;
        }
    }

    public static long e(Object obj) {
        return f(obj, 0L);
    }

    public static long f(Object obj, long j) {
        if (obj == null) {
            return j;
        }
        try {
            String strTrim = obj.toString().trim();
            return strTrim.contains(FileUtil.FILE_EXTENSION_SEPARATOR) ? Long.parseLong(strTrim.substring(0, strTrim.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR))) : Long.parseLong(strTrim);
        } catch (Exception unused) {
            return j;
        }
    }

    public static String g(Object obj) {
        try {
            return obj.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
