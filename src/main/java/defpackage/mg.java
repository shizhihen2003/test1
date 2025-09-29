package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.cofbro.plugin.RNPluginActivity;
import com.cofbro.qian.databinding.ItemBundleCardBinding;
import com.cofbro.qian.rndevelop.data.Subscription;
import java.util.List;

/* loaded from: classes.dex */
public final class mg extends o10 {
    public final ItemBundleCardBinding b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg(ItemBundleCardBinding itemBundleCardBinding) {
        super(itemBundleCardBinding);
        rt0.f(itemBundleCardBinding, n72.a("PMLx7tLqug==\n", "XqufiruE3Ss=\n"));
        this.b = itemBundleCardBinding;
    }

    public static final void k(List list, mg mgVar, View view) {
        rt0.f(mgVar, n72.a("VCZvPbKc\n", "IE4GTpas2v4=\n"));
        if (list != null) {
            String str = (String) list.get(2);
            af2.g(n72.a("jo5em9au+2/m1Ervu4ubNc6QIMLc\n", "ZjHFflMLHtM=\n"));
            RNPluginActivity.a aVar = RNPluginActivity.b;
            Context context = mgVar.b.getRoot().getContext();
            rt0.d(context, n72.a("t4EL6wz09ie3mxOnTvK3KriHE6dY+LcntppK6Vn7+2mtjRfiDPb5LaubDuMC9uc597UE80Xh/j2g\n", "2fRnhyyXl0k=\n"));
            aVar.a((Activity) context, str, str);
        }
    }

    @Override // defpackage.o10
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void c(int i, Subscription subscription) {
        String strD;
        String strD2;
        super.c(i, subscription);
        g(this.b.imageBundle, subscription != null ? subscription.c() : null);
        String strX0 = (subscription == null || (strD2 = subscription.d()) == null) ? null : a82.x0(strD2, n72.a("8g==\n", "rNTlAMvIAzU=\n"), null, 2, null);
        String strF0 = (subscription == null || (strD = subscription.d()) == null) ? null : a82.F0(strD, n72.a("Iw==\n", "fZJJpNK8FKE=\n"), null, 2, null);
        List listO0 = strF0 != null ? a82.o0(strF0, new String[]{n72.a("ig==\n", "1Q8sJ7vJ1fU=\n")}, false, 0, 6, null) : null;
        this.b.textBundle.setText(strX0);
        j(listO0);
    }

    public final void j(final List list) {
        if (list != null && rt0.a(list.get(0), n72.a("Ahg2A9GkUw==\n", "Rn1AZr3LIwI=\n"))) {
            kg kgVar = kg.a;
            String strC = kgVar.c((String) list.get(1), this.b.getRoot().getContext());
            String strD = kgVar.d((String) list.get(1), this.b.getRoot().getContext());
            ee0 ee0Var = ee0.a;
            ee0Var.c(strC);
            ee0Var.c(strD);
        }
        this.b.bundleContainer.setOnClickListener(new View.OnClickListener() { // from class: lg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mg.k(list, this, view);
            }
        });
    }
}
