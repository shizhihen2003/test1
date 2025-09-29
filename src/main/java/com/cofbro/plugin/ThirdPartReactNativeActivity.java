package com.cofbro.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.KeyEvent;
import cn.leancloud.utils.NotificationCompat;
import com.facebook.react.PackageList;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.ReactPackage;
import com.facebook.react.ReactRootView;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.soloader.SoLoader;
import defpackage.n72;
import defpackage.rt0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ThirdPartReactNativeActivity extends Activity implements DefaultHardwareBackBtnHandler {
    public final int a = 1;
    public ReactRootView b;
    public ReactInstanceManager c;

    @Override // com.facebook.react.modules.core.DefaultHardwareBackBtnHandler
    public void invokeDefaultOnBackPressed() {
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == this.a) {
            Settings.canDrawOverlays(this);
        }
        ReactInstanceManager reactInstanceManager = this.c;
        rt0.c(reactInstanceManager);
        reactInstanceManager.onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        ReactInstanceManager reactInstanceManager = this.c;
        if (reactInstanceManager == null) {
            super.onBackPressed();
        } else {
            rt0.c(reactInstanceManager);
            reactInstanceManager.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!Settings.canDrawOverlays(this)) {
            startActivityForResult(new Intent(n72.a("tSSJ/sj1I+GnL5n4zvIgvPorjvjO8ynhmQujzeDZGICCD7/A5sUYn5EYoMX0zw6Amg==\n", "1ErtjKecR88=\n"), Uri.parse(n72.a("c118UW5X5w0=\n", "AzwfOg8wgjc=\n") + getPackageName())), this.a);
        }
        getWindow().setFlags(NotificationCompat.FLAG_GROUP_SUMMARY, NotificationCompat.FLAG_GROUP_SUMMARY);
        SoLoader.init((Context) this, false);
        this.b = new ReactRootView(this);
        ArrayList<ReactPackage> packages = new PackageList(getApplication()).getPackages();
        rt0.e(packages, n72.a("r/U/nM5mQiuv9TjkgSsHYw==\n", "yJBLzK8FKUo=\n"));
        ReactInstanceManager reactInstanceManagerBuild = ReactInstanceManager.builder().setApplication(getApplication()).setCurrentActivity(this).setBundleAssetName(n72.a("coy3VhlLnpp/kLxaBUudgXWGv1Y=\n", "G+LTM2Fl//Q=\n")).setJSMainModulePath(n72.a("z13lf7s=\n", "pjOBGsN17iU=\n")).addPackages(packages).setUseDeveloperSupport(false).setInitialLifecycleState(LifecycleState.RESUMED).build();
        this.c = reactInstanceManagerBuild;
        ReactRootView reactRootView = this.b;
        if (reactRootView != null) {
            reactRootView.startReactApplication(reactInstanceManagerBuild, n72.a("pb2ZeEd1mlaJsKJrQ1eeaA==\n", "6MTLHSYW7hg=\n"), null);
        }
        setContentView(this.b);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ReactInstanceManager reactInstanceManager = this.c;
        if (reactInstanceManager != null) {
            rt0.c(reactInstanceManager);
            reactInstanceManager.onHostDestroy(this);
        }
        ReactRootView reactRootView = this.b;
        if (reactRootView != null) {
            rt0.c(reactRootView);
            reactRootView.unmountReactApplication();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ReactInstanceManager reactInstanceManager;
        if (i != 82 || (reactInstanceManager = this.c) == null) {
            return super.onKeyUp(i, keyEvent);
        }
        rt0.c(reactInstanceManager);
        reactInstanceManager.showDevOptionsDialog();
        return true;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        ReactInstanceManager reactInstanceManager = this.c;
        if (reactInstanceManager != null) {
            rt0.c(reactInstanceManager);
            reactInstanceManager.onHostPause(this);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        ReactInstanceManager reactInstanceManager = this.c;
        if (reactInstanceManager != null) {
            rt0.c(reactInstanceManager);
            reactInstanceManager.onHostResume(this, this);
        }
    }
}
