package com.hyphenate.push.platform.b;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.hyphenate.chat.EMChatService;
import com.hyphenate.chat.EMJobService;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushType;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.Utils;

/* loaded from: classes2.dex */
public class a extends com.hyphenate.push.platform.a {
    private static final String a = "EMNormalPush";
    private static final int b = 11;
    private static final int c = 60000;

    public static void c(Context context) {
        EMLog.e(a, "startChatService");
        try {
            context.startService(new Intent(context, (Class<?>) EMChatService.class));
        } catch (Exception e) {
            EMLog.e(a, e.getMessage());
        }
    }

    public static void d(Context context) {
        EMLog.e(a, "stopChatService");
        try {
            context.stopService(new Intent(context, (Class<?>) EMChatService.class));
        } catch (Exception e) {
            EMLog.e(a, e.getMessage());
        }
    }

    @TargetApi(21)
    public static void e(Context context) {
        EMLog.e(a, "scheduleJob");
        String str = Build.MANUFACTURER;
        if (!str.toUpperCase().equals("OPPO")) {
            str.toUpperCase().equals("VIVO");
        }
        try {
            context.startService(new Intent(context, (Class<?>) EMJobService.class));
            JobInfo.Builder builder = new JobInfo.Builder(11, new ComponentName(context, (Class<?>) EMJobService.class));
            builder.setPeriodic(60000L);
            builder.setRequiredNetworkType(1);
            builder.setPersisted(true);
            ((JobScheduler) context.getSystemService("jobscheduler")).schedule(builder.build());
        } catch (Exception e) {
            EMLog.e(a, e.getMessage());
        }
    }

    @TargetApi(21)
    public static void f(Context context) {
        EMLog.e(a, "cancelJob");
        if (Utils.isSdk21()) {
            String str = Build.MANUFACTURER;
            if (!str.toUpperCase().equals("OPPO")) {
                str.toUpperCase().equals("VIVO");
            }
            try {
                ((JobScheduler) context.getSystemService("jobscheduler")).cancel(11);
                context.stopService(new Intent(context, (Class<?>) EMJobService.class));
            } catch (Exception e) {
                EMLog.e(a, e.getMessage());
            }
        }
    }

    @Override // com.hyphenate.push.platform.a
    public String a(EMPushConfig eMPushConfig) {
        return null;
    }

    @Override // com.hyphenate.push.platform.a
    public EMPushType b() {
        return EMPushType.NORMAL;
    }

    @Override // com.hyphenate.push.platform.a
    public void b(Context context) {
        d(context);
        f(context);
    }

    @Override // com.hyphenate.push.platform.a
    public void b(Context context, EMPushConfig eMPushConfig) {
        c(context);
        e(context);
    }
}
