package com.cofbro.plugin;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import androidx.appcompat.app.AppCompatActivity;
import cn.leancloud.cache.PersistenceUtil;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.ReactInstanceManagerBuilder;
import com.facebook.react.ReactRootView;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import defpackage.cg;
import defpackage.dh;
import defpackage.ey;
import defpackage.fa2;
import defpackage.fx;
import defpackage.fy;
import defpackage.ie0;
import defpackage.n72;
import defpackage.oy1;
import defpackage.pi2;
import defpackage.q40;
import defpackage.rt0;
import defpackage.u01;
import defpackage.ut0;
import defpackage.wx;
import defpackage.xt1;
import defpackage.yx;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class RNPluginActivity extends AppCompatActivity implements ey, DefaultHardwareBackBtnHandler {
    public final /* synthetic */ ey a = fy.a();
    public static final String c = n72.a("U6hTxZrVz0lbt03nktvL\n", "MtgjqfO2rj0=\n");
    public static final String d = n72.a("F3ZXcIFfCwAXdg==\n", "ehMjGO47RWE=\n");
    public static final a b = new a(null);
    public static final int e = 2;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Activity activity, String str, String str2) {
            rt0.f(activity, n72.a("QGpnsNT8Ucc=\n", "IQkT2aKVJb4=\n"));
            rt0.f(str, n72.a("9LtDYg+R96n8pF1AB5/z\n", "lcszDmbylt0=\n"));
            rt0.f(str2, n72.a("cAG5JN7w1P5wAQ==\n", "HWTNTLGUmp8=\n"));
            Intent intent = new Intent(activity, (Class<?>) RNPluginActivity.class);
            intent.putExtra(n72.a("Oj5cxNrI3TAyIULm0sbZ\n", "W04sqLOrvEQ=\n"), str);
            intent.putExtra(n72.a("jnHi8/aZwyKOcQ==\n", "4xSWm5n9jUM=\n"), str2);
            intent.addFlags(524288);
            intent.addFlags(134217728);
            activity.startActivity(intent);
        }
    }

    public static final class b extends fa2 implements Function2 {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public static final class a extends fa2 implements Function2 {
            public int a;
            public final /* synthetic */ RNPluginActivity b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RNPluginActivity rNPluginActivity, String str, String str2, fx fxVar) {
                super(2, fxVar);
                this.b = rNPluginActivity;
                this.c = str;
                this.d = str2;
            }

            @Override // defpackage.fc
            public final fx create(Object obj, fx fxVar) {
                return new a(this.b, this.c, this.d, fxVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ey eyVar, fx fxVar) {
                return ((a) create(eyVar, fxVar)).invokeSuspend(pi2.a);
            }

            @Override // defpackage.fc
            public final Object invokeSuspend(Object obj) throws Throwable {
                ut0.c();
                if (this.a != 0) {
                    throw new IllegalStateException(n72.a("9knFM3PiwvmyWswsJvvI/rVKzDk85Mj5skHHKTz9yP61X8ArO7bOtudH3Cs6+Mg=\n", "lSipX1OWrdk=\n"));
                }
                oy1.b(obj);
                this.b.I(this.c, this.d);
                this.b.K(this.c, this.d);
                return pi2.a;
            }
        }

        /* renamed from: com.cofbro.plugin.RNPluginActivity$b$b, reason: collision with other inner class name */
        public static final class C0050b extends u01 implements Function1 {
            public final /* synthetic */ String a;
            public final /* synthetic */ RNPluginActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0050b(String str, RNPluginActivity rNPluginActivity) {
                super(1);
                this.a = str;
                this.b = rNPluginActivity;
            }

            public final void a(ReactInstanceManagerBuilder reactInstanceManagerBuilder) {
                rt0.f(reactInstanceManagerBuilder, n72.a("HA0=\n", "dXlD4jlaJcU=\n"));
                reactInstanceManagerBuilder.setJSBundleFile(this.a);
                reactInstanceManagerBuilder.setDefaultHardwareBackBtnHandler(this.b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ReactInstanceManagerBuilder) obj);
                return pi2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, String str3, fx fxVar) {
            super(2, fxVar);
            this.c = str;
            this.d = str2;
            this.e = str3;
        }

        @Override // defpackage.fc
        public final fx create(Object obj, fx fxVar) {
            return RNPluginActivity.this.new b(this.c, this.d, this.e, fxVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ey eyVar, fx fxVar) {
            return ((b) create(eyVar, fxVar)).invokeSuspend(pi2.a);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = ut0.c();
            int i = this.a;
            if (i == 0) {
                oy1.b(obj);
                yx yxVarB = q40.b();
                a aVar = new a(RNPluginActivity.this, this.c, this.e, null);
                this.a = 1;
                if (cg.e(yxVarB, aVar, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException(n72.a("xgs36HEWOAKCGD73JA8yBYUIPuI+EDICggM18j4JMgWFHTLwOUI0TdcFLvA4DDI=\n", "pWpbhFFiVyI=\n"));
                }
                oy1.b(obj);
            }
            String strA = n72.a("Snl4pPGa0Q==\n", "ZBsNypX2tGE=\n");
            StringBuilder sb = new StringBuilder();
            sb.append(RNPluginActivity.this.getFilesDir().getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append(this.c);
            sb.append(str);
            sb.append(this.c);
            sb.append(strA);
            String string = sb.toString();
            xt1 xt1Var = xt1.a;
            RNPluginActivity rNPluginActivity = RNPluginActivity.this;
            ReactInstanceManager reactInstanceManagerD = xt1Var.d(rNPluginActivity, false, new C0050b(string, rNPluginActivity));
            ReactRootView reactRootView = (ReactRootView) RNPluginActivity.this.findViewById(R$id.containerRn);
            if (reactRootView == null) {
                return null;
            }
            reactRootView.startReactApplication(reactInstanceManagerD, this.d);
            return pi2.a;
        }
    }

    public final void I(String str, String str2) throws IOException {
        if (new File(getFilesDir().getAbsolutePath(), str + str2).exists()) {
            return;
        }
        InputStream inputStreamOpen = getAssets().open(str + str2);
        rt0.e(inputStreamOpen, n72.a("DtT51t02Yv1I\n", "YaScuPUYTNM=\n"));
        ie0.b(new File(getFilesDir().getAbsolutePath(), str + str2), dh.c(inputStreamOpen));
    }

    public final void J() {
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            return;
        }
        Intent intent = new Intent(n72.a("/q+IbmZ//CHspJhoYHj/fLGMrVJIUd1Q3pG8Q0ha1FDZiKBZWknZTNyEv09WRt1d0oi/T0BZ1g==\n", "n8HsHAkWmA8=\n"));
        intent.setData(Uri.parse(n72.a("rdDzqpQzto8=\n", "3bGQwfVU07U=\n") + getPackageName()));
        startActivityForResult(intent, e);
    }

    public final void K(String str, String str2) throws IOException {
        String absolutePath = getFilesDir().getAbsolutePath();
        File file = new File(absolutePath, str + str2);
        File file2 = new File(absolutePath, str);
        if (file2.exists() && file2.isDirectory()) {
            return;
        }
        ZipFile zipFile = new ZipFile(file);
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        file2.mkdirs();
        byte[] bArr = new byte[PersistenceUtil.MAX_FILE_BUF_SIZE];
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (zipEntryNextElement != null) {
                InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                File file3 = new File(file2, zipEntryNextElement.getName());
                if (zipEntryNextElement.isDirectory()) {
                    file3.mkdirs();
                } else {
                    file3.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    inputStream.close();
                    fileOutputStream.close();
                }
            }
        }
    }

    @Override // defpackage.ey
    public wx getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    @Override // com.facebook.react.modules.core.DefaultHardwareBackBtnHandler
    public void invokeDefaultOnBackPressed() {
        super.onBackPressed();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        ReactInstanceManager reactInstanceManagerE = xt1.e(xt1.a, this, false, null, 6, null);
        if (reactInstanceManagerE != null) {
            reactInstanceManagerE.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_rnplugin);
        J();
        String stringExtra = getIntent().getStringExtra(c);
        setTaskDescription(new ActivityManager.TaskDescription(stringExtra));
        String stringExtra2 = getIntent().getStringExtra(d);
        if (stringExtra != null) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        xt1 xt1Var = xt1.a;
        ReactInstanceManager reactInstanceManagerE = xt1.e(xt1Var, this, false, null, 6, null);
        if (reactInstanceManagerE != null) {
            reactInstanceManagerE.onHostDestroy(this);
        }
        xt1Var.c(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ReactInstanceManager reactInstanceManagerE = xt1.e(xt1.a, this, false, null, 6, null);
        if (reactInstanceManagerE != null) {
            reactInstanceManagerE.onHostPause(this);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ReactInstanceManager reactInstanceManagerE = xt1.e(xt1.a, this, false, null, 6, null);
        if (reactInstanceManagerE != null) {
            reactInstanceManagerE.onHostResume(this, this);
        }
    }
}
