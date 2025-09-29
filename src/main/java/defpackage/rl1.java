package defpackage;

import android.app.Activity;
import android.content.Intent;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.basic.PictureSelectorSupporterActivity;

/* loaded from: classes2.dex */
public final class rl1 {
    public final h12 a;
    public final tl1 b;

    public rl1(tl1 tl1Var, int i) {
        this.b = tl1Var;
        h12 h12Var = new h12();
        this.a = h12Var;
        i12.c().a(h12Var);
        h12Var.a = i;
        d(h12Var.m);
    }

    public rl1 a(hv hvVar) {
        h12 h12Var = this.a;
        h12Var.M0 = hvVar;
        h12Var.t0 = true;
        return this;
    }

    public rl1 b(yp0 yp0Var) {
        this.a.L0 = yp0Var;
        return this;
    }

    public rl1 c(int i) {
        h12 h12Var = this.a;
        if (h12Var.j == 1) {
            i = 1;
        }
        h12Var.k = i;
        return this;
    }

    public rl1 d(int i) {
        h12 h12Var = this.a;
        if (h12Var.a == f12.d()) {
            i = 0;
        }
        h12Var.m = i;
        return this;
    }

    public rl1 e(gj2 gj2Var) {
        if (k02.f()) {
            h12 h12Var = this.a;
            h12Var.N0 = gj2Var;
            h12Var.w0 = true;
        } else {
            this.a.w0 = false;
        }
        return this;
    }

    public void forResult(qh1 qh1Var) {
        if (l50.a()) {
            return;
        }
        Activity activityC = this.b.c();
        if (activityC == null) {
            throw new NullPointerException("Activity cannot be null");
        }
        if (qh1Var == null) {
            throw new NullPointerException("OnResultCallbackListener cannot be null");
        }
        h12 h12Var = this.a;
        h12Var.q0 = true;
        h12Var.s0 = false;
        h12Var.P0 = qh1Var;
        if (h12Var.L0 == null && h12Var.a != f12.b()) {
            throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
        }
        activityC.startActivity(new Intent(activityC, (Class<?>) PictureSelectorSupporterActivity.class));
        activityC.overridePendingTransition(this.a.K0.e().a, R$anim.ps_anim_fade_in);
    }
}
