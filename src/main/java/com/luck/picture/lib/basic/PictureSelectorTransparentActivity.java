package com.luck.picture.lib.basic;

import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$layout;
import defpackage.ah0;
import defpackage.e12;
import defpackage.h12;
import defpackage.h82;
import defpackage.i12;
import defpackage.nr0;
import defpackage.pl1;
import defpackage.wl1;
import defpackage.yl1;
import defpackage.yw;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class PictureSelectorTransparentActivity extends AppCompatActivity {
    public h12 a;

    private void G() {
        if (this.a.K0 == null) {
            i12.c().d();
        }
        e12 e12VarC = this.a.K0.c();
        int iT = e12VarC.T();
        int iA = e12VarC.A();
        boolean zW = e12VarC.W();
        if (!h82.c(iT)) {
            iT = yw.b(this, R$color.ps_color_grey);
        }
        if (!h82.c(iA)) {
            iA = yw.b(this, R$color.ps_color_grey);
        }
        nr0.a(this, iT, iA, zW);
    }

    private void H() {
        this.a = i12.c().d();
    }

    private void K() {
        String str;
        Fragment fragmentT0;
        int intExtra = getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0);
        if (intExtra == 1) {
            str = yl1.s;
            fragmentT0 = yl1.k1();
        } else if (intExtra == 2) {
            this.a.getClass();
            str = wl1.S;
            wl1 wl1VarC2 = wl1.c2();
            int intExtra2 = getIntent().getIntExtra("com.luck.picture.lib.current_preview_position", 0);
            ArrayList arrayList = new ArrayList(this.a.T0);
            wl1VarC2.r2(intExtra2, arrayList.size(), arrayList, getIntent().getBooleanExtra("com.luck.picture.lib.external_preview_display_delete", false));
            fragmentT0 = wl1VarC2;
        } else {
            str = pl1.n;
            fragmentT0 = pl1.T0();
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentI0 = supportFragmentManager.i0(str);
        if (fragmentI0 != null) {
            supportFragmentManager.o().o(fragmentI0).h();
        }
        ah0.b(supportFragmentManager, str, fragmentT0);
    }

    public final boolean I() {
        return getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0) == 2;
    }

    public final void J() {
        Window window = getWindow();
        window.setGravity(51);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0) == 2) {
            h12 h12Var = this.a;
            if (!h12Var.L) {
                overridePendingTransition(0, h12Var.K0.e().b);
                return;
            }
        }
        overridePendingTransition(0, R$anim.ps_anim_fade_out);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        H();
        G();
        setContentView(R$layout.ps_empty);
        if (!I()) {
            J();
        }
        K();
    }
}
