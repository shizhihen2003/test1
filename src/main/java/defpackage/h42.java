package defpackage;

import android.content.Intent;
import android.net.Uri;

/* loaded from: classes2.dex */
public abstract class h42 {
    public static String a(Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra("output");
        return uri == null ? "" : ce0.i(uri.toString()) ? uri.toString() : uri.getPath();
    }

    public static void b(Intent intent, Uri uri) {
        intent.putExtra("output", uri);
    }
}
