package defpackage;

import android.text.TextUtils;
import cn.leancloud.LCStatus;
import com.alibaba.idst.nui.FileUtil;
import com.facebook.common.util.UriUtil;

/* loaded from: classes2.dex */
public abstract class ol1 {
    public static String a(String str) {
        try {
            return str.substring(str.lastIndexOf("/")).replace("/", FileUtil.FILE_EXTENSION_SEPARATOR);
        } catch (Exception e) {
            e.printStackTrace();
            return ".jpg";
        }
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        if (str.startsWith("video")) {
            return 2;
        }
        return str.startsWith("audio") ? 3 : 1;
    }

    public static String c(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf("/");
            return iLastIndexOf != -1 ? str.substring(iLastIndexOf + 1) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    public static boolean e(String str) {
        return str != null && str.startsWith("audio");
    }

    public static boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(p()) || str.startsWith(u()) || str.startsWith(t());
    }

    public static boolean g(String str) {
        return str != null && (str.equals("image/gif") || str.equals("image/GIF"));
    }

    public static boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(UriUtil.HTTP_SCHEME) || str.startsWith(UriUtil.HTTPS_SCHEME);
    }

    public static boolean i(String str) {
        return str != null && str.startsWith(LCStatus.ATTR_IMAGE);
    }

    public static boolean j(String str) {
        return str != null && str.startsWith("video");
    }

    public static boolean k(String str) {
        return str != null && str.equalsIgnoreCase("image/webp");
    }

    public static boolean l(String str, String str2) {
        return TextUtils.isEmpty(str) || b(str) == b(str2);
    }

    public static boolean m(String str) {
        return str.toLowerCase().endsWith(".amr") || str.toLowerCase().endsWith(".mp3");
    }

    public static boolean n(String str) {
        return str.toLowerCase().endsWith(".gif");
    }

    public static boolean o(String str) {
        return str.toLowerCase().endsWith(".mp4");
    }

    public static String p() {
        return "image/bmp";
    }

    public static String q() {
        return "image/gif";
    }

    public static String r() {
        return "image/jpeg";
    }

    public static String s() {
        return "image/webp";
    }

    public static String t() {
        return "image/vnd.wap.wbmp";
    }

    public static String u() {
        return "image/x-ms-bmp";
    }
}
