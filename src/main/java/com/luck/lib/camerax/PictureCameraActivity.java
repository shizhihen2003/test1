package com.luck.lib.camerax;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import defpackage.l42;
import defpackage.lk1;
import defpackage.ms;
import defpackage.qk1;
import defpackage.qn0;
import defpackage.so0;
import defpackage.wy;
import defpackage.xm;

/* loaded from: classes2.dex */
public class PictureCameraActivity extends AppCompatActivity implements qn0 {
    public qk1 a;
    public CustomCameraView b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureCameraActivity.this.b.setCameraConfig(PictureCameraActivity.this.getIntent());
        }
    }

    public class b implements so0 {
        public b() {
        }

        @Override // defpackage.so0
        public void a(String str, ImageView imageView) {
        }
    }

    public class c implements xm {
        public c() {
        }

        @Override // defpackage.xm
        public void a(int i, String str, Throwable th) {
            Toast.makeText(PictureCameraActivity.this.getApplicationContext(), str, 1).show();
        }

        @Override // defpackage.xm
        public void b(String str) {
            PictureCameraActivity.this.K();
        }

        @Override // defpackage.xm
        public void c(String str) {
            PictureCameraActivity.this.K();
        }
    }

    public class d implements ms {
        public d() {
        }

        @Override // defpackage.ms
        public void onClick() {
            PictureCameraActivity.this.J();
        }
    }

    public final void J() {
        setResult(0);
        onBackPressed();
    }

    public final void K() {
        new Intent().putExtra("output", (Uri) getIntent().getParcelableExtra("output"));
        setResult(-1, getIntent());
        onBackPressed();
    }

    public void L(qk1 qk1Var) {
        this.a = qk1Var;
    }

    @Override // defpackage.qn0
    public ViewGroup g() {
        return this.b;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1102) {
            if (lk1.a(this, new String[]{"android.permission.CAMERA"})) {
                this.b.e0();
                return;
            } else {
                l42.b(this, "android.permission.CAMERA", true);
                J();
                return;
            }
        }
        if (i != 1103 || lk1.a(this, new String[]{"android.permission.RECORD_AUDIO"})) {
            return;
        }
        l42.b(this, "android.permission.RECORD_AUDIO", true);
        Toast.makeText(getApplicationContext(), "Missing recording permission", 1).show();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        wy.a();
        if (Build.VERSION.SDK_INT == 29) {
            finishAfterTransition();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.b.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().setFlags(1024, 1024);
        getWindow().setFlags(67108864, 67108864);
        getWindow().setFlags(134217728, 134217728);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        getWindow().addFlags(128);
        super.onCreate(bundle);
        this.b = new CustomCameraView(this);
        this.b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        setContentView(this.b);
        this.b.post(new a());
        this.b.setImageCallbackListener(new b());
        this.b.setCameraListener(new c());
        this.b.setOnCancelClickListener(new d());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.b.p0();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.b.o0();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (this.a != null) {
            lk1.b().c(iArr, this.a);
            this.a = null;
        }
    }
}
