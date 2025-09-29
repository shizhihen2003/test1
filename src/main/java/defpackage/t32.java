package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import cn.leancloud.websocket.OKWebSocketClient;
import com.bumptech.glide.a;
import com.cofbro.qian.R;

/* loaded from: classes.dex */
public final class t32 extends AlertDialog {
    public final String a;
    public ImageView b;
    public View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(Context context, String str) {
        super(context, R.style.Dialog_Fullscreen);
        rt0.f(context, n72.a("844NiTaCNg==\n", "kOFj/VP6QjQ=\n"));
        rt0.f(str, n72.a("EDbA\n", "ZUSsNShiXRM=\n"));
        this.a = str;
    }

    public static final void c(t32 t32Var, View view) {
        rt0.f(t32Var, n72.a("L5thDTCW\n", "W/MIfhSmdoQ=\n"));
        t32Var.dismiss();
    }

    public final void b() {
        View viewFindViewById = findViewById(R.id.show_photo_container);
        this.c = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: s32
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t32.c(this.a, view);
                }
            });
        }
    }

    public final int d() {
        return R.layout.dialog_show_photo;
    }

    public final void e() {
        ImageView imageView = (ImageView) findViewById(R.id.iv_show_photo);
        this.b = imageView;
        if (imageView != null) {
            a.t(getContext()).t(this.a).q0(imageView);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        View decorView;
        super.onCreate(bundle);
        setContentView(d());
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
        if (window12 != null) {
            window12.setAttributes(attributes);
        }
        e();
        b();
    }
}
