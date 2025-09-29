package com.luck.picture.lib.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$string;
import defpackage.f12;
import defpackage.i12;
import defpackage.jr1;
import defpackage.k02;
import defpackage.kr1;
import defpackage.ye1;

/* loaded from: classes2.dex */
public class ForegroundService extends Service {
    public static final String a = "com.luck.picture.lib." + ForegroundService.class.getName();
    public static boolean b = false;

    public static void c(Context context, boolean z) {
        try {
            if (!b && z) {
                Intent intent = new Intent(context, (Class<?>) ForegroundService.class);
                if (k02.d()) {
                    context.startForegroundService(intent);
                } else {
                    context.startService(intent);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void d(Context context) {
        try {
            if (b) {
                context.stopService(new Intent(context, (Class<?>) ForegroundService.class));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final Notification a() {
        int i = k02.a() ? 4 : 0;
        if (k02.d()) {
            kr1.a();
            NotificationChannel notificationChannelA = jr1.a(a, "com.luck.picture.lib", i);
            notificationChannelA.setLightColor(-16776961);
            notificationChannelA.canBypassDnd();
            notificationChannelA.setBypassDnd(true);
            notificationChannelA.setLockscreenVisibility(0);
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannelA);
        }
        return new ye1(this, a).t(R$drawable.ps_ic_trans_1px).j(b()).i(getString(i12.c().d().a == f12.b() ? R$string.ps_use_sound : R$string.ps_use_camera)).q(true).a();
    }

    public final String b() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).applicationInfo.loadLabel(getPackageManager()).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        startForeground(1, a());
    }

    @Override // android.app.Service
    public void onDestroy() {
        b = false;
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        b = true;
        return super.onStartCommand(intent, i, i2);
    }
}
