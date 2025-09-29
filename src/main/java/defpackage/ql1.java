package defpackage;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.uc;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class ql1 extends RecyclerView.h {
    public List a;
    public uc.a b;
    public final LinkedHashMap c = new LinkedHashMap();
    public final h12 d;

    public ql1(h12 h12Var) {
        this.d = h12Var;
    }

    public void b() {
        Iterator it = this.c.keySet().iterator();
        while (it.hasNext()) {
            uc ucVar = (uc) this.c.get((Integer) it.next());
            if (ucVar != null) {
                ucVar.l();
            }
        }
    }

    public uc c(int i) {
        return (uc) this.c.get(Integer.valueOf(i));
    }

    public LocalMedia d(int i) {
        if (i > this.a.size()) {
            return null;
        }
        return (LocalMedia) this.a.get(i);
    }

    public boolean e(int i) {
        uc ucVarC = c(i);
        return ucVarC != null && ucVarC.f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(uc ucVar, int i) {
        ucVar.setOnPreviewEventListener(this.b);
        LocalMedia localMediaD = d(i);
        this.c.put(Integer.valueOf(i), ucVar);
        ucVar.b(localMediaD, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public uc onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            int iA = es0.a(viewGroup.getContext(), 8, this.d);
            if (iA == 0) {
                iA = R$layout.ps_preview_video;
            }
            return uc.d(viewGroup, i, iA);
        }
        if (i == 3) {
            int iA2 = es0.a(viewGroup.getContext(), 10, this.d);
            if (iA2 == 0) {
                iA2 = R$layout.ps_preview_audio;
            }
            return uc.d(viewGroup, i, iA2);
        }
        int iA3 = es0.a(viewGroup.getContext(), 7, this.d);
        if (iA3 == 0) {
            iA3 = R$layout.ps_preview_image;
        }
        return uc.d(viewGroup, i, iA3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        List list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int i) {
        if (ol1.j(((LocalMedia) this.a.get(i)).r())) {
            return 2;
        }
        return ol1.e(((LocalMedia) this.a.get(i)).r()) ? 3 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(uc ucVar) {
        super.onViewAttachedToWindow(ucVar);
        ucVar.j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(uc ucVar) {
        super.onViewDetachedFromWindow(ucVar);
        ucVar.k();
    }

    public void j(int i) {
        uc ucVarC = c(i);
        if (ucVarC != null) {
            LocalMedia localMediaD = d(i);
            if (localMediaD.B() == 0 && localMediaD.p() == 0) {
                ucVarC.f.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else {
                ucVarC.f.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
    }

    public void k(List list) {
        this.a = list;
    }

    public void l(int i) {
        uc ucVarC = c(i);
        if (ucVarC instanceof ho1) {
            ho1 ho1Var = (ho1) ucVarC;
            if (ho1Var.f()) {
                return;
            }
            ho1Var.i.setVisibility(0);
        }
    }

    public void m(int i) {
        uc ucVarC = c(i);
        if (ucVarC instanceof ho1) {
            ((ho1) ucVarC).x();
        }
    }

    public void setOnPreviewEventListener(uc.a aVar) {
        this.b = aVar;
    }
}
