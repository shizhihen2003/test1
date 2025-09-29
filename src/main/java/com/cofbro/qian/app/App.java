package com.cofbro.qian.app;

import android.app.Activity;
import android.app.Application;
import android.content.IntentFilter;
import android.os.Bundle;
import cn.leancloud.LeanCloud;
import com.cofbro.hymvvmutils.lean.LeanCloudUtils;
import com.cofbro.qian.update.InstallCompleteReceiver;
import defpackage.af2;
import defpackage.br1;
import defpackage.ci1;
import defpackage.eo2;
import defpackage.hh;
import defpackage.n72;
import defpackage.rt0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class App extends Application implements Application.ActivityLifecycleCallbacks {
    public final void a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        InstallCompleteReceiver installCompleteReceiver = new InstallCompleteReceiver();
        IntentFilter intentFilter = new IntentFilter(n72.a("Wyu3AMKKF75TK6cXw5dd8Vkxuh3DzSPReQ6SNei8IdVqCZIx6Kc=\n", "OkXTcq3jc5A=\n"));
        intentFilter.addDataScheme(n72.a("RAS+AutqSQ==\n", "NGXdaYoNLEk=\n"));
        registerReceiver(installCompleteReceiver, intentFilter);
        LeanCloud.initializeSecurely(this, n72.a("A79EXX2J/qsl/nl6TKL+uQnqSBtooYq6beBwa1GPhIs6\n", "QIcKLCvgzPg=\n"), n72.a("/fVhehO+s+H2uXt7Fu2uvbvtdicD6rGgpKxmYgH2+aq74npn\n", "lYEVCmCEnM4=\n"));
        br1.a.a(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        rt0.f(activity, n72.a("SH6T6TAHegU=\n", "KR3ngEZuDnw=\n"));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        rt0.f(activity, n72.a("veBsz2XlGU8=\n", "3IMYphOMbTY=\n"));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        rt0.f(activity, n72.a("NY8K4UoXuJk=\n", "VOx+iDx+zOA=\n"));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        rt0.f(activity, n72.a("aXw8dyFIoj4=\n", "CB9IHlch1kc=\n"));
        hh.a.a().put(n72.a("b2iFbibgYzNyc4w=\n", "Gwf1L0WUCkU=\n"), activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        rt0.f(activity, n72.a("Zy3ruFZEy+M=\n", "Bk6f0SAtv5o=\n"));
        rt0.f(bundle, n72.a("9MV5e7Dfgt4=\n", "m7ANKMS+9rs=\n"));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        rt0.f(activity, n72.a("l+J3px0uAOA=\n", "9oEDzmtHdJk=\n"));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        rt0.f(activity, n72.a("l1LWP9/mHqo=\n", "9jGiVqmPatM=\n"));
    }

    @Override // android.app.Application
    public void onCreate() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        super.onCreate();
        af2.a(this);
        LeanCloudUtils.Companion.init(true);
        hh hhVar = hh.a;
        hhVar.d().put(n72.a("tzdt32R2HJGwOg==\n", "0V4frBApcP4=\n"), n72.a("sAOUji8K\n", "xW344U5ufag=\n"));
        hhVar.c().put(n72.a("ozvDJlfUVAWrJN0=\n", "wkuzSj63NXE=\n"), this);
        a();
        ci1.a(this);
        eo2.e(this);
    }
}
