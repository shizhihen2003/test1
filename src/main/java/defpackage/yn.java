package defpackage;

import android.content.ContentValues;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import cn.leancloud.LCStatus;
import com.alibaba.idst.nui.FileUtil;

/* loaded from: classes2.dex */
public abstract class yn {
    public static ContentValues a(String str, String str2) {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR) == -1) {
            contentValues.put("_display_name", rz.a("IMG_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR)), ""));
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith("video")) {
            str2 = "image/jpeg";
        }
        contentValues.put("mime_type", str2);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("datetaken", strValueOf);
            contentValues.put("relative_path", "DCIM/Camera");
        }
        return contentValues;
    }

    public static ContentValues b(String str, String str2) {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR) == -1) {
            contentValues.put("_display_name", rz.a("VID_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR)), ""));
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith(LCStatus.ATTR_IMAGE)) {
            str2 = "video/mp4";
        }
        contentValues.put("mime_type", str2);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("datetaken", strValueOf);
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
        }
        return contentValues;
    }
}
