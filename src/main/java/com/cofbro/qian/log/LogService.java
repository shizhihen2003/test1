package com.cofbro.qian.log;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.ee0;
import defpackage.n72;
import defpackage.rt0;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class LogService extends Service {
    public Timer a;
    public String b;
    public final int c = 2;

    public static final class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ee0.a.a(2, LogService.this.a());
        }
    }

    public final String a() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        rt0.v(n72.a("ZAQkePI71ndpHys=\n", "CGtDPptXsyc=\n"));
        return null;
    }

    public final Timer b() {
        Timer timer = this.a;
        if (timer != null) {
            return timer;
        }
        rt0.v(n72.a("aFzVaIM=\n", "HDW4DfHBLcI=\n"));
        return null;
    }

    public final void c(String str) {
        rt0.f(str, n72.a("GYVuRK7vOQ==\n", "JfYLMIPQByM=\n"));
        this.b = str;
    }

    public final void d(Timer timer) {
        rt0.f(timer, n72.a("6G/v8uZVEg==\n", "1ByKhstqLLM=\n"));
        this.a = timer;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        d(new Timer());
        c(ee0.a.h(this));
        b().schedule(new a(), 0L, 3000L);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ee0.a.a(2, a());
        return super.onStartCommand(intent, i, i2);
    }
}
