package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import cn.leancloud.websocket.OKWebSocketClient;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import com.cofbro.qian.R;
import defpackage.ii0;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class ii0 extends AlertDialog {
    public Timer a;

    public static final class a extends TimerTask {
        public a() {
        }

        public static final void b(ii0 ii0Var) {
            rt0.f(ii0Var, n72.a("vNSog2yQ\n", "yLzB8EigUTE=\n"));
            ii0Var.dismiss();
            af2.g(n72.a("1j7ONFCjdNGPec13wA==\n", "PpF50uEhkXU=\n"));
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Handler handler = new Handler(Looper.getMainLooper());
            final ii0 ii0Var = ii0.this;
            handler.post(new Runnable() { // from class: hi0
                @Override // java.lang.Runnable
                public final void run() {
                    ii0.a.b(ii0Var);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii0(Context context) {
        super(context, R.style.Dialog_Fullscreen);
        rt0.f(context, n72.a("ZPC+Je0zcQ==\n", "B5/QUYhLBS8=\n"));
    }

    public final int a() {
        return R.layout.dialog_full_screen;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Timer timer = this.a;
        if (timer != null) {
            timer.cancel();
        }
        this.a = null;
        super.dismiss();
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        View decorView;
        super.onCreate(bundle);
        setContentView(a());
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            decorView.setPadding(0, 0, 0, 0);
        }
        Window window3 = getWindow();
        View decorView2 = window3 != null ? window3.getDecorView() : null;
        if (decorView2 != null) {
            decorView2.setSystemUiVisibility(1024);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setFlags(1024, 1024);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.addFlags(Integer.MIN_VALUE);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            window6.setStatusBarColor(0);
        }
        Window window7 = getWindow();
        if (window7 != null) {
            window7.setNavigationBarColor(0);
        }
        Window window8 = getWindow();
        WindowManager.LayoutParams attributes = window8 != null ? window8.getAttributes() : null;
        Window window9 = getWindow();
        if (window9 != null) {
            window9.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window10 = getWindow();
        if (window10 != null) {
            window10.setNavigationBarColor(0);
        }
        Window window11 = getWindow();
        if (window11 != null) {
            window11.setType(OKWebSocketClient.CODE.NORMAL_CLOSE);
        }
        if (Build.VERSION.SDK_INT >= 28 && attributes != null) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        Window window12 = getWindow();
        if (window12 == null) {
            return;
        }
        window12.setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Timer timer = new Timer();
        this.a = timer;
        timer.schedule(new a(), RetrofitCreator.Config.DEFAULT_TIMEOUT);
    }
}
