package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cofbro.qian.databinding.ItemMessageListBinding;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ra1 extends RecyclerView.h {
    public List a = new ArrayList();

    public final void b(su0 su0Var) {
        rt0.f(su0Var, n72.a("ytxMeA==\n", "qbMiDmmN6pY=\n"));
        c(su0Var, 0);
    }

    public final void c(su0 su0Var, int i) {
        rt0.f(su0Var, n72.a("xApiXw==\n", "p2UMKanMOUs=\n"));
        this.a.add(i, su0Var);
        notifyItemInserted(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ta1 ta1Var, int i) {
        rt0.f(ta1Var, n72.a("v/HxE1k5\n", "156ddzxLx1s=\n"));
        ta1Var.c(i, (su0) vt.D(this.a, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public ta1 onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("jfnTtu1O\n", "/Zih04M6Vn0=\n"));
        ItemMessageListBinding itemMessageListBindingInflate = ItemMessageListBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemMessageListBindingInflate, n72.a("bAneH1S/fG0rSZZa\n", "BWe4czXLGUU=\n"));
        return new ta1(itemMessageListBindingInflate, this);
    }

    public final void f(List list) {
        rt0.f(list, n72.a("YWGs0Q==\n", "Ag7Cp8PwAdE=\n"));
        this.a = new ArrayList(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.a.size();
    }
}
