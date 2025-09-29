package com.liulishuo.filedownloader.services;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.cn0;
import defpackage.dd0;
import defpackage.gd0;
import defpackage.kb0;
import defpackage.kd0;
import defpackage.lb0;
import defpackage.td0;
import java.lang.ref.WeakReference;

@SuppressLint({"Registered"})
/* loaded from: classes2.dex */
public class FileDownloadService extends Service {
    public cn0 a;

    public static class SeparateProcessService extends FileDownloadService {
    }

    public static class SharedMainProcessService extends FileDownloadService {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a.r(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        dd0.b(this);
        try {
            td0.O(kd0.a().a);
            td0.P(kd0.a().b);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        gd0 gd0Var = new gd0();
        if (kd0.a().d) {
            this.a = new lb0(new WeakReference(this), gd0Var);
        } else {
            this.a = new kb0(new WeakReference(this), gd0Var);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.a.a();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.a.u(intent, i, i2);
        return 1;
    }
}
