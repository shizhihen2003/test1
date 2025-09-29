package com.hyphenate.notification.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.hyphenate.util.EMLog;
import defpackage.mf1;

/* loaded from: classes2.dex */
public class EMNotificationCancelReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int intExtra;
        EMLog.d("cancelReceiver", "onReceive");
        if (intent != null && (intExtra = intent.getIntExtra("notifyId", -1)) > -1) {
            mf1.c(context.getApplicationContext()).b(String.valueOf(intExtra), intExtra);
        }
    }
}
