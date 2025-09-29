package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import cn.leancloud.LCStatus;
import defpackage.zl1;
import java.io.File;
import java.io.FileInputStream;
import java.net.URL;

/* loaded from: classes2.dex */
public abstract class q50 {

    public class a extends zl1.e {
        public final /* synthetic */ String f;
        public final /* synthetic */ Context g;
        public final /* synthetic */ String i;
        public final /* synthetic */ pg1 j;

        public a(String str, Context context, String str2, pg1 pg1Var) {
            this.f = str;
            this.g = context;
            this.i = str2;
            this.j = pg1Var;
        }

        @Override // zl1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public String d() {
            Uri uriInsert;
            try {
                ContentValues contentValues = new ContentValues();
                String strG = lk2.g(Long.valueOf(System.currentTimeMillis()));
                if (ol1.e(this.f)) {
                    contentValues.put("_display_name", qz.c("AUD_"));
                    contentValues.put("mime_type", (TextUtils.isEmpty(this.f) || this.f.startsWith("video") || this.f.startsWith(LCStatus.ATTR_IMAGE)) ? "audio/mpeg" : this.f);
                    if (k02.f()) {
                        contentValues.put("datetaken", strG);
                        contentValues.put("relative_path", Environment.DIRECTORY_MUSIC);
                    } else {
                        contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : new File(wc0.b(this.g, 3))).getAbsolutePath() + File.separator + qz.c("AUD_") + ".amr");
                    }
                    uriInsert = this.g.getContentResolver().insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
                } else if (ol1.j(this.f)) {
                    contentValues.put("_display_name", qz.c("VID_"));
                    contentValues.put("mime_type", (TextUtils.isEmpty(this.f) || this.f.startsWith("audio") || this.f.startsWith(LCStatus.ATTR_IMAGE)) ? "video/mp4" : this.f);
                    if (k02.f()) {
                        contentValues.put("datetaken", strG);
                        contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
                    } else {
                        contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) : new File(wc0.b(this.g, 2))).getAbsolutePath() + File.separator + qz.c("VID_") + ".mp4");
                    }
                    uriInsert = this.g.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                } else {
                    contentValues.put("_display_name", qz.c("IMG_"));
                    contentValues.put("mime_type", (TextUtils.isEmpty(this.f) || this.f.startsWith("audio") || this.f.startsWith("video")) ? "image/jpeg" : this.f);
                    if (k02.f()) {
                        contentValues.put("datetaken", strG);
                        contentValues.put("relative_path", "DCIM/Camera");
                    } else if (ol1.g(this.f) || ol1.n(this.i)) {
                        contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) : new File(wc0.b(this.g, 1))).getAbsolutePath() + File.separator + qz.c("IMG_") + ".gif");
                    }
                    uriInsert = this.g.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                }
                if (uriInsert == null) {
                    return null;
                }
                if (il1.r(ol1.h(this.i) ? new URL(this.i).openStream() : ol1.d(this.i) ? gl1.a(this.g, Uri.parse(this.i)) : new FileInputStream(this.i), gl1.b(this.g, uriInsert))) {
                    return il1.i(this.g, uriInsert);
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // zl1.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(String str) {
            zl1.d(this);
            pg1 pg1Var = this.j;
            if (pg1Var != null) {
                pg1Var.a(str);
            }
        }
    }

    public static void a(Context context, String str, String str2, pg1 pg1Var) {
        zl1.h(new a(str2, context, str, pg1Var));
    }
}
