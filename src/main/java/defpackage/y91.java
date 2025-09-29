package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import cn.leancloud.LCStatus;
import com.alibaba.idst.nui.FileUtil;
import java.io.File;

/* loaded from: classes2.dex */
public abstract class y91 {
    public static ContentValues a(String str, String str2) {
        String strG = lk2.g(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR) == -1) {
            contentValues.put("_display_name", qz.c("IMG_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR)), ""));
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith("video")) {
            str2 = "image/jpeg";
        }
        contentValues.put("mime_type", str2);
        if (k02.f()) {
            contentValues.put("datetaken", strG);
            contentValues.put("relative_path", "DCIM/Camera");
        }
        return contentValues;
    }

    public static ContentValues b(String str, String str2) {
        String strG = lk2.g(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR) == -1) {
            contentValues.put("_display_name", qz.c("VID_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR)), ""));
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith(LCStatus.ATTR_IMAGE)) {
            str2 = "video/mp4";
        }
        contentValues.put("mime_type", str2);
        if (k02.f()) {
            contentValues.put("datetaken", strG);
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
        }
        return contentValues;
    }

    public static Uri c(Context context, h12 h12Var) {
        String str;
        if (TextUtils.isEmpty(h12Var.T)) {
            str = "";
        } else if (h12Var.b) {
            str = h12Var.T;
        } else {
            str = System.currentTimeMillis() + "_" + h12Var.T;
        }
        if (k02.f() && TextUtils.isEmpty(h12Var.W)) {
            Uri uriE = e(context, str, h12Var.f);
            h12Var.a0 = uriE != null ? uriE.toString() : "";
            return uriE;
        }
        File fileB = il1.b(context, 1, str, h12Var.d, h12Var.W);
        h12Var.a0 = fileB.getAbsolutePath();
        return il1.q(context, fileB);
    }

    public static Uri d(Context context, h12 h12Var) {
        String str;
        if (TextUtils.isEmpty(h12Var.U)) {
            str = "";
        } else if (h12Var.b) {
            str = h12Var.U;
        } else {
            str = System.currentTimeMillis() + "_" + h12Var.U;
        }
        if (k02.f() && TextUtils.isEmpty(h12Var.W)) {
            Uri uriF = f(context, str, h12Var.g);
            h12Var.a0 = uriF != null ? uriF.toString() : "";
            return uriF;
        }
        File fileB = il1.b(context, 2, str, h12Var.e, h12Var.W);
        h12Var.a0 = fileB.getAbsolutePath();
        return il1.q(context, fileB);
    }

    public static Uri e(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        ContentValues contentValuesA = a(str, str2);
        if (externalStorageState.equals("mounted")) {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValuesA);
        } else {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Images.Media.INTERNAL_CONTENT_URI, contentValuesA);
        }
        return uriArr[0];
    }

    public static Uri f(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        ContentValues contentValuesB = b(str, str2);
        if (externalStorageState.equals("mounted")) {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValuesB);
        } else {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Video.Media.INTERNAL_CONTENT_URI, contentValuesB);
        }
        return uriArr[0];
    }
}
