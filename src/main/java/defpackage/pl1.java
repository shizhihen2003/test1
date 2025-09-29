package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;

/* loaded from: classes2.dex */
public class pl1 extends fl1 {
    public static final String n = "pl1";

    public class a implements pk1 {
        public final /* synthetic */ String[] a;

        public a(String[] strArr) {
            this.a = strArr;
        }

        @Override // defpackage.pk1
        public void a() {
            pl1.this.z0();
        }

        @Override // defpackage.pk1
        public void b() {
            pl1.this.X(this.a);
        }
    }

    public static pl1 T0() {
        return new pl1();
    }

    @Override // defpackage.fl1
    public void N(LocalMedia localMedia) {
        if (C(localMedia, false) == 0) {
            P();
        } else {
            o0();
        }
    }

    @Override // defpackage.fl1
    public int V() {
        return R$layout.ps_empty;
    }

    @Override // defpackage.fl1
    public void Y(String[] strArr) {
        r0(false, null);
        this.d.getClass();
        boolean zC = mk1.c(getContext());
        if (!k02.f()) {
            zC = mk1.j(getContext());
        }
        if (zC) {
            z0();
        } else {
            if (!mk1.c(getContext())) {
                ze2.c(getContext(), getString(R$string.ps_camera));
            } else if (!mk1.j(getContext())) {
                ze2.c(getContext(), getString(R$string.ps_jurisdiction));
            }
            o0();
        }
        ok1.a = new String[0];
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == 0) {
            o0();
        }
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            if (k02.f()) {
                z0();
            } else {
                String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
                mk1.b().m(this, strArr, new a(strArr));
            }
        }
    }
}
