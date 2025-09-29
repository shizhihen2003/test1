package defpackage;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.basic.PictureSelectorTransparentActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class sl1 {
    public final h12 a;
    public final tl1 b;

    public sl1(tl1 tl1Var) {
        this.b = tl1Var;
        h12 h12Var = new h12();
        this.a = h12Var;
        i12.c().a(h12Var);
        h12Var.L = false;
    }

    public sl1 a(tg1 tg1Var) {
        this.a.Q0 = tg1Var;
        return this;
    }

    public sl1 b(yp0 yp0Var) {
        this.a.L0 = yp0Var;
        return this;
    }

    public void c(int i, boolean z, ArrayList arrayList) {
        if (l50.a()) {
            return;
        }
        Activity activityC = this.b.c();
        if (activityC == null) {
            throw new NullPointerException("Activity cannot be null");
        }
        h12 h12Var = this.a;
        if (h12Var.L0 == null && h12Var.a != f12.b()) {
            throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
        }
        if (arrayList == null || arrayList.size() == 0) {
            throw new NullPointerException("preview data is null");
        }
        Intent intent = new Intent(activityC, (Class<?>) PictureSelectorTransparentActivity.class);
        this.a.d(arrayList);
        intent.putExtra("com.luck.picture.lib.external_preview", true);
        intent.putExtra("com.luck.picture.lib.mode_type_source", 2);
        intent.putExtra("com.luck.picture.lib.current_preview_position", i);
        intent.putExtra("com.luck.picture.lib.external_preview_display_delete", z);
        Fragment fragmentD = this.b.d();
        if (fragmentD != null) {
            fragmentD.startActivity(intent);
        } else {
            activityC.startActivity(intent);
        }
        h12 h12Var2 = this.a;
        if (!h12Var2.L) {
            activityC.overridePendingTransition(h12Var2.K0.e().a, R$anim.ps_anim_fade_in);
        } else {
            int i2 = R$anim.ps_anim_fade_in;
            activityC.overridePendingTransition(i2, i2);
        }
    }
}
