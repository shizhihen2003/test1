package com.luck.picture.lib.basic;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$layout;
import defpackage.ah0;
import defpackage.e12;
import defpackage.h12;
import defpackage.h82;
import defpackage.hl1;
import defpackage.i12;
import defpackage.ll1;
import defpackage.nr0;
import defpackage.vl1;
import defpackage.yw;

/* loaded from: classes2.dex */
public class PictureSelectorSupporterActivity extends AppCompatActivity {
    public h12 a;

    public final void G() {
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

    public void H() {
        int i;
        h12 h12Var = this.a;
        if (h12Var == null || (i = h12Var.B) == -2 || h12Var.b) {
            return;
        }
        ll1.d(this, i, h12Var.C);
    }

    public final void I() {
        this.a = i12.c().d();
    }

    public final void J() {
        ah0.a(this, vl1.D, vl1.t2());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        h12 h12VarD = i12.c().d();
        if (h12VarD != null) {
            super.attachBaseContext(hl1.a(context, h12VarD.B, h12VarD.C));
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        h12 h12Var = this.a;
        if (h12Var != null) {
            overridePendingTransition(0, h12Var.K0.e().b);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        H();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        I();
        G();
        setContentView(R$layout.ps_activity_container);
        J();
    }
}
