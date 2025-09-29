package com.cofbro.qian.update;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import defpackage.n72;
import defpackage.rt0;
import java.io.File;

/* loaded from: classes.dex */
public final class InstallCompleteReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        File filesDir;
        Uri data;
        String path = null;
        if (rt0.a(context != null ? context.getPackageName() : null, (intent == null || (data = intent.getData()) == null) ? null : data.getSchemeSpecificPart())) {
            StringBuilder sb = new StringBuilder();
            if (context != null && (filesDir = context.getFilesDir()) != null) {
                path = filesDir.getPath();
            }
            sb.append(path);
            sb.append(File.separatorChar);
            sb.append(n72.a("M3zVvAXWvpQzf8C8FJ2zgTk=\n", "UgylkXez0vE=\n"));
            new File(sb.toString()).delete();
        }
    }
}
